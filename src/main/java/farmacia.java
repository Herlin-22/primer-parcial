
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Herlin
 */
public class farmacia {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner sc = new Scanner(System.in);
        
        double precio, descuento, precioFinal;
        
        System.out.print("Ingrese el precio del medicamento: Q");
        precio = sc.nextDouble();
        
        descuento = precio * 0.10;
        precioFinal = precio - descuento;
        
        System.out.println("\nRESULTADOS:");
        System.out.println("Descuento aplicado: Q" + descuento);
        System.out.println("Precio final: Q" + precioFinal);
        
        sc.close();
    }
}

