package Logica;

import java.util.*;
import Base.*;

/**
 * Clase SistemaF1
 * Gestiona la lógica del sistema de Fórmula 1
 * Centraliza registros, validaciones e informes
 */

public class SistemaF1 {
    /**
     * Devuelve la cantidad de veces que un piloto corrió en un circuito determinado
     * 
     * @param piloto   El piloto a consultar
     * @param circuito El circuito a consultar
     * @return cantidad de participaciones
     */

    private List<Pais> paises;
    private List<Escuderia> escuderias;
    private List<Piloto> pilotos;
    private List<Mecanico> mecanicos;
    private List<Auto> autos;
    private List<Circuito> circuitos;
    private List<Carrera> carreras;
    private List<PilotoEscuderia> pilotoEscuderias;
    private List<AutoPiloto> autoPilotos;

    public SistemaF1() {
        this.paises = new ArrayList<>();
        this.escuderias = new ArrayList<>();
        this.pilotos = new ArrayList<>();
        this.mecanicos = new ArrayList<>();
        this.autos = new ArrayList<>();
        this.circuitos = new ArrayList<>();
        this.carreras = new ArrayList<>();
        this.pilotoEscuderias = new ArrayList<>();
        this.autoPilotos = new ArrayList<>();
    }

    // ============================== GETTERS ================================

    public List<Pais> getPaises() {
        return paises;
    }

    /**
     * Método de depuración: muestra todas las carreras, sus fechas y participantes
     * con posición y puntos
     */
    public void depurarCarrerasYResultados() {
        System.out.println("==== DEPURACIÓN DE CARRERAS Y RESULTADOS ====");
        if (carreras == null || carreras.isEmpty()) {
            System.out.println("No hay carreras cargadas.");
            return;
        }
        for (Carrera carrera : carreras) {
            System.out.println("Carrera: " + carrera.getNombreCarrera());
            System.out.println("Fecha: " + carrera.getFechaRealizacion());
            List<AutoPiloto> participantes = carrera.getAutoPilotos();
            if (participantes == null || participantes.isEmpty()) {
                System.out.println("  Sin participantes.");
            } else {
                for (AutoPiloto ap : participantes) {
                    String piloto = ap.getPiloto() != null ? ap.getPiloto().getNombreCompleto() : "N/A";
                    String auto = ap.getAuto() != null ? ap.getAuto().getModelo() : "N/A";
                    System.out.println("  Piloto: " + piloto + ", Auto: " + auto + ", Posición: " + ap.getPosicion()
                            + ", Puntos: " + ap.getPuntos());
                }
            }
        }
        System.out.println("==== FIN DEPURACIÓN ====");
    }

    public List<Escuderia> getEscuderias() {
        return escuderias;
    }

    public List<Piloto> getPilotos() {
        return pilotos;
    }

    public List<Mecanico> getMecanicos() {
        return mecanicos;
    }

    public List<Auto> getAutos() {
        return autos;
    }

    public List<Circuito> getCircuitos() {
        return circuitos;
    }

    public List<Carrera> getCarreras() {
        return carreras;
    }

    public List<PilotoEscuderia> getPilotoEscuderias() {
        return pilotoEscuderias;
    }

    public List<AutoPiloto> getAutoPilotos() {
        return autoPilotos;
    }

    // ===================== METODOS DE REGISTRO =============================

    public void registrarPais(Pais pais) {
        if (!paises.contains(pais)) {
            paises.add(pais);
        }
    }

    public void registrarEscuderia(Escuderia escuderia) {
        if (!escuderias.contains(escuderia)) {
            escuderias.add(escuderia);
        }
    }

    public void RegistrarPiloto(Piloto piloto) {
        if (!pilotos.contains(piloto)) {
            pilotos.add(piloto);
        }
    }

    public void RegistrarMecanico(Mecanico mecanico) {
        if (!mecanicos.contains(mecanico)) {
            mecanicos.add(mecanico);
        }
    }

    public void RegistrarAuto(Auto auto) {
        if (!autos.contains(auto)) {
            autos.add(auto);
        }
    }

    public void RegistrarCircuito(Circuito circuito) {
        if (!circuitos.contains(circuito)) {
            circuitos.add(circuito);
        }
    }

