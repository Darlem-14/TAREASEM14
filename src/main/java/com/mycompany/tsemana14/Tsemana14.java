/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tsemana14;
import java.util.Scanner;
/**
 *
 * @author darle
 */
public class Tsemana14 {

    public static void main(String[] args) {
        Scanner cs = new Scanner (System.in);
        System.out.print("Ingrese la primera nota: ");
        double n1 = cs.nextDouble();

        System.out.print("Ingrese la segunda nota: ");
        double n2 = cs.nextDouble();

        System.out.print("Ingrese la tercera nota: ");
        double n3 = cs.nextDouble();
        // Llamada a la función
        double resultado = calcularPromedio(n1, n2, n3);

        // Mostrar resultado
        System.out.println("El promedio es: " + resultado);
    }
private static double calcularPromedio(double n1, double n2, double n3) {
        return (n1+ n2+ n3)/3;
    
}
}
