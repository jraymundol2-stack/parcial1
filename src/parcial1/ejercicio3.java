/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parcial1;

import java.util.Scanner;

/**
 *
 * @author Eliezer
 */
public class ejercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner lector= new Scanner(System.in);
        System.out.print("Ingrese el número de empleados: ");
        int n = lector.nextInt();
        
        int entre100y300 = 0;
        int masDe300 = 0;
        int totalSueldos = 0;
        
        
        for (int i = 1; i <= n; i++) {
            System.out.print("Ingrese el sueldo del empleado " + i + " (entre q100 y Q500): ");
            int sueldo = lector.nextInt();
            
            if (sueldo < 100 || sueldo > 500) {
                System.out.println(" Sueldo fuera de rango, intente de nuevo.");
                i--; 
                continue;
            }
            if (sueldo <= 300) {
                entre100y300++;
            } else {
                masDe300++;
            }
            totalSueldos += sueldo;
        }
        System.out.println("Resultados ");
        System.out.println("Empleados que cobran entre Q100 y q300: " + entre100y300);
        System.out.println("Empleados que cobran más de Q300: " + masDe300);
        System.out.println("Total que gasta la empresa en sueldos: Q" + totalSueldos);
    }
}
    

