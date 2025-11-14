package Base;

import java.util.*;

/**
 * Representa una carrera de Fórmula 1 realizada en un circuito específico.
 * Gestiona las participaciones de pilotos y autos, validando que cada piloto
 * y auto participen una sola vez por carrera.
 * 
 * @author Alex
 * @version 1.0
 */
public class Carrera {

    /** Fecha de la carrera (formato: yyyy/MM/dd) */
    private String fechaRealizacion;

    /** Cantidad de vueltas de la carrera */
    private int numeroVueltas;

    /** Hora de inicio (formato: HH:mm) */
    private String horaRealizacion;

    /** País donde se realiza (heredado del circuito) */
    private Pais pais;

    /** Circuito donde se realiza */
    private Circuito circuito;

    /** Participaciones en la carrera */
    List<AutoPiloto> autoPilotos;

    /**
     * Constructor por defecto.
     */
    public Carrera() {
        this.autoPilotos = new ArrayList<>();
    }

    /**
     * Crea una carrera en un circuito específico.
     * El país se asigna automáticamente desde el circuito.
     * 
     * @param fechaRealizacion Fecha (yyyy/MM/dd)
     * @param numeroVueltas    Cantidad de vueltas
     * @param horaRealizacion  Hora (HH:mm)
     * @param circuito         Circuito de la carrera
     */
    public Carrera(String fechaRealizacion, int numeroVueltas, String horaRealizacion, Circuito circuito) {
        this.fechaRealizacion = fechaRealizacion;
        this.numeroVueltas = numeroVueltas;
        this.horaRealizacion = horaRealizacion;
        this.circuito = circuito;
        this.autoPilotos = new ArrayList<>();

        if (circuito != null && !circuito.getCarreras().contains(this)) {
            circuito.agregarCarrera(this);
        }

        if (circuito != null && circuito.getPais() != null) {
            this.pais = circuito.getPais();
            if (!pais.getCarreras().contains(this)) {
                pais.agregarCarrera(this);
            }
        }
    }

    /** @return Fecha de realización */
    public String getFechaRealizacion() {
        return fechaRealizacion;
    }

    /** @return Número de vueltas */
    public int getNumeroVueltas() {
        return numeroVueltas;
    }

    /** @return Hora de inicio */
    public String getHoraRealizacion() {
        return horaRealizacion;
    }

    /** @return País de la carrera */
    public Pais getPais() {
        return pais;
    }

    /** @return Circuito de la carrera */
    public Circuito getCircuito() {
        return circuito;
    }

    /** @return Lista de participaciones */
    public List<AutoPiloto> getAutoPilotos() {
        return autoPilotos;
    }

    /** @param fechaRealizacion Nueva fecha */
    public void setFechaRealizacion(String fechaRealizacion) {
        this.fechaRealizacion = fechaRealizacion;
    }

    /** @param numeroVueltas Nuevo número de vueltas */
    public void setNumeroVueltas(int numeroVueltas) {
        this.numeroVueltas = numeroVueltas;
    }

    /** @param horaRealizacion Nueva hora */
    public void setHoraRealizacion(String horaRealizacion) {
        this.horaRealizacion = horaRealizacion;
    }

    /** @param pais Nuevo país */
    public void setPais(Pais pais) {
        this.pais = pais;
        if (pais != null && !pais.getCarreras().contains(this)) {
            pais.agregarCarrera(this);
        }
    }

    /** @param circuito Nuevo circuito */
    public void setCircuito(Circuito circuito) {
        this.circuito = circuito;
        if (circuito != null && !circuito.getCarreras().contains(this)) {
            circuito.agregarCarrera(this);
        }
        if (circuito != null && circuito.getPais() != null) {
            setPais(circuito.getPais());
        }
    }

    /**
     * Agrega una participación a la carrera.
     * 
     * @param autopiloto Participación a agregar
     */
    public void agregarAutoPiloto(AutoPiloto autopiloto) {
        if (!this.autoPilotos.contains(autopiloto)) {
            this.autoPilotos.add(autopiloto);
        }
    }

    /**
     * Verifica si un piloto ya participa en la carrera.
     * 
     * @param piloto Piloto a verificar
     * @return true si ya participa
     */
    public boolean pilotoYaParticipa(Piloto piloto) {
        for (AutoPiloto p : autoPilotos) {
            if (p.getPiloto().equals(piloto)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Verifica si un auto ya está asignado en la carrera.
     * 
     * @param auto Auto a verificar
     * @return true si ya está asignado
     */
    public boolean autoYaAsignado(Auto auto) {
        for (AutoPiloto a : autoPilotos) {
            if (a.getAuto().equals(auto)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Genera el nombre oficial de la carrera.
     * 
     * @return "Gran Premio de [País]"
     */
    public String getNombreCarrera() {
        if (pais != null) {
            return "Gran Premio de " + pais.getDescripcion();
        } else if (circuito != null && circuito.getPais() != null) {
            return "Gran Premio de " + circuito.getPais().getDescripcion();
        }
        return "Carrera sin circuito asignado";
    }

    @Override
    public String toString() {
        return getNombreCarrera() + " - " + fechaRealizacion + " - " + horaRealizacion;
    }
}