package Base;

/**
 * Clase asociativa que representa la participación de un piloto con un auto en
 * una carrera.
 * Registra resultados y calcula automáticamente los puntos según el reglamento
 * F1.
 * 
 * Puntuación: 1°=25pts, 2°=18pts, 3°=15pts, 4°=12pts, 5°=10pts,
 * 6°=8pts, 7°=6pts, 8°=4pts, 9°=2pts, 10°=1pt
 * +1pt por vuelta rápida (solo top 10)
 * 
 * @author Alex
 * @version 1.0
 */
public class AutoPiloto {

    /** Fecha de asignación (formato: yyyy/MM/dd) */
    private String fechaAsignacion;

    /** Posición final (1-20, 0=sin resultado) */
    private int posicion;

    /** Puntos obtenidos (calculados automáticamente) */
    private int puntos;

    /** Indica si logró la vuelta más rápida */
    private boolean vueltaRapida;

    /** Indica si es podio (posiciones 1-3) */
    private boolean podio;

    /** Previene registro duplicado de resultados */
    private boolean resultadoRegistrado = false;

    /** Piloto que participó */
    private Piloto piloto;

    /** Auto utilizado */
    private Auto auto;

    /** Carrera donde participó */
    private Carrera carrera;

    /** Tabla de puntos F1 oficial */
    private static final int[] TABLA_PUNTOS = {
            25, 18, 15, 12, 10, 8, 6, 4, 2, 1
    };

    /**
     * Constructor por defecto.
     */
    public AutoPiloto() {
        this.posicion = 0;
        this.puntos = 0;
        this.vueltaRapida = false;
        this.podio = false;
    }

    /**
     * Crea una asignación sin resultado.
     * 
     * @param fechaAsignacion Fecha de asignación
     * @param piloto          Piloto asignado
     * @param auto            Auto asignado
     * @param carrera         Carrera correspondiente
     */
    public AutoPiloto(String fechaAsignacion, Piloto piloto, Auto auto, Carrera carrera) {
        this.fechaAsignacion = fechaAsignacion;
        this.piloto = piloto;
        this.auto = auto;
        this.carrera = carrera;
        this.posicion = 0;
        this.puntos = 0;
        this.vueltaRapida = false;
        this.podio = false;

        if (piloto != null && !piloto.getAutoPilotos().contains(this)) {
            piloto.agregarAutoPiloto(this);
        }
        if (auto != null && !auto.getAutoPilotos().contains(this)) {
            auto.agregarAutoPiloto(this);
        }
        if (carrera != null && !carrera.getAutoPilotos().contains(this)) {
            carrera.agregarAutoPiloto(this);
        }
    }

    /**
     * Crea una asignación con resultado inmediato.
     * 
     * @param fechaAsignacion Fecha de asignación
     * @param posicion        Posición final (1-20)
     * @param vueltaRapida    Si logró vuelta rápida
     * @param piloto          Piloto asignado
     * @param auto            Auto asignado
     * @param carrera         Carrera correspondiente
     */
    public AutoPiloto(String fechaAsignacion, int posicion, boolean vueltaRapida,
            Piloto piloto, Auto auto, Carrera carrera) {
        this(fechaAsignacion, piloto, auto, carrera);
        this.posicion = posicion;
        this.vueltaRapida = vueltaRapida;
        registrarResultado(posicion, vueltaRapida);
    }

    /** @return Fecha de asignación */
    public String getFechaAsignacion() {
        return fechaAsignacion;
    }

    /** @return Posición final */
    public int getPosicion() {
        return posicion;
    }

    /** @return Puntos obtenidos */
    public int getPuntos() {
        return puntos;
    }

    /** @return Piloto */
    public Piloto getPiloto() {
        return piloto;
    }

    /** @return Auto */
    public Auto getAuto() {
        return auto;
    }

    /** @return Carrera */
    public Carrera getCarrera() {
        return carrera;
    }

