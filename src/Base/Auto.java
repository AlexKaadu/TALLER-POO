package Base;

import java.util.*;

/**
 * Representa un automóvil de Fórmula 1 perteneciente a una escudería.
 * Mantiene registro de todas sus participaciones en carreras.
 * 
 * @author Alex
 * @version 1.0
 */
public class Auto {

    /** Modelo del automóvil (ej: "SF-25", "RB21") */
    private String modelo;

    /** Especificación del motor (ej: "Ferrari V6") */
    private String motor;

    /** Escudería propietaria del auto */
    private Escuderia escuderia;

    /** Participaciones del auto en carreras */
    private List<AutoPiloto> autoPilotos;

    /**
     * Constructor por defecto.
     */
    public Auto() {
        this.autoPilotos = new ArrayList<>();
    }

    /**
     * Crea un auto con modelo y motor.
     * 
     * @param modelo Modelo del auto
     * @param motor  Especificación del motor
     */
    public Auto(String modelo, String motor) {
        this.modelo = modelo;
        this.motor = motor;
        this.autoPilotos = new ArrayList<>();
    }

    /**
     * Crea un auto asociado a una escudería.
     * 
     * @param modelo    Modelo del auto
     * @param motor     Especificación del motor
     * @param escuderia Escudería propietaria
     */
    public Auto(String modelo, String motor, Escuderia escuderia) {
        this.modelo = modelo;
        this.motor = motor;
        this.escuderia = escuderia;
        this.autoPilotos = new ArrayList<>();

        if (escuderia != null && !escuderia.getAutos().contains(this)) {
            escuderia.agregarAuto(this);
        }
    }

    /** @return Modelo del auto */
    public String getModelo() {
        return modelo;
    }

    /** @return Especificación del motor */
    public String getMotor() {
        return motor;
    }

    /** @return Escudería propietaria */
    public Escuderia getEscuderia() {
        return escuderia;
    }

    /** @return Lista de participaciones */
    public List<AutoPiloto> getAutoPilotos() {
        return autoPilotos;
    }

    /** @param modelo Nuevo modelo */
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    /** @param motor Nuevo motor */
    public void setMotor(String motor) {
        this.motor = motor;
    }

    /** @param escuderia Nueva escudería */
    public void setEscuderia(Escuderia escuderia) {
        this.escuderia = escuderia;
    }

    /** @param autoPilotos Nueva lista de participaciones */
    public void setAutoPilotos(List<AutoPiloto> autoPilotos) {
        this.autoPilotos = autoPilotos;
    }

    /**
     * Agrega una participación del auto.
     * 
     * @param autoPiloto Participación a agregar
     */
    public void agregarAutoPiloto(AutoPiloto autoPiloto) {
        if (!this.autoPilotos.contains(autoPiloto)) {
            this.autoPilotos.add(autoPiloto);
        }
    }

    /**
     * Verifica si el auto está asignado a una carrera.
     * 
     * @param carrera Carrera a verificar
     * @return true si está asignado
     */
    public boolean estaAsignadoEnCarrera(Carrera carrera) {
        for (AutoPiloto ap : autoPilotos) {
            if (ap.getCarrera() != null && ap.getCarrera().equals(carrera)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return modelo + " - " + motor +
                (escuderia != null ? " (" + escuderia.getNombre() + ")" : "");
    }
}