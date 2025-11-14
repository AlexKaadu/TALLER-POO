package Base;

/**
 * Clase base abstracta para personas en el sistema F1.
 * Representa atributos comunes de pilotos y mecánicos.
 * Define la relación de nacionalidad con un país.
 * 
 * @author Alex
 * @version 1.0
 */
public class Persona {

    /** DNI o identificación de la persona */
    private String dni;

    /** Nombre de la persona */
    private String nombre;

    /** Apellido de la persona */
    private String apellido;

    /** País de nacionalidad */
    private Pais pais;

    /**
     * Constructor por defecto.
     */
    public Persona() {
    }

    /**
     * Crea una persona con datos básicos.
     * 
     * @param dni      DNI de la persona
     * @param nombre   Nombre de la persona
     * @param apellido Apellido de la persona
     */
    public Persona(String dni, String nombre, String apellido) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    /**
     * Crea una persona con país de nacionalidad.
     * 
     * @param dni      DNI de la persona
     * @param nombre   Nombre de la persona
     * @param apellido Apellido de la persona
     * @param pais     País de nacionalidad
     */
    public Persona(String dni, String nombre, String apellido, Pais pais) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.pais = pais;

        if (pais != null && !pais.getPersonas().contains(this)) {
            pais.agregarPersona(this);
        }
    }

    /** @return DNI de la persona */
    public String getDni() {
        return dni;
    }

    /** @return Nombre de la persona */
    public String getNombre() {
        return nombre;
    }

    /** @return Apellido de la persona */
    public String getApellido() {
        return apellido;
    }

    /** @return País de nacionalidad */
    public Pais getPais() {
        return pais;
    }

    /** @param dni Nuevo DNI */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /** @param nombre Nuevo nombre */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @param apellido Nuevo apellido */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /** @param pais Nuevo país */
    public void setPais(Pais pais) {
        this.pais = pais;
        if (pais != null && !pais.getPersonas().contains(this)) {
            pais.agregarPersona(this);
        }
    }

    /**
     * Obtiene el nombre completo.
     * 
     * @return Nombre y apellido concatenados
     */
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    @Override
    public String toString() {
        return getNombreCompleto() + (pais != null ? " (" + pais.getDescripcion() + ")" : " ");
    }
}