    /** @return Si logró vuelta rápida */
    public boolean isVueltaRapida() {
        return vueltaRapida;
    }

    /** @return Si es podio */
    public boolean isPodio() {
        return podio;
    }

    /** @param fechaAsignacion Nueva fecha */
    public void setFechaAsignacion(String fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }

    /** @param posicion Nueva posición (recalcula puntos) */
    public void setPosicion(int posicion) {
        this.posicion = posicion;
        calcularPuntos();
    }

    /** @param puntos Nuevos puntos */
    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    /** @param piloto Nuevo piloto */
    public void setPiloto(Piloto piloto) {
        this.piloto = piloto;
    }

    /** @param auto Nuevo auto */
    public void setAuto(Auto auto) {
        this.auto = auto;
    }

    /** @param carrera Nueva carrera */
    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
    }

    /** @param vueltaRapida Si logró vuelta rápida */
    public void setVueltaRapida(boolean vueltaRapida) {
        this.vueltaRapida = vueltaRapida;
    }

    /** @param podio Si es podio */
    public void setPodio(boolean podio) {
        this.podio = podio;
    }

    /**
     * Calcula puntos según reglamento F1.
     * Top 10 suma puntos base, +1 si tiene vuelta rápida.
     */
    public void calcularPuntos() {
        if (posicion <= 0) {
            this.puntos = 0;
            return;
        }

        if (posicion <= TABLA_PUNTOS.length) {
            this.puntos = TABLA_PUNTOS[posicion - 1];
        } else {
            this.puntos = 0;
        }

        if (vueltaRapida && posicion <= 10) {
            this.puntos++;
        }
    }

    /**
     * Determina si es podio (posiciones 1-3).
     */
    public void determinarPodio() {
        this.podio = (posicion > 0 && posicion <= 3);
    }

    /**
     * Verifica si es victoria (1° lugar).
     * 
     * @return true si es 1°
     */
    public boolean esVictoria() {
        return posicion == 1;
    }

    /**
     * Registra el resultado y actualiza estadísticas del piloto.
     * Solo se puede ejecutar una vez por participación.
     * 
     * @param posicion     Posición final
     * @param vueltaRapida Si logró vuelta rápida
     */
    public void registrarResultado(int posicion, boolean vueltaRapida) {
        if (resultadoRegistrado)
            return;

        this.posicion = posicion;
        this.vueltaRapida = vueltaRapida;

        calcularPuntos();
        determinarPodio();

        if (piloto != null) {
            if (esVictoria()) {
                piloto.setVictorias(piloto.getVictorias() + 1);
            }
            if (podio) {
                piloto.setPodios(piloto.getPodios() + 1);
                if (posicion >= 2 && posicion <= 3) {
                    piloto.setPodiosPositivos(piloto.getPodiosPositivos() + 1);
                }
            }
            if (vueltaRapida) {
                piloto.setVueltasRapidas(piloto.getVueltasRapidas() + 1);
            }
        }
        resultadoRegistrado = true;
    }

    /**
     * Recalcula puntos y podio.
     */
    public void actualizarResultados() {
        calcularPuntos();
        determinarPodio();
    }

    @Override
    public String toString() {
        String pilotoNombre = piloto != null ? piloto.getNombreCompleto() : "Sin piloto";
        String autoModelo = auto != null ? auto.getModelo() : "Sin auto";
        String carreraNombre = carrera != null ? carrera.getNombreCarrera() : "Sin carrera";

        if (posicion > 0) {
            return pilotoNombre + " - " + autoModelo + " - " + carreraNombre +
                    " | Posicion: " + posicion + "°  | Pts: " + puntos +
                    (vueltaRapida ? " | VR" : "") +
                    (podio ? " | PODIO" : "");
        } else {
            return pilotoNombre + " - " + autoModelo + " - " + carreraNombre + " (Sin resultado)";
        }
    }
}