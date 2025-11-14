package Base;

import java.util.*;

/**
 * Representa un piloto de Fórmula 1.
 * Mantiene estadísticas de carrera y el histórico de escuderías.
 * Hereda de {@link Persona}.
 * 
 * @author Alex
 * @version 1.0
 */
public class Piloto extends Persona {

    /** Número de competencia del piloto (ej: 44 para Hamilton) */
    private int numeroCompetencia;

    /** Total de victorias (1° lugar) */
    private int victorias;

    /** Total de 2° y 3° lugares */
    private int podiosPositivos;

    /** Total de vueltas más rápidas logradas */
    private int vueltasRapidas;

    /** Total de podios (1°, 2° y 3°) */
    private int podios;

    /** Histórico de contratos con escuderías */
    private List<PilotoEscuderia> pilotoEscuderias;

    /** Participaciones en carreras */
    private List<AutoPiloto> autoPilotos;

    /**
     * Constructor por defecto.
     */
    public Piloto() {
        super();
        this.pilotoEscuderias = new ArrayList<>();
        this.autoPilotos = new ArrayList<>();
    }

    /**
     * Crea un piloto con número de competencia.
     * 
     * @param dni               DNI del piloto
     * @param nombre            Nombre del piloto
     * @param apellido          Apellido del piloto
     * @param numeroCompetencia Número de competencia (1-99)
     */
    public Piloto(String dni, String nombre, String apellido, int numeroCompetencia) {
        super(dni, nombre, apellido);
        this.numeroCompetencia = numeroCompetencia;
        this.victorias = 0;
        this.podiosPositivos = 0;
        this.vueltasRapidas = 0;
        this.podios = 0;
        this.pilotoEscuderias = new ArrayList<>();
        this.autoPilotos = new ArrayList<>();
    }

    /** @return Número de competencia */
    public int getNumeroCompetencia() {
        return numeroCompetencia;
    }

    /** @return Total de victorias */
    public int getVictorias() {
        return victorias;
    }

    /** @return Total de 2° y 3° lugares */
    public int getPodiosPositivos() {
        return podiosPositivos;
    }

    /** @return Total de vueltas rápidas */
    public int getVueltasRapidas() {
        return vueltasRapidas;
    }

    /** @return Total de podios */
    public int getPodios() {
        return podios;
    }

    /** @param numeroCompetencia Nuevo número */
    public void setNumeroCompetencia(int numeroCompetencia) {
        this.numeroCompetencia = numeroCompetencia;
    }

    /** @param victorias Nuevas victorias */
    public void setVictorias(int victorias) {
        this.victorias = victorias;
    }

    /** @param podiosPositivos Nuevos podios positivos */
    public void setPodiosPositivos(int podiosPositivos) {
        this.podiosPositivos = podiosPositivos;
    }

    /** @param vueltasRapidas Nuevas vueltas rápidas */
    public void setVueltasRapidas(int vueltasRapidas) {
        this.vueltasRapidas = vueltasRapidas;
    }

    /** @param podios Nuevos podios */
    public void setPodios(int podios) {
        this.podios = podios;
    }

    /** @return Histórico de escuderías */
    public List<PilotoEscuderia> getPilotoEscuderias() {
        return pilotoEscuderias;
    }

    /** @return Participaciones en carreras */
    public List<AutoPiloto> getAutoPilotos() {
        return autoPilotos;
    }

    /** @param pilotoEscuderias Nuevo histórico */
    public void setPilotoEscuderias(List<PilotoEscuderia> pilotoEscuderias) {
        this.pilotoEscuderias = pilotoEscuderias;
    }

    /** @param autoPilotos Nuevas participaciones */
    public void setAutoPilotos(List<AutoPiloto> autoPilotos) {
        this.autoPilotos = autoPilotos;
    }

    /**
     * Agrega un contrato con escudería.
     * 
     * @param pilotoEscuderia Contrato a agregar
     */
    public void agregarPilotoEscuderia(PilotoEscuderia pilotoEscuderia) {
        if (!this.pilotoEscuderias.contains(pilotoEscuderia)) {
            this.pilotoEscuderias.add(pilotoEscuderia);
        }
    }

    /**
     * Agrega una participación en carrera.
     * 
     * @param autoPiloto Participación a agregar
     */
    public void agregarAutoPiloto(AutoPiloto autoPiloto) {
        if (!this.autoPilotos.contains(autoPiloto)) {
            this.autoPilotos.add(autoPiloto);
        }
    }

    /**
     * Calcula el total de puntos sumando todas las participaciones.
     * 
     * @return Puntos totales acumulados
     */
    public int calcularPuntosTotales() {
        int puntos = 0;
        for (AutoPiloto ap : autoPilotos) {
            puntos += ap.getPuntos();
        }
        return puntos;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Piloto piloto = (Piloto) obj;
        return getDni() != null && getDni().equals(piloto.getDni());
    }

    @Override
    public int hashCode() {
        return getDni() != null ? getDni().hashCode() : 0;
    }

    @Override
    public String toString() {
        return "#" + numeroCompetencia + " - " + getNombreCompleto();
    }
}