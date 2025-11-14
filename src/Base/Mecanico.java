package Base;

import java.util.*;

/**
 * Representa un mecánico de Fórmula 1 con una especialidad técnica.
 * Un mecánico puede trabajar para múltiples escuderías (relación muchos a
 * muchos).
 * Hereda de {@link Persona}.
 * 
 * @author Alex
 * @version 1.0
 */
public class Mecanico extends Persona {

    /** Especialidad técnica del mecánico */
    private Especialidad especialidad;

    /** Años de experiencia en F1 */
    private int aniosExperiencia;

    /** Escuderías donde trabaja (relación muchos a muchos) */
    private List<Escuderia> escuderias;

    /**
     * Constructor por defecto.
     */
    public Mecanico() {
        super();
        this.escuderias = new ArrayList<>();
    }

    /**
     * Crea un mecánico con datos básicos.
     * 
     * @param dni              DNI del mecánico
     * @param nombre           Nombre del mecánico
     * @param apellido         Apellido del mecánico
     * @param especialidad     Especialidad técnica
     * @param aniosExperiencia Años de experiencia
     */
    public Mecanico(String dni, String nombre, String apellido, Especialidad especialidad, int aniosExperiencia) {
        super(dni, nombre, apellido);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
        this.escuderias = new ArrayList<>();
    }

    /**
     * Crea un mecánico con país.
     * 
     * @param dni              DNI del mecánico
     * @param nombre           Nombre del mecánico
     * @param apellido         Apellido del mecánico
     * @param especialidad     Especialidad técnica
     * @param aniosExperiencia Años de experiencia
     * @param pais             País de origen
     */
    public Mecanico(String dni, String nombre, String apellido, Especialidad especialidad, int aniosExperiencia,
            Pais pais) {
        super(dni, nombre, apellido, pais);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
        this.escuderias = new ArrayList<>();
    }

    /** @return Especialidad del mecánico */
    public Especialidad getEspecialidad() {
        return especialidad;
    }

    /** @return Años de experiencia */
    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    /** @param especialidad Nueva especialidad */
    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }

    /** @param aniosExperiencia Nuevos años de experiencia */
    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    /** @return Lista de escuderías donde trabaja */
    public List<Escuderia> getEscuderias() {
        return escuderias;
    }

    /** @param escuderias Nueva lista de escuderías */
    public void setEscuderias(List<Escuderia> escuderias) {
        this.escuderias = escuderias;
    }

    /**
     * Agrega una escudería donde trabaja.
     * 
     * @param escuderia Escudería a agregar
     */
    public void agregarEscuderia(Escuderia escuderia) {
        if (!this.escuderias.contains(escuderia)) {
            this.escuderias.add(escuderia);
        }
    }

    /**
     * Remueve una escudería.
     * 
     * @param escuderia Escudería a remover
     */
    public void removerEscuderia(Escuderia escuderia) {
        this.escuderias.remove(escuderia);
    }

    /**
     * Verifica si trabaja en alguna escudería.
     * 
     * @return true si trabaja en al menos una escudería
     */
    public boolean tieneEscuderia() {
        return !escuderias.isEmpty();
    }

    @Override
    public String toString() {
        String info = getNombreCompleto() + " - Especialidad: " + especialidad +
                " - Experiencia: " + "(" + getAniosExperiencia() + " años)";

        if (getPais() != null) {
            info += " - " + getPais().getDescripcion();
        }

        if (!escuderias.isEmpty()) {
            info += " [Trabaja en: ";
            for (int i = 0; i < escuderias.size(); i++) {
                info += escuderias.get(i).getNombre();
                if (i < escuderias.size() - 1) {
                    info += ", ";
                }
            }
            info += "]";
        }
        return info;
    }
}