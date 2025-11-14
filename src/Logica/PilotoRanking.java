package Logica;

import Base.Piloto;

/**
 * Representa un piloto con sus puntos totales para el ranking.
 * Implementa Comparable para ordenar de mayor a menor puntuación.
 * 
 * @author Tu Nombre
 * @version 1.0
 */
public class PilotoRanking implements Comparable<PilotoRanking> {
    /** Piloto asociado */
    private Piloto piloto;

    /** Puntos totales acumulados */
    private int puntosTotales;

    /**
     * Crea un registro de piloto con sus puntos para el ranking.
     * 
     * @param piloto        Piloto
     * @param puntosTotales Puntos totales acumulados
     */
    public PilotoRanking(Piloto piloto, int puntosTotales) {
        this.piloto = piloto;
        this.puntosTotales = puntosTotales;
    }

    /**
     * Obtiene el piloto.
     * 
     * @return Piloto
     */
    public Piloto getPiloto() {
        return piloto;
    }

    /**
     * Obtiene los puntos totales.
     * 
     * @return Puntos totales
     */
    public int getPuntosTotales() {
        return puntosTotales;
    }

    /**
     * Compara dos pilotos por puntos de mayor a menor.
     * 
     * @param otro Otro piloto a comparar
     * @return Negativo si este tiene más puntos, positivo si tiene menos, 0 si
     *         iguales
     */
    @Override
    public int compareTo(PilotoRanking otro) {
        return Integer.compare(otro.puntosTotales, this.puntosTotales);
    }

    /**
     * Representación en texto del piloto con sus puntos.
     * 
     * @return String con formato "Nombre - X pts"
     */
    @Override
    public String toString() {
        return piloto.getNombreCompleto() + " - " + puntosTotales + " pts";
    }
}