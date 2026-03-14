/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadoradecompra;

/**
 *
 * Autor Edison Humberto Moyano Teca
 */
public class CalculadoraDeCompra {

    public static void main(String[] args) {
        double precioDeProducto = 5.20;
        int cantidadComprada = 6;
        double resultado = calcularTotal(precioDeProducto, cantidadComprada);
        System.out.println("--- Almacen Moyano importadores--- Compra total ---");
        System.out.println("Precio unitario: $" + precioDeProducto);
        System.out.println("Cantidad: " + cantidadComprada);
        System.out.println("Total a pagar: $" + resultado);
    }
       public static double calcularTotal(double precioDeProducto, int cantidadComprada) {
           double total = precioDeProducto * cantidadComprada;
           return total;
    }
}
