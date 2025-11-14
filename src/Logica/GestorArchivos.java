package Logica;

import java.io.*;
import Base.*;

/**
 * Gestiona la persistencia de datos del sistema F1 mediante archivos CSV.
 * Lee y escribe todos los datos del sistema en la carpeta Data/.
 * 
 * @author Tu Nombre
 * @version 1.0
 */
public class GestorArchivos {

    /** Ruta de la carpeta que contiene los archivos CSV */
    private static final String RUTA_DATOS = "Data/";

    /** Sistema F1 asociado */
    private SistemaF1 sistema;

    /**
     * Crea un gestor de archivos para el sistema.
     * 
     * @param sistema Sistema F1 a gestionar
     */
    public GestorArchivos(SistemaF1 sistema) {
        this.sistema = sistema;
    }

    /**
     * Carga todos los datos desde archivos CSV.
     * 
     * @return true si la carga fue exitosa, false en caso contrario
     */
    public boolean cargarTodosDatos() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║   CARGANDO DATOS DESDE CSV...      ║");
        System.out.println("╚════════════════════════════════════╝\n");

        try {
            cargarPaises();
            cargarCircuitos();
            cargarEscuderias();
            cargarPilotos();
            cargarMecanicos();
            cargarAutos();
            cargarCarreras();
            cargarContratos();
            cargarAsignaciones();
            cargarAsignacionesMecanicos();
            cargarResultados();

            System.out.println("\nTODOS LOS DATOS CARGADOS\n");
            mostrarResumen();
            return true;

        } catch (FileNotFoundException e) {
            System.err.println("Error: Archivo no encontrado - " + e.getMessage());
            System.err.println("Verifica que la carpeta 'Data/' existe con todos los archivos CSV");
            return false;

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Carga los países desde datosPaises.csv.
     * 
     * @throws IOException Si hay error al leer el archivo
     */
    private void cargarPaises() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(RUTA_DATOS + "datosPaises.csv"));
        br.readLine(); // Saltar encabezado

        String linea;
        int contador = 0;

