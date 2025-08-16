/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



import java.util.Scanner;

/**
 *
 * @author Herlin
 */
public class PrimerParcial {

    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
        double suma = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese la calificacion " + i + ": ");
            double nota = sc.nextDouble();
            suma += nota;
        }

        double promedio = suma / 10;
        System.out.println("Promedio: " + promedio);

        // Clasificación según promedio
        if (promedio > 7) {
            System.out.println("PROMOCIONADO");
        } else if (promedio >= 4) {
            System.out.println("REGULAR");
        } else {
            System.out.println("REPROBADO");
        }

        sc.close();
    }
}


