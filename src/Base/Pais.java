package Base;

import java.util.*;

/**
 * Representa un país en el contexto de la Fórmula 1.
 * Agrupa escuderías, circuitos, carreras y personas (pilotos y mecánicos)
 * asociadas al país.
 * 
 * @author Alex
 * @version 1.0
 */
public class Pais {

    /** Identificador único del país */
    private int idPais;

    /** Nombre del país */
    private String descripcion;

    /** Escuderías del país */
    private List<Escuderia> escuderias;

    /** Circuitos ubicados en el país */
    private List<Circuito> circuitos;

    /** Carreras realizadas en el país */
    private List<Carrera> carreras;

    /** Personas (pilotos y mecánicos) del país */
    private List<Persona> personas;

    /**
     * Constructor por defecto.
     */
    public Pais() {
        this.escuderias = new ArrayList<>();
        this.circuitos = new ArrayList<>();
        this.carreras = new ArrayList<>();
        this.personas = new ArrayList<>();
    }

    /**
     * Crea un país con identificador y nombre.
     * 
     * @param idPais      ID del país
     * @param descripcion Nombre del país
     */
    public Pais(int idPais, String descripcion) {
        this();
        this.idPais = idPais;
        this.descripcion = descripcion;
    }

    /** @return ID del país */
    public int getIdPais() {
        return idPais;
    }

    /** @return Nombre del país */
    public String getDescripcion() {
        return descripcion;
    }

    /** @param idPais Nuevo ID */
    public void setIdPais(int idPais) {
        this.idPais = idPais;
    }

    /** @param descripcion Nuevo nombre */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /** @return Lista de escuderías */
    public List<Escuderia> getEscuderias() {
        return escuderias;
    }

    /** @return Lista de circuitos */
    public List<Circuito> getCircuitos() {
        return circuitos;
    }

    /** @return Lista de carreras */
    public List<Carrera> getCarreras() {
        return carreras;
    }

    /** @return Lista de personas */
    public List<Persona> getPersonas() {
        return personas;
    }

    /** @param escuderias Nueva lista de escuderías */
    public void setEscuderias(List<Escuderia> escuderias) {
        this.escuderias = escuderias;
    }

    /** @param circuitos Nueva lista de circuitos */
    public void setCircuitos(List<Circuito> circuitos) {
        this.circuitos = circuitos;
    }

    /** @param carreras Nueva lista de carreras */
    public void setCarreras(List<Carrera> carreras) {
        this.carreras = carreras;
    }

    /** @param personas Nueva lista de personas */
    public void setPersonas(List<Persona> personas) {
        this.personas = personas;
    }

    /**
     * Agrega una escudería al país.
     * 
     * @param escuderia Escudería a agregar
     */
    public void agregarEscuderia(Escuderia escuderia) {
        if (!this.escuderias.contains(escuderia)) {
            this.escuderias.add(escuderia);
        }
    }

    /**
     * Agrega un circuito al país.
     * 
     * @param circuito Circuito a agregar
     */
    public void agregarCircuito(Circuito circuito) {
        if (!this.circuitos.contains(circuito)) {
            this.circuitos.add(circuito);
        }
    }

    /**
     * Agrega una carrera al país.
     * 
     * @param carrera Carrera a agregar
     */
    public void agregarCarrera(Carrera carrera) {
        if (!this.carreras.contains(carrera)) {
            this.carreras.add(carrera);
        }
    }

    /**
     * Agrega una persona al país.
     * 
     * @param persona Persona a agregar
     */
    public void agregarPersona(Persona persona) {
        if (!this.personas.contains(persona)) {
            this.personas.add(persona);
        }
    }

    @Override
    public String toString() {
        return "(" + idPais + ") " + descripcion;
    }
}