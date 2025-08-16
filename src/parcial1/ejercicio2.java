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
public class ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner lector = new Scanner(System.in);

        System.out.print("Ingrese un número (1 o 2): ");
        int opcion; 
        opcion=lector.nextInt();
        lector.nextLine(); 

        if (opcion == 1) {
          
            System.out.print("Ingrese su nombre: ");
            String nombre = lector.nextLine();
            System.out.print("Ingrese su edad: ");
            int edad = lector.nextInt();

            System.out.println("RESULTADO ");
            System.out.println("Nombre: " + nombre);
            System.out.println("Edad: " + edad);

        } else if (opcion == 2) {
            
            System.out.print("Ingrese el valor del producto: ");
            double valor =lector.nextDouble();

            double descuento = valor * 0.30;
            double valorFinal = valor - descuento;

            System.out.println("\n--- RESULTADO ---");
            System.out.println("Valor original: $" + valor);
            System.out.println("Descuento (30%): $" + descuento);
            System.out.println("Valor final: $" + valorFinal);

        } else {
            
            System.out.println("Número incorrecto ");
        }

        
    }
}
   
    

