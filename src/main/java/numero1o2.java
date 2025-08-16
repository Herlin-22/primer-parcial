
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Herlin
 */
public class numero1o2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese numero ");
        int opcion = sc.nextInt();

        if (opcion == 1) {
            sc.nextLine(); 
            System.out.print("Ingrese nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Ingrese edad: ");
            int edad = sc.nextInt();
            System.out.println("Nombre: " + nombre + " - Edad: " + edad);
        } else if (opcion == 2) {
            System.out.print("Ingrese valor  producto: ");
            double valor = sc.nextDouble();
            double descuento = valor * 0.30;
            double valorFinal = valor - descuento;
            System.out.println("Valor final : " + valorFinal);
        } else {
            System.out.println("Número inválido.");
        }

        sc.close();
    }
}
    