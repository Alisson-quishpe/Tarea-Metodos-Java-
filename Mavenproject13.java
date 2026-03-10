package com.mycompany.mavenproject13;

import java.util.Scanner;

/**
 * @Alisson Mayte Quishpe Reinoso
 */
public class Mavenproject13 {

public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    
     System.out.print("Ingrese el precio del producto: ");
     double precio = teclado.nextDouble();
     
     System.out.print("Ingrese la cantidad comprada: ");
     int cantidad = teclado.nextInt();
     
     // Llamada al método
     double total = calcularTotal(precio, cantidad);

     System.out.println("--------------------------------");
      System.out.println("El total a pagar es: $" + total);
      System.out.println("--------------------------------");
      }

    // Este es el método que pidió la tarea
    public static double calcularTotal(double p, int c) {
        return p * c;
    }
     
}