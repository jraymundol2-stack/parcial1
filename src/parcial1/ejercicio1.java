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
public class ejercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner lector = new Scanner(System.in);
        double suma = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese la nota " + i + ": ");
            double nota = lector.nextDouble();
            suma += nota;
        }

        double promedio = suma / 10;

        System.out.println("El promedio del alumno es: " + promedio);

        if (promedio > 7) {
            System.out.println("Resultado: PROMOCIONADO ");
        } else if (promedio >= 4 && promedio <= 7) {
            System.out.println("Resultado: REGULAR ");
        } else {
            System.out.println("Resultado: REPROBADO ");
        }

        
    }
}   
    