    public void RegistrarCarrera(Carrera carrera) {
        if (!carreras.contains(carrera)) {
            carreras.add(carrera);
        }
    }

    // ===================== METODOS DE ASIGNACION =====================

    public boolean asignarPilotoAEscuderia(Piloto piloto, Escuderia escuderia, String desdeFecha, String hastaFecha) {
        // Validar parámetros
        if (piloto == null || escuderia == null || desdeFecha == null) {
            System.out.println("Error: Datos inválidos");
            return false;
        }
        // Permitir múltiples contratos activos por piloto y escudería
        PilotoEscuderia pe = new PilotoEscuderia(desdeFecha, hastaFecha, piloto, escuderia);
        pilotoEscuderias.add(pe);
        System.out.println("Contrato registrado: " + piloto.getNombreCompleto() +
                " → " + escuderia.getNombre());
        return true;
    }

    public boolean asignarPilotoACarrera(Piloto piloto, Auto auto, Carrera carrera, String fechaAsignacion) {
        if (!validarPilotoNoParticipaEnCarrera(piloto, carrera))
            return false;
        if (!validarAutoNoAsignadoEnCarrera(auto, carrera))
            return false;
        if (!validarPilotoNoTieneOtroAutoEnCarrera(piloto, carrera))
            return false;
        if (!validarFechaAsignacionNoMayorQueCarrera(fechaAsignacion, carrera))
            return false;
        if (!validarPilotoTieneContratoConEscuderia(piloto, auto))
            return false;

        // Si pasa todas las validaciones, crear la asignación
        AutoPiloto ap = new AutoPiloto(fechaAsignacion, piloto, auto, carrera);
        autoPilotos.add(ap);
        System.out.println("Asignación exitosa: " + piloto.getNombreCompleto() +
                " → " + auto.getModelo());
        return true;
    }
    // ============================== VALIDACIONES ADICIONALES
    // ================================

    public boolean validarPilotoNoParticipaEnCarrera(Piloto piloto, Carrera carrera) {
        if (carrera.pilotoYaParticipa(piloto)) {
            System.out.println(
                    "Error: El piloto " + piloto.getNombreCompleto() + " ya está participando en esta carrera");
            return false;
        }
        return true;
    }

    public boolean validarAutoNoAsignadoEnCarrera(Auto auto, Carrera carrera) {
        if (carrera.autoYaAsignado(auto)) {
            System.out
                    .println("Error: El auto " + auto.getModelo() + " ya está asignado a otro piloto en esta carrera");
            return false;
        }
        return true;
    }

    public boolean validarPilotoNoTieneOtroAutoEnCarrera(Piloto piloto, Carrera carrera) {
        for (AutoPiloto ap : autoPilotos) {
            if (ap.getPiloto().equals(piloto) && ap.getCarrera().equals(carrera)) {
                System.out.println("Error: El piloto " + piloto.getNombreCompleto()
                        + " ya tiene un auto asignado en esta carrera");
                return false;
            }
        }
        return true;
    }

