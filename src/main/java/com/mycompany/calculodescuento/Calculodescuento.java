/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculodescuento;

/**
 *
 * @author macbookair13
 */
public class Calculodescuento {

    // Método que recibe montoTotal y porcentaje, calcula y devuelve solo el valor del descuento
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        double descuento = montoTotal * porcentajeDescuento / 100.0;
        return descuento;
    }

    // Método sobrecargado: usa por defecto 10% si no se indica el porcentaje
    public static double calcularDescuento(double montoTotal) {
        return calcularDescuento(montoTotal, 10.0);
    }

    public static void main(String[] args) {
        // Primer ejemplo directamente primeramente
        double monto1 = 350.0;  // nuevo monto
        double descuento1 = calcularDescuento(monto1); // aplica 10%
        double total1 = monto1 - descuento1;

        System.out.printf("Ejemplo 1 - Monto: %.2f\n", monto1);
        System.out.printf("Descuento aplicado (10%%): %.2f\n", descuento1);
        System.out.printf("Monto final a pagar: %.2f\n\n", total1);

        // Segundo ejemplo
        double monto2 = 500.0;   // nuevo monto
        double porcentaje = 20.0;
        double descuento2 = calcularDescuento(monto2, porcentaje);
        double total2 = monto2 - descuento2;

        System.out.printf("Ejemplo 2 - Monto: %.2f\n", monto2);
        System.out.printf("Descuento aplicado (%.0f%%): %.2f\n", porcentaje, descuento2);
        System.out.printf("Monto final a pagar: %.2f\n", total2);
    }
}
