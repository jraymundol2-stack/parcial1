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
public class ejercicio4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner lector = new Scanner(System.in);
        
        System.out.print("Ingrese el costo del medicamento: ");
        double costo = lector.nextDouble();
        double descuento = costo * 0.10;
        
        double precioFinal = costo - descuento;
        
        System.out.println(" Factura ");
        System.out.println("Costo original: Q" + costo);
        System.out.println("Descuento (10%): Q" + descuento);
        System.out.println("Precio final: Q" + precioFinal);
    }
}
    