        while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty())
                continue;

            String[] datos = linea.split(",");
            int idPais = Integer.parseInt(datos[0].trim());
            String descripcion = datos[1].trim();

            Pais pais = new Pais(idPais, descripcion);
            sistema.registrarPais(pais);
            contador++;
        }

        br.close();
        System.out.println("Paises: " + contador);
    }

    /**
     * Carga los circuitos desde datosCircuito.csv.
     * 
     * @throws IOException Si hay error al leer el archivo
     */
    private void cargarCircuitos() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(RUTA_DATOS + "datosCircuito.csv"));
        br.readLine();

        String linea;
        int contador = 0;

        while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty())
                continue;

            String[] datos = linea.split(",");
            String nombre = datos[0].trim();
            int longitud = Integer.parseInt(datos[1].trim());
            int idPais = Integer.parseInt(datos[2].trim());

            Pais pais = buscarPaisPorId(idPais);
            if (pais != null) {
                Circuito circuito = new Circuito(nombre, longitud, pais);
                sistema.RegistrarCircuito(circuito);
                contador++;
            }
        }

        br.close();
        System.out.println("Circuitos: " + contador);
    }

    /**
     * Carga las escuderías desde datosEscuderia.csv.
     * 
     * @throws IOException Si hay error al leer el archivo
     */
    private void cargarEscuderias() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(RUTA_DATOS + "datosEscuderia.csv"));
        br.readLine();

        String linea;
        int contador = 0;

        while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty())
                continue;

            String[] datos = linea.split(",");
            String nombre = datos[0].trim();
            int idPais = Integer.parseInt(datos[1].trim());

            Pais pais = buscarPaisPorId(idPais);
            if (pais != null) {
                Escuderia escuderia = new Escuderia(nombre, pais);
                sistema.registrarEscuderia(escuderia);
                contador++;
            }
        }

        br.close();
        System.out.println("Escuderias: " + contador);
    }

    /**
     * Carga los pilotos desde datosPilotos.csv.
     * 
     * @throws IOException Si hay error al leer el archivo
     */
    private void cargarPilotos() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(RUTA_DATOS + "datosPilotos.csv"));
        br.readLine();

        String linea;
        int contador = 0;

        while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty())
                continue;

            String[] datos = linea.split(",");
            String dni = datos[0].trim();
            String nombre = datos[1].trim();
            String apellido = datos[2].trim();
            int numero = Integer.parseInt(datos[3].trim());
            int idPais = Integer.parseInt(datos[4].trim());

            Pais pais = buscarPaisPorId(idPais);
            Piloto piloto = new Piloto(dni, nombre, apellido, numero);
            piloto.setPais(pais);

            // Solo registrar si no existe un piloto con ese DNI
            boolean existe = false;
            for (Piloto p : sistema.getPilotos()) {
                if (p.getDni() != null && p.getDni().equals(dni)) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                sistema.RegistrarPiloto(piloto);
                contador++;
            }
        }

        br.close();
        System.out.println("Pilotos: " + contador);
    }

    /**
     * Carga los mecánicos desde datosMecanicos.csv.
     * 
     * @throws IOException Si hay error al leer el archivo
     */
    private void cargarMecanicos() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(RUTA_DATOS + "datosMecanicos.csv"));
        br.readLine();

        String linea;
        int contador = 0;

        while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty())
                continue;

            String[] datos = linea.split(",");
            String dni = datos[0].trim();
            String nombre = datos[1].trim();
            String apellido = datos[2].trim();
            Especialidad especialidad = Especialidad.valueOf(datos[3].trim());
            int anios = Integer.parseInt(datos[4].trim());
            int idPais = Integer.parseInt(datos[5].trim());

            Pais pais = buscarPaisPorId(idPais);
            Mecanico mecanico = new Mecanico(dni, nombre, apellido, especialidad, anios, pais);

            sistema.RegistrarMecanico(mecanico);
            contador++;
        }

        br.close();
        System.out.println("Mecanicos: " + contador);
    }

    /**
     * Carga los autos desde datosAutos.csv.
     * 
     * @throws IOException Si hay error al leer el archivo
     */
    private void cargarAutos() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(RUTA_DATOS + "datosAutos.csv"));
        br.readLine();

        String linea;
        int contador = 0;

        while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty())
                continue;

            String[] datos = linea.split(",");
            String modelo = datos[0].trim();
            String motor = datos[1].trim();
            String nombreEscuderia = datos[2].trim();

            Escuderia escuderia = buscarEscuderiaPorNombre(nombreEscuderia);
            if (escuderia != null) {
                Auto auto = new Auto(modelo, motor, escuderia);
                sistema.RegistrarAuto(auto);
                contador++;
            }
        }

        br.close();
        System.out.println("Autos: " + contador);
    }

    /**
     * Carga las carreras desde datosCarrera.csv.
     * 
     * @throws IOException Si hay error al leer el archivo
     */
    private void cargarCarreras() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(RUTA_DATOS + "datosCarrera.csv"));
        br.readLine();

        String linea;
        int contador = 0;

        while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty())
                continue;

            String[] datos = linea.split(",");
            String fecha = datos[0].trim();
            int vueltas = Integer.parseInt(datos[1].trim());
            String hora = datos[2].trim();
            String nombreCircuito = datos[3].trim();

            Circuito circuito = buscarCircuitoPorNombre(nombreCircuito);
            if (circuito != null) {
                Carrera carrera = new Carrera(fecha, vueltas, hora, circuito);
                sistema.RegistrarCarrera(carrera);
                contador++;
            }
        }

        br.close();
        System.out.println("Carreras: " + contador);
    }

    /**
     * Carga los contratos desde datosContratos.csv.
     * 
     * @throws IOException Si hay error al leer el archivo
     */
    private void cargarContratos() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(RUTA_DATOS + "datosContratos.csv"));
        br.readLine();

        String linea;
        int contador = 0;

        while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty())
                continue;

            String[] datos = linea.split(",");
            String dniPiloto = datos[0].trim();
            String nombreEscuderia = datos[1].trim();
            String desde = datos[2].trim();
            String hasta = datos.length > 3 && !datos[3].trim().isEmpty() ? datos[3].trim() : null;

            Piloto piloto = buscarPilotoPorDni(dniPiloto);
            Escuderia escuderia = buscarEscuderiaPorNombre(nombreEscuderia);

            if (piloto != null && escuderia != null) {
                sistema.asignarPilotoAEscuderia(piloto, escuderia, desde, hasta);
                contador++;
            }
        }

        br.close();
        System.out.println("Contratos: " + contador);
    }

    /**
     * Carga las asignaciones de pilotos a carreras desde datosAsignaciones.csv.
     * 
     * @throws IOException Si hay error al leer el archivo
     */
    private void cargarAsignaciones() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(RUTA_DATOS + "datosAsignaciones.csv"));
        br.readLine();

        String linea;
        int contador = 0;

        while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty())
                continue;

            String[] datos = linea.split(",");
            String dniPiloto = datos[0].trim();
            String modeloAuto = datos[1].trim();
            String fechaCarrera = datos[2].trim();
            String fechaAsignacion = datos[3].trim();

            Piloto piloto = buscarPilotoPorDni(dniPiloto);
            Auto auto = buscarAutoPorModelo(modeloAuto);
            Carrera carrera = buscarCarreraPorFecha(fechaCarrera);

            if (piloto != null && auto != null && carrera != null) {
                sistema.asignarPilotoACarrera(piloto, auto, carrera, fechaAsignacion);
                contador++;
            }
        }

        br.close();
        System.out.println("  Asignaciones: " + contador);
    }

    /**
     * Carga las asignaciones de mecánicos a escuderías desde
     * datosAsignacionesMecanicos.csv.
     * 
     * @throws IOException Si hay error al leer el archivo
     */
    private void cargarAsignacionesMecanicos() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(RUTA_DATOS + "datosAsignacionesMecanicos.csv"));
        br.readLine();

        String linea;
        int contador = 0;

        while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty())
                continue;

            String[] datos = linea.split(",");
            if (datos.length < 2)
                continue;

            String dniMecanico = datos[0].trim();
            String nombreEscuderia = datos[1].trim();

            Mecanico mecanico = buscarMecanicoPorDni(dniMecanico);
            Escuderia escuderia = buscarEscuderiaPorNombre(nombreEscuderia);

            if (mecanico != null && escuderia != null) {
                sistema.asignarMecanicoAEscuderia(mecanico, escuderia, null);
                contador++;
            }
        }

        br.close();
        System.out.println("  Asignaciones de Mecanicos: " + contador);
    }

    /**
     * Carga los resultados de las carreras desde datosResultados.csv.
     * 
     * @throws IOException Si hay error al leer el archivo
     */
    private void cargarResultados() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(RUTA_DATOS + "datosResultados.csv"));
        br.readLine();

        String linea;
        int contador = 0;
        int errores = 0;

        System.out.println("\n=== CARGANDO RESULTADOS ===");

        while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty())
                continue;

            String[] datos = linea.split(",");
            String dniPiloto = datos[0].trim();
            String fechaCarrera = datos[1].trim();
            int posicion = Integer.parseInt(datos[2].trim());
            boolean vueltaRapida = Boolean.parseBoolean(datos[3].trim());

            Piloto piloto = buscarPilotoPorDni(dniPiloto);
            Carrera carrera = buscarCarreraPorFecha(fechaCarrera);

            if (piloto == null) {
                System.out.println("Piloto NO encontrado: " + dniPiloto);
                errores++;
                continue;
            }

            if (carrera == null) {
                System.out.println("Carrera NO encontrada: " + fechaCarrera);
                errores++;
                continue;
            }

            boolean exito = sistema.registrarResultadoCarrera(piloto, carrera, posicion, vueltaRapida);

            if (exito) {
                contador++;
            } else {
                System.out.println("SIN ASIGNACION: " + piloto.getNombreCompleto() +
                        " en " + carrera.getNombreCarrera() + " (" + fechaCarrera + ")");
                errores++;
            }
        }

        br.close();

        System.out.println("\nRESUMEN:");
        System.out.println("Exitosos: " + contador);
        if (errores > 0) {
            System.out.println("Sin asignacion: " + errores);
            System.out.println("Agrega las lineas faltantes en datosAsignaciones.csv");
        }
        System.out.println("=== FIN CARGA RESULTADOS ===\n");
    }

    /**
     * Guarda todos los datos en archivos CSV.
     * 
     * @return true si el guardado fue exitoso, false en caso contrario
     */
    public boolean guardarTodosDatos() {
        System.out.println("\nGuardando datos en archivos CSV...");

        try {
            guardarPaises();
            guardarCircuitos();
            guardarEscuderias();
            guardarPilotos();
            guardarMecanicos();
            guardarAutos();
            guardarCarreras();
            guardarResultados();
            guardarAsignaciones();
            guardarAsignacionesMecanicos();

            System.out.println("Datos guardados exitosamente\n");
            return true;

        } catch (Exception e) {
            System.err.println("Error al guardar: " + e.getMessage());
            e.printStackTrace();
            return false;
        }

    }

    /**
     * Guarda las asignaciones de pilotos a carreras en datosAsignaciones.csv
     */
    private void guardarAsignaciones() throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(RUTA_DATOS + "datosAsignaciones.csv"));
        pw.println("dniPiloto,modeloAuto,fechaCarrera,fechaAsignacion");
        for (AutoPiloto ap : sistema.getAutoPilotos()) {
            if (ap.getPiloto() != null && ap.getAuto() != null && ap.getCarrera() != null) {
                pw.println(ap.getPiloto().getDni() + "," +
                        ap.getAuto().getModelo() + "," +
                        ap.getCarrera().getFechaRealizacion() + "," +
                        (ap.getFechaAsignacion() != null ? ap.getFechaAsignacion() : ""));
            }
        }
        pw.close();
    }

    /**
     * Guarda las asignaciones de mecánicos a escuderías en
     * datosAsignacionesMecanicos.csv
     */
    private void guardarAsignacionesMecanicos() throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(RUTA_DATOS + "datosAsignacionesMecanicos.csv"));
        pw.println("dniMecanico,nombreEscuderia");
        for (Mecanico m : sistema.getMecanicos()) {
            if (m.getEscuderias() != null) {
                for (Escuderia e : m.getEscuderias()) {
                    pw.println(m.getDni() + "," + e.getNombre());
                }
            }
        }
        pw.close();
    }

    /**
     * Guarda un piloto individual en el archivo CSV (modo append).
     * 
     * @param piloto Piloto a guardar
     */
    public void guardarPilotoIndividual(Piloto piloto) {
        try (FileWriter fw = new FileWriter(RUTA_DATOS + "datosPilotos.csv", true);
                BufferedWriter bw = new BufferedWriter(fw);
                PrintWriter pw = new PrintWriter(bw)) {
            pw.println(piloto.getDni() + "," + piloto.getNombre() + "," + piloto.getApellido() + ","
                    + piloto.getNumeroCompetencia() + ","
                    + (piloto.getPais() != null ? piloto.getPais().getIdPais() : ""));
        } catch (IOException e) {
            System.err.println("Error guardando piloto individual: " + e.getMessage());
        }
    }

    /**
     * Guarda un mecánico individual en el archivo CSV (modo append).
     * 
     * @param mecanico Mecánico a guardar
     */
    public void guardarMecanicoIndividual(Mecanico mecanico) {
        try (FileWriter fw = new FileWriter(RUTA_DATOS + "datosMecanicos.csv", true);
                BufferedWriter bw = new BufferedWriter(fw);
                PrintWriter pw = new PrintWriter(bw)) {
            pw.println(mecanico.getDni() + "," + mecanico.getNombre() + "," + mecanico.getApellido() + ","
                    + mecanico.getEspecialidad() + "," + mecanico.getAniosExperiencia() + ","
                    + (mecanico.getPais() != null ? mecanico.getPais().getIdPais() : ""));
        } catch (IOException e) {
            System.err.println("Error guardando mecánico individual: " + e.getMessage());
        }
    }

    /**
     * Guarda un contrato individual en el archivo CSV (modo append).
     * 
     * @param dniPiloto       DNI del piloto
     * @param nombreEscuderia Nombre de la escudería
     * @param desde           Fecha inicio del contrato
     * @param hasta           Fecha fin del contrato
     */
    public void guardarContratoIndividual(String dniPiloto, String nombreEscuderia, String desde, String hasta) {
        try {
            File file = new File(RUTA_DATOS + "datosContratos.csv");
            boolean needsNewline = false;
            if (file.exists() && file.length() > 0) {
                try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
                    raf.seek(file.length() - 1);
                    int last = raf.read();
                    if (last != '\n' && last != '\r') {
                        needsNewline = true;
                    }
                }
            }
            String registro = (dniPiloto != null ? dniPiloto.trim() : "") + ","
                    + (nombreEscuderia != null ? nombreEscuderia.trim() : "") + ","
                    + (desde != null ? desde.trim() : "") + ","
                    + (hasta != null ? hasta.trim() : "");
            try (FileWriter fw = new FileWriter(file, true);
                    BufferedWriter bw = new BufferedWriter(fw);
                    PrintWriter pw = new PrintWriter(bw)) {
                if (needsNewline)
                    pw.print("\n");
                pw.println(registro);
            }
        } catch (IOException e) {
            System.err.println("Error guardando contrato individual: " + e.getMessage());
        }
    }

    /**
     * Guarda un auto individual en el archivo CSV (modo append).
     * 
     * @param auto Auto a guardar
     */
    public void guardarAutoIndividual(Auto auto) {
        try (FileWriter fw = new FileWriter(RUTA_DATOS + "datosAutos.csv", true);
                BufferedWriter bw = new BufferedWriter(fw);
                PrintWriter pw = new PrintWriter(bw)) {
            pw.println(auto.getModelo() + "," + auto.getMotor() + ","
                    + (auto.getEscuderia() != null ? auto.getEscuderia().getNombre() : ""));
        } catch (IOException e) {
            System.err.println("Error guardando auto individual: " + e.getMessage());
        }
    }

    // Métodos privados de guardado (sin JavaDoc por ser auxiliares)

    private void guardarPaises() throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(RUTA_DATOS + "datosPaises.csv"));
        pw.println("idPais,descripcion");
        for (Pais p : sistema.getPaises()) {
            pw.println(p.getIdPais() + "," + p.getDescripcion());
        }
        pw.close();
    }

    private void guardarCircuitos() throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(RUTA_DATOS + "datosCircuito.csv"));
        pw.println("nombre,longitud,idPais");
        for (Circuito c : sistema.getCircuitos()) {
            pw.println(c.getNombre() + "," + c.getLongitud() + "," +
                    (c.getPais() != null ? c.getPais().getIdPais() : ""));
        }
        pw.close();
    }

    private void guardarEscuderias() throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(RUTA_DATOS + "datosEscuderia.csv"));
        pw.println("nombre,idPais");
        for (Escuderia e : sistema.getEscuderias()) {
            pw.println(e.getNombre() + "," +
                    (e.getPais() != null ? e.getPais().getIdPais() : ""));
        }
        pw.close();
    }

    private void guardarPilotos() throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(RUTA_DATOS + "datosPilotos.csv"));
        pw.println("dni,nombre,apellido,numeroCompetencia,idPais");
        for (Piloto p : sistema.getPilotos()) {
            pw.println(p.getDni() + "," + p.getNombre() + "," + p.getApellido() + "," +
                    p.getNumeroCompetencia() + "," +
                    (p.getPais() != null ? p.getPais().getIdPais() : ""));
        }
        pw.close();
    }

    private void guardarMecanicos() throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(RUTA_DATOS + "datosMecanicos.csv"));
        pw.println("dni,nombre,apellido,especialidad,aniosExperiencia,idPais");
        for (Mecanico m : sistema.getMecanicos()) {
            pw.println(m.getDni() + "," + m.getNombre() + "," + m.getApellido() + "," +
                    m.getEspecialidad() + "," + m.getAniosExperiencia() + "," +
                    (m.getPais() != null ? m.getPais().getIdPais() : ""));
        }
        pw.close();
    }

    private void guardarAutos() throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(RUTA_DATOS + "datosAutos.csv"));
        pw.println("modelo,motor,nombreEscuderia");
        for (Auto a : sistema.getAutos()) {
            pw.println(a.getModelo() + "," + a.getMotor() + "," +
                    (a.getEscuderia() != null ? a.getEscuderia().getNombre() : ""));
        }
        pw.close();
    }

    private void guardarCarreras() throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(RUTA_DATOS + "datosCarrera.csv"));
        pw.println("fechaRealizacion,numeroVueltas,horaRealizacion,nombreCircuito");
        for (Carrera c : sistema.getCarreras()) {
            pw.println(c.getFechaRealizacion() + "," + c.getNumeroVueltas() + "," +
                    c.getHoraRealizacion() + "," +
                    (c.getCircuito() != null ? c.getCircuito().getNombre() : ""));
        }
        pw.close();
    }

    private void guardarResultados() throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(RUTA_DATOS + "datosResultados.csv"));
        pw.println("dniPiloto,fechaCarrera,posicion,vueltaRapida");
        for (AutoPiloto ap : sistema.getAutoPilotos()) {
            if (ap.getPosicion() > 0) {
                pw.println(ap.getPiloto().getDni() + "," +
                        ap.getCarrera().getFechaRealizacion() + "," +
                        ap.getPosicion() + "," +
                        ap.isVueltaRapida());
            }
        }
        pw.close();
    }

    // Métodos de búsqueda (sin JavaDoc por ser auxiliares privados)

    private Pais buscarPaisPorId(int idPais) {
        for (Pais p : sistema.getPaises()) {
            if (p.getIdPais() == idPais)
                return p;
        }
        return null;
    }

    private Escuderia buscarEscuderiaPorNombre(String nombre) {
        for (Escuderia e : sistema.getEscuderias()) {
            if (e.getNombre().equalsIgnoreCase(nombre))
                return e;
        }
        return null;
    }

    private Mecanico buscarMecanicoPorDni(String dni) {
        for (Mecanico m : sistema.getMecanicos()) {
            if (m.getDni().equals(dni))
                return m;
        }
        return null;
    }

    private Circuito buscarCircuitoPorNombre(String nombre) {
        for (Circuito c : sistema.getCircuitos()) {
            if (c.getNombre().equalsIgnoreCase(nombre))
                return c;
        }
        return null;
    }

    private Piloto buscarPilotoPorDni(String dni) {
        for (Piloto p : sistema.getPilotos()) {
            if (p.getDni().equals(dni))
                return p;
        }
        return null;
    }

    private Auto buscarAutoPorModelo(String modelo) {
        for (Auto a : sistema.getAutos()) {
            if (a.getModelo().equalsIgnoreCase(modelo))
                return a;
        }
        return null;
    }

    private Carrera buscarCarreraPorFecha(String fecha) {
        for (Carrera c : sistema.getCarreras()) {
            if (c.getFechaRealizacion().equals(fecha))
                return c;
        }
        return null;
    }

    /**
     * Muestra un resumen de los datos cargados en el sistema.
     */
    public void mostrarResumen() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║      RESUMEN DE DATOS              ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.printf("║  Países:      %3d                  ║\n", sistema.getPaises().size());
        System.out.printf("║  Circuitos:   %3d                  ║\n", sistema.getCircuitos().size());
        System.out.printf("║  Escuderías:  %3d                  ║\n", sistema.getEscuderias().size());
        System.out.printf("║  Pilotos:     %3d                  ║\n", sistema.getPilotos().size());
        System.out.printf("║  Mecánicos:   %3d                  ║\n", sistema.getMecanicos().size());
        System.out.printf("║  Autos:       %3d                  ║\n", sistema.getAutos().size());
        System.out.printf("║  Carreras:    %3d                  ║\n", sistema.getCarreras().size());
        System.out.println("╚════════════════════════════════════╝\n");
    }
}