    public boolean validarFechaAsignacionNoMayorQueCarrera(String fechaAsignacion, Carrera carrera) {
        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy/MM/dd");
            Date fechaAsig = sdf.parse(fechaAsignacion);
            Date fechaCarr = sdf.parse(carrera.getFechaRealizacion());
            if (fechaAsig.after(fechaCarr)) {
                System.out.println("Error: La fecha de asignación no puede ser posterior a la fecha de la carrera");
                return false;
            }
        } catch (Exception e) {
            System.out.println("Error al validar fechas: " + e.getMessage());
            return false;
        }
        return true;
    }

    public boolean validarPilotoTieneContratoConEscuderia(Piloto piloto, Auto auto) {
        if (auto.getEscuderia() != null) {
            boolean tieneContrato = false;
            for (PilotoEscuderia pe : piloto.getPilotoEscuderias()) {
                if (pe.getEscuderia().equals(auto.getEscuderia())) {
                    tieneContrato = true;
                    break;
                }
            }
            if (!tieneContrato) {
                System.out.println("Error: El piloto " + piloto.getNombreCompleto()
                        + " no tiene contrato con la escudería " + auto.getEscuderia().getNombre());
                return false;
            }
        }
        return true;
    }

    public boolean asignarMecanicoAEscuderia(Mecanico mecanico, Escuderia escuderia, String fechaAsignacion) {
        if (mecanico == null || escuderia == null) {
            System.out.println("Error: Mecanico o escuderia nulos");
            return false;
        }
        // Bidireccionalidad
        escuderia.agregarMecanico(mecanico);
        // Puedes guardar la fecha si lo necesitas en una clase de relación
        System.out.println("Asignación exitosa: " + mecanico.getNombreCompleto() + " → " + escuderia.getNombre());
        return true;
    }

    // ========================= MÉTODOS DE RESULTADOS =====================

    public boolean registrarResultadoCarrera(Piloto piloto, Carrera carrera, int posicion, boolean vueltaRapida) {
        // Validar parámetros
        if (piloto == null || carrera == null) {
            System.out.println("Error: Piloto o carrera inválidos");
            return false;
        }

        // CONTROL 3: Validar que la posición sea válida (entre 1 y 20 típicamente)
        if (posicion < 1 || posicion > 20) {
            System.out.println("Error: Posición inválida. Debe estar entre 1 y 20");
            return false;
        }

        // Buscar la participación del piloto en la carrera
        for (AutoPiloto ap : autoPilotos) {
            if (ap.getPiloto().equals(piloto) && ap.getCarrera().equals(carrera)) {

                // Verificar si ya tiene resultado registrado
                if (ap.getPosicion() > 0) {
                    System.out.println("Advertencia: El piloto ya tiene un resultado registrado. Se actualizará.");
                }

                // Registrar resultado (automáticamente calcula puntos según tabla oficial)
                ap.registrarResultado(posicion, vueltaRapida);
                System.out.println("Resultado registrado: " + piloto.getNombreCompleto() +
                        " - Posición: " + posicion + "° - Puntos: " + ap.getPuntos());
                return true;
            }
        }

        System.out.println("Error: No se encontró la participación del piloto en esta carrera");
        return false;
    }

    // ============================== VALIDACIONES ADICIONALES
    // ================================
    public boolean validarPosicionesCarrera(Carrera carrera) {
        if (carrera == null)
            return false;

        List<Integer> posiciones = new ArrayList<>();

        for (AutoPiloto ap : carrera.getAutoPilotos()) {
            if (ap.getPosicion() > 0) {
                // Verificar duplicados
                if (posiciones.contains(ap.getPosicion())) {
                    System.out.println("Error: Posicion duplicada " + ap.getPosicion() +
                            " en " + carrera.getNombreCarrera());
                    return false;
                }
                posiciones.add(ap.getPosicion());
            }
        }

        System.out.println("Posiciones validas en " + carrera.getNombreCarrera());
        return true;
    }

    // ============================== MÉTODOS DE INFORME
    // ================================

    // Resultados detallados de cada carrera en un rango de fechas
    public List<String> generarInformeResultadosPorFecha(String desde, String hasta) {
        List<String> informe = new ArrayList<>();

        // Validar
        if (desde == null || hasta == null || carreras == null) {
            informe.add("Error: Datos inválidos");
            return informe;
        }

        // Título
        informe.add("=== RESULTADOS DE CARRERAS ===");
        informe.add("Período: " + desde + " a " + hasta);
        informe.add("");

        int totalCarreras = 0;

        // Por cada carrera
        for (Carrera carrera : carreras) {
            if (carrera == null || carrera.getFechaRealizacion() == null)
                continue;

            String fecha = carrera.getFechaRealizacion();

            // Si está en el rango
            if (fecha.compareTo(desde) >= 0 && fecha.compareTo(hasta) <= 0) {

                // Buscar participantes con resultado
                List<AutoPiloto> participantes = new ArrayList<>();
                for (AutoPiloto ap : carrera.getAutoPilotos()) {
                    if (ap != null && ap.getPosicion() > 0) {
                        participantes.add(ap);
                    }
                }

                // Si hay resultados
                if (!participantes.isEmpty()) {
                    totalCarreras++;

                    // Ordenar por posición
                    participantes.sort((p1, p2) -> Integer.compare(p1.getPosicion(), p2.getPosicion()));

                    // Información de la carrera
                    informe.add("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                    informe.add(carrera.getNombreCarrera());
                    informe.add("Fecha: " + fecha + " - Circuito: " +
                            (carrera.getCircuito() != null ? carrera.getCircuito().getNombre() : "N/A"));
                    informe.add("");

                    // Resultados
                    for (AutoPiloto ap : participantes) {
                        String linea = ap.getPosicion() + "°. " +
                                (ap.getPiloto() != null ? ap.getPiloto().getNombreCompleto() : "N/A") +
                                " - " + ap.getPuntos() + " pts";

                        if (ap.isVueltaRapida())
                            linea += " [VR]";
                        if (ap.isPodio())
                            linea += " [PODIO]";

                        informe.add(linea);
                    }
                    informe.add("");
                }
            }
        }

        // Resumen al inicio
        informe.add(2, "Total de carreras: " + totalCarreras);
        informe.add(3, "");

        if (totalCarreras == 0) {
            informe.add("No se encontraron carreras en el rango");
        }

        return informe;
    }

    // Ranking de pilotos según puntos acumulados.
    public List<PilotoRanking> obtenerRankingPilotos() {
        List<PilotoRanking> ranking = new ArrayList<>();
        for (Piloto piloto : pilotos) {
            int puntosTotales = piloto.calcularPuntosTotales();
            ranking.add(new PilotoRanking(piloto, puntosTotales));
        }
        // ORDENAR DE MAYOR A MENOR
        ranking.sort((p1, p2) -> Integer.compare(p2.getPuntosTotales(), p1.getPuntosTotales()));
        return ranking;
    }

    // Informe de autos utilizados por escudería en diferentes carreras.
    public List<AutoCarreras> obtenerAutosPorEscuderia(Escuderia escuderia) {
        List<AutoCarreras> resultado = new ArrayList<>();

        if (escuderia == null || escuderia.getAutos() == null) {
            return resultado;
        }

        for (Auto auto : escuderia.getAutos()) {
            if (auto == null)
                continue;

            AutoCarreras autoCarreras = new AutoCarreras(auto);

            for (AutoPiloto ap : this.autoPilotos) {
                if (ap != null && ap.getAuto() != null &&
                        ap.getAuto().equals(auto) && ap.getCarrera() != null) {
                    autoCarreras.agregarCarrera(ap.getCarrera());
                }
            }

            resultado.add(autoCarreras);
        }

        return resultado;
    }

    // Informe de años de experiencia y especialidad de los mecánicos por escuderia
    public List<String> generarInformeMecanicosPorEscuderia(Escuderia escuderia) {
        List<String> informe = new ArrayList<>();

        if (escuderia == null) {
            informe.add("Error: La escudería especificada no existe");
            return informe;
        }

        // Agregar encabezado de la escudería
        informe.add("Escudería: " + escuderia.getNombre());
        informe.add("Mecánicos:");

        // Obtener la lista de mecánicos directamente de la escudería
        List<Mecanico> mecanicosEscuderia = escuderia.getMecanicos();

        // Si no hay mecánicos, mostrar mensaje
        if (mecanicosEscuderia.isEmpty()) {
            informe.add("  No hay mecánicos registrados en esta escudería");
        } else {
            // Mostrar información de cada mecánico
            for (Mecanico mecanico : mecanicosEscuderia) {
                String lineaMecanico = String.format("  - %s %s: %d años de experiencia, Especialidad: %s",
                        mecanico.getNombre(),
                        mecanico.getApellido(),
                        mecanico.getAniosExperiencia(),
                        mecanico.getEspecialidad());
                informe.add(lineaMecanico);
            }
        }

        return informe;
    }

    // Cantidad de veces que un determinado piloto corrió en un circuito determinado
    public int obtenerParticipacionesPilotoEnCircuito(Piloto piloto, Circuito circuito) {
        if (piloto == null || circuito == null) {
            return 0;
        }

        int cantidad = 0;
        for (AutoPiloto ap : piloto.getAutoPilotos()) {
            if (ap != null && ap.getCarrera() != null &&
                    ap.getCarrera().getCircuito() != null &&
                    ap.getCarrera().getCircuito().equals(circuito)) {
                cantidad++;
            }
        }
        return cantidad;
    }

    // Cantidad de carreras que se corrieron en un circuito determinado
    public int cantidadCarrerasEnCircuito(Circuito circuito) {
        int contador = 0;
        if (circuito == null)
            return 0;
        for (Carrera carrera : carreras) {
            if (carrera != null && circuito.equals(carrera.getCircuito())) {
                contador++;
            }
        }
        return contador;
    }

    // Histórico de podios y victorias de un piloto determinado.
    public List<String> obtenerHistoricoPorPiloto(Piloto piloto) {
        List<String> historico = new ArrayList<>();

        if (piloto == null) {
            historico.add("Error: Piloto nulo");
            return historico;
        }

        historico.add("=== " + piloto.getNombreCompleto() + " ===");
        historico.add("Victorias: " + piloto.getVictorias());
        historico.add("Podios: " + piloto.getPodios());
        historico.add("2° y 3° lugares: " + piloto.getPodiosPositivos());
        historico.add("Vueltas Rápidas: " + piloto.getVueltasRapidas());
        historico.add("");

        // Validar que existe lista de autoPilotos
        if (piloto.getAutoPilotos() == null || piloto.getAutoPilotos().isEmpty()) {
            historico.add("Sin participaciones registradas");
            return historico;
        }

        historico.add("VICTORIAS:");
        boolean tieneVictorias = false;

        for (AutoPiloto ap : piloto.getAutoPilotos()) {
            if (ap == null)
                continue; // Saltar si AutoPiloto es nulo
            if (ap.esVictoria()) {
                tieneVictorias = true;
                if (ap.getCarrera() != null) {
                    historico.add("  1° " + ap.getCarrera().getNombreCarrera() + " - "
                            + ap.getCarrera().getFechaRealizacion());
                }
            }
        }
        if (!tieneVictorias) {
            historico.add("  (Ninguna)");
        }

        return historico;
    }

    /**
     * Crea un piloto, le asigna un contrato con una escudería y un auto para una
     * carrera
     * 
     * @param dni               dni del piloto
     * @param nombre            nombre del piloto
     * @param apellido          apellido del piloto
     * @param numeroCompetencia número de competencia
     * @param pais              país del piloto
     * @param escuderia         escudería a la que se asigna
     * @param desdeFecha        fecha de inicio del contrato (yyyy/MM/dd)
     * @param hastaFecha        fecha de fin del contrato (yyyy/MM/dd)
     * @param auto              auto a asignar
     * @param carrera           carrera a la que se asigna el auto
     * @param fechaAsignacion   fecha de asignación del auto (yyyy/MM/dd)
     * @return el piloto creado
     */
    public Piloto crearPilotoCompleto(String dni, String nombre, String apellido, int numeroCompetencia, Pais pais,
            Escuderia escuderia, String desdeFecha, String hastaFecha,
            Auto auto, Carrera carrera, String fechaAsignacion) {
        // 1. Crear piloto
        Piloto piloto = new Piloto(dni, nombre, apellido, numeroCompetencia);
        piloto.setPais(pais);
        // Solo agregar si no existe un piloto con ese DNI
        boolean existe = false;
        for (Piloto p : this.pilotos) {
            if (p.getDni() != null && p.getDni().equals(dni)) {
                existe = true;
                break;
            }
        }
        if (!existe) {
            this.pilotos.add(piloto);
        }

        // 2. Crear contrato (PilotoEscuderia)
        PilotoEscuderia contrato = new PilotoEscuderia(desdeFecha, hastaFecha, piloto, escuderia);
        this.pilotoEscuderias.add(contrato);
        piloto.getPilotoEscuderias().add(contrato);
        escuderia.getPilotoEscuderias().add(contrato);

        // 3. Asignar auto para la carrera (AutoPiloto) solo si carrera y
        // fechaAsignacion no son null
        if (carrera != null && fechaAsignacion != null) {
            AutoPiloto autoPiloto = new AutoPiloto(fechaAsignacion, piloto, auto, carrera);
            this.autoPilotos.add(autoPiloto);
            piloto.getAutoPilotos().add(autoPiloto);
            auto.getAutoPilotos().add(autoPiloto);
            carrera.getAutoPilotos().add(autoPiloto);
        }

        return piloto;
    }

}
