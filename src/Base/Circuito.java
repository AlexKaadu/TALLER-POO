package Base;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un circuito de Fórmula 1 donde se realizan carreras.
 * Cada circuito pertenece a un país y puede albergar múltiples carreras.
 * 
 * @author Alex
 * @version 1.0
 */
public class Circuito {

    /** Nombre del circuito (ej: "Circuito de Mónaco") */
    private String nombre;

    /** Longitud del circuito en metros */
    private int longitud;

    /** País donde está ubicado el circuito */
    private Pais pais;

    /** Carreras realizadas en este circuito */
    private List<Carrera> carreras;

    /**
     * Constructor por defecto.
     */
    public Circuito() {
        this.carreras = new ArrayList<>();
    }

    /**
     * Crea un circuito en un país específico.
     * 
     * @param nombre   Nombre del circuito
     * @param longitud Longitud en metros
     * @param pais     País del circuito
     */
    public Circuito(String nombre, int longitud, Pais pais) {
        this.nombre = nombre;
        this.longitud = longitud;
        this.pais = pais;
        this.carreras = new ArrayList<>();

        if (pais != null && !pais.getCircuitos().contains(this)) {
            pais.agregarCircuito(this);
        }
    }

    /** @return Nombre del circuito */
    public String getNombre() {
        return nombre;
    }

    /** @return Longitud en metros */
    public int getLongitud() {
        return longitud;
    }

    /** @return País del circuito */
    public Pais getPais() {
        return pais;
    }

    /** @param nombre Nuevo nombre */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @param longitud Nueva longitud en metros */
    public void setLongitud(int longitud) {
        this.longitud = longitud;
    }

    /** @param pais Nuevo país */
    public void setPais(Pais pais) {
        this.pais = pais;
        if (pais != null && !pais.getCircuitos().contains(this)) {
            pais.agregarCircuito(this);
        }
    }

    /** @return Lista de carreras realizadas */
    public List<Carrera> getCarreras() {
        return carreras;
    }

    /** @param carreras Nueva lista de carreras */
    public void setCarreras(List<Carrera> carreras) {
        this.carreras = carreras;
    }

    /**
     * Agrega una carrera al circuito.
     * 
     * @param carrera Carrera a agregar
     */
    public void agregarCarrera(Carrera carrera) {
        if (!this.carreras.contains(carrera)) {
            this.carreras.add(carrera);
        }
    }

    /**
     * Obtiene la cantidad de carreras realizadas en el circuito.
     * 
     * @return Número de carreras
     */
    public int getCantidadCarreras() {
        return carreras.size();
    }

    @Override
    public String toString() {
        return nombre + " - " + (longitud / 1000) + " km" +
                (pais != null ? " (" + pais.getDescripcion() + ")" : "");
    }
}