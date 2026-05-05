/**
 * Clase que encapsula la información de un empleado.
 * 
 * @version 1.0
 * @author Tu Nombre
 */
public class Employee {
    private String name;
    private int years;

    /**
     * Constructor para crear un nuevo empleado.
     * 
     * @param name  El nombre del empleado.
     * @param years Los años que lleva en la empresa.
     */
    public Employee(String name, int years) {
        this.name = name;
        this.years = years;
    }

    // Getters y Setters para mantener la encapsulación
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYears() {
        return years;
    }

    public void setYears(int years) {
        this.years = years;
    }
}