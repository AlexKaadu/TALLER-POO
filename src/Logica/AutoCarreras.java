package Logica;

import java.util.*;
import Base.Auto;
import Base.Carrera;

/**
 * Agrupa un auto con las carreras en las que ha participado.
 * Clase auxiliar utilizada para generar informes de autos por escudería.
 * 
 * @author Tu Nombre
 * @version 1.0
 */
public class AutoCarreras {
    /** Auto asociado */
    private Auto auto;

    /** Lista de carreras en las que participó el auto */
    private List<Carrera> carreras;

    /**
     * Crea una agrupación de auto con sus carreras.
     * 
     * @param auto Auto a asociar
     */
    public AutoCarreras(Auto auto) {
        this.auto = auto;
        this.carreras = new ArrayList<>();
    }

    /**
     * Obtiene el auto asociado.
     * 
     * @return Auto
     */
    public Auto getAuto() {
        return auto;
    }

    /**
     * Obtiene la lista de carreras del auto.
     * 
     * @return Lista de carreras
     */
    public List<Carrera> getCarreras() {
        return carreras;
    }

    /**
     * Agrega una carrera a la lista si no existe.
     * 
     * @param carrera Carrera a agregar
     */
    public void agregarCarrera(Carrera carrera) {
        if (!carreras.contains(carrera)) {
            carreras.add(carrera);
        }
    }
}