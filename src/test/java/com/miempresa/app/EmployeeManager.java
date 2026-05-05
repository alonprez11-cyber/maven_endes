import java.util.ArrayList;
import java.util.List;

/**
 * Clase para gestionar una lista dinámica de empleados.
 * 
 * @version 1.0
 * @author Tu Nombre
 */
public class EmployeeManager {
    
    // Uso de lista dinámica en lugar de arrays estáticos
    private List<Employee> employees = new ArrayList<>();

    /**
     * Añade un nuevo empleado al sistema sin límite de capacidad.
     * 
     * @param name  Nombre del empleado a añadir.
     * @param years Años en la empresa del empleado.
     */
    public void addEmployee(String name, int years) {
        Employee newEmployee = new Employee(name, years);
        employees.add(newEmployee);
        System.out.println(name + " added to the system.");
    }

    /**
     * Imprime por consola la lista de todos los empleados utilizando un bucle for-each.
     */
    public void printEmployees() {
        System.out.println("List of employees:");
        for (Employee emp : employees) {
            System.out.println(emp.getName() + ", Years in company: " + emp.getYears());
        }
    }

    public static void main(String[] args) {
        EmployeeManager manager = new EmployeeManager();
        manager.addEmployee("John Doe", 5);
        manager.addEmployee("Jane Smith", 2);
        
        // Se puede añadir un tercero para comprobar que no hay límite
        manager.addEmployee("Carlos Ruiz", 1); 
        
        manager.printEmployees();
    }
}