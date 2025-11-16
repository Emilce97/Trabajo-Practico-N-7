/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Empleados;

/**
 *
 * @author Emilce
 */
import java.util.ArrayList;
import java.util.List;

public class MainEmpleados {
    public static void main(String[] args) {

        List<Empleado> empleados = new ArrayList<>();

        // Agregar empleados
        empleados.add(new EmpleadoPlanta("Ana Gómez", 250000));
        empleados.add(new EmpleadoTemporal("Luis Pérez", 80, 1800));
        empleados.add(new EmpleadoPlanta("Carlos López", 300000));
        empleados.add(new EmpleadoTemporal("María Ruiz", 60, 2000));

        // Mostrar sueldos usando polimorfismo
        for (Empleado emp : empleados) {
            System.out.println(emp.getNombre() + 
                " - Sueldo: $" + emp.calcularSueldo());
        }

        // Clasificación con instanceof
        System.out.println("\n--- Clasificación ---");

        for (Empleado emp : empleados) {
            if (emp instanceof EmpleadoPlanta) {
                System.out.println(emp.getNombre() + " es Empleado de Planta");
            } else if (emp instanceof EmpleadoTemporal) {
                System.out.println(emp.getNombre() + " es Empleado Temporal");
            }
        }
    }
}
