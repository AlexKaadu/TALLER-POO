package Base;

/**
 * Clase asociativa que representa el contrato entre un piloto y una escudería.
 * Mantiene las fechas de inicio y fin del contrato (relación muchos a muchos).
 * 
 * @author Alex
 * @version 1.0
 */
public class PilotoEscuderia {

    /** Fecha de inicio del contrato (formato: yyyy/MM/dd) */
    private String desdeFecha;

    /** Fecha de fin del contrato (null si está activo) */
    private String hastaFecha;

    /** Escudería del contrato */
    private Escuderia escuderia;

    /** Piloto contratado */
    private Piloto piloto;

    /**
     * Constructor por defecto.
     */
    public PilotoEscuderia() {
    }

    /**
     * Crea un contrato con fechas de inicio y fin.
     * 
     * @param desdeFecha Fecha de inicio
     * @param hastaFecha Fecha de fin (null si es indefinido)
     * @param piloto     Piloto contratado
     * @param escuderia  Escudería contratante
     */
    public PilotoEscuderia(String desdeFecha, String hastaFecha, Piloto piloto, Escuderia escuderia) {
        this.desdeFecha = desdeFecha;
        this.hastaFecha = hastaFecha;
        this.piloto = piloto;
        this.escuderia = escuderia;

        if (piloto != null && !piloto.getPilotoEscuderias().contains(this)) {
            piloto.agregarPilotoEscuderia(this);
        }

        if (escuderia != null && !escuderia.getPilotoEscuderias().contains(this)) {
            escuderia.agregarPilotoEscuderia(this);
        }
    }

    /**
     * Crea un contrato activo (sin fecha de fin).
     * 
     * @param desdeFecha Fecha de inicio
     * @param piloto     Piloto contratado
     * @param escuderia  Escudería contratante
     */
    public PilotoEscuderia(String desdeFecha, Piloto piloto, Escuderia escuderia) {
        this.desdeFecha = desdeFecha;
        this.hastaFecha = null;
        this.piloto = piloto;
        this.escuderia = escuderia;
    }

    /** @return Fecha de inicio */
    public String getDesdeFecha() {
        return desdeFecha;
    }

    /** @return Fecha de fin (null si activo) */
    public String getHastaFecha() {
        return hastaFecha;
    }

    /** @return Piloto del contrato */
    public Piloto getPiloto() {
        return piloto;
    }

    /** @return Escudería del contrato */
    public Escuderia getEscuderia() {
        return escuderia;
    }

    /** @param desdeFecha Nueva fecha de inicio */
    public void setDesdeFecha(String desdeFecha) {
        this.desdeFecha = desdeFecha;
    }

    /** @param hastaFecha Nueva fecha de fin */
    public void setHastaFecha(String hastaFecha) {
        this.hastaFecha = hastaFecha;
    }

    /** @param piloto Nuevo piloto */
    public void setPiloto(Piloto piloto) {
        this.piloto = piloto;
    }

    /** @param escuderia Nueva escudería */
    public void setEscuderia(Escuderia escuderia) {
        this.escuderia = escuderia;
    }

    /**
     * Verifica si el contrato está activo.
     * 
     * @return true si no tiene fecha de fin
     */
    public boolean estaActivo() {
        return hastaFecha == null || hastaFecha.isEmpty();
    }

    @Override
    public String toString() {
        String pilotoNombre = piloto != null ? piloto.getNombreCompleto() : "Sin piloto";
        String escuderiaNombre = escuderia != null ? escuderia.getNombre() : "Sin escuderia";
        String periodo = "Desde: " + desdeFecha +
                (hastaFecha != null && !hastaFecha.isEmpty()
                        ? " Hasta: " + hastaFecha
                        : " (Activo)");
        return pilotoNombre + " - " + escuderiaNombre + " [" + periodo + "]";
    }
}
