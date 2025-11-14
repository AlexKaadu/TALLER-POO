package Base;

import java.util.*;

/**
 * Representa una escudería (equipo) de Fórmula 1.
 * Gestiona pilotos, autos y mecánicos del equipo.
 * 
 * @author Alex
 * @version 1.0
 */
public class Escuderia {

    /** Nombre de la escudería (ej: "Ferrari", "Red Bull Racing") */
    private String nombre;

    /** País de la escudería */
    private Pais pais;

    /** Contratos históricos con pilotos */
    private List<PilotoEscuderia> pilotoEscuderias;

    /** Autos de la escudería */
    private List<Auto> autos;

    /** Mecánicos del equipo (relación muchos a muchos) */
    private List<Mecanico> mecanicos;

    /**
     * Constructor por defecto.
     */
    public Escuderia() {
        this.pilotoEscuderias = new ArrayList<>();
        this.autos = new ArrayList<>();
        this.mecanicos = new ArrayList<>();
    }

    /**
     * Crea una escudería en un país específico.
     * 
     * @param nombre Nombre de la escudería
     * @param pais   País de la escudería
     */
    public Escuderia(String nombre, Pais pais) {
        this();
        this.nombre = nombre;
        this.pais = pais;

        if (pais != null && !pais.getEscuderias().contains(this)) {
            pais.agregarEscuderia(this);
        }
    }

    /** @return Nombre de la escudería */
    public String getNombre() {
        return nombre;
    }

    /** @return País de la escudería */
    public Pais getPais() {
        return pais;
    }

    /** @param nombre Nuevo nombre */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @param pais Nuevo país */
    public void setPais(Pais pais) {
        this.pais = pais;
        if (pais != null && !pais.getEscuderias().contains(this)) {
            pais.agregarEscuderia(this);
        }
    }

    /** @return Lista de contratos con pilotos */
    public List<PilotoEscuderia> getPilotoEscuderias() {
        return pilotoEscuderias;
    }

    /** @return Lista de autos */
    public List<Auto> getAutos() {
        return autos;
    }

    /** @return Lista de mecánicos */
    public List<Mecanico> getMecanicos() {
        return mecanicos;
    }

    /** @param pilotoEscuderias Nueva lista de contratos */
    public void setPilotoEscuderias(List<PilotoEscuderia> pilotoEscuderias) {
        this.pilotoEscuderias = pilotoEscuderias;
    }

    /** @param autos Nueva lista de autos */
    public void setAutos(List<Auto> autos) {
        this.autos = autos;
    }

    /** @param mecanicos Nueva lista de mecánicos */
    public void setMecanicos(List<Mecanico> mecanicos) {
        this.mecanicos = mecanicos;
    }

    /**
     * Agrega un contrato de piloto.
     * 
     * @param pilotoEscuderia Contrato a agregar
     */
    public void agregarPilotoEscuderia(PilotoEscuderia pilotoEscuderia) {
        if (!this.pilotoEscuderias.contains(pilotoEscuderia)) {
            this.pilotoEscuderias.add(pilotoEscuderia);
        }
    }

    /**
     * Agrega un auto a la escudería.
     * 
     * @param auto Auto a agregar
     */
    public void agregarAuto(Auto auto) {
        if (!this.autos.contains(auto)) {
            this.autos.add(auto);
            auto.setEscuderia(this);
        }
    }

    /**
     * Agrega un mecánico al equipo.
     * 
     * @param mecanico Mecánico a agregar
     */
    public void agregarMecanico(Mecanico mecanico) {
        if (!this.mecanicos.contains(mecanico)) {
            this.mecanicos.add(mecanico);
            mecanico.agregarEscuderia(this);
        }
    }

    /**
     * Remueve un mecánico del equipo.
     * 
     * @param mecanico Mecánico a remover
     */
    public void removerMecanico(Mecanico mecanico) {
        if (this.mecanicos.contains(mecanico)) {
            this.mecanicos.remove(mecanico);
            mecanico.removerEscuderia(this);
        }
    }

    /**
     * Obtiene la lista de pilotos actuales de la escudería.
     * 
     * @return Lista de pilotos sin duplicados
     */
    public List<Piloto> getPilotosActuales() {
        List<Piloto> pilotos = new ArrayList<>();
        for (PilotoEscuderia pe : pilotoEscuderias) {
            Piloto p = pe.getPiloto();
            if (p != null && !pilotos.contains(p)) {
                pilotos.add(p);
            }
        }
        return pilotos;
    }

    /**
     * Filtra mecánicos por especialidad.
     * 
     * @param especialidad Especialidad a filtrar
     * @return Lista de mecánicos con esa especialidad
     */
    public List<Mecanico> getMecanicosPorEspecialidad(Especialidad especialidad) {
        List<Mecanico> resultado = new ArrayList<>();
        for (Mecanico m : mecanicos) {
            if (m.getEspecialidad() == especialidad) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    @Override
    public String toString() {
        return nombre + (pais != null ? " (" + pais.getDescripcion() + ")" : "");
    }
}