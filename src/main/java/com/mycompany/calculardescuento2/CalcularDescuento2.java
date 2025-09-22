/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculardescuento2;

import java.util. Scanner;
public class CalcularDescuento2 {

    public static void main(String[] args) {
        System.out.println("LUCIA QUIMBIAMBA");
        Scanner entrada = new Scanner(System.in);
        double valorCompra;
        double descuento;
        for (int i= 0; i<3; i++){
            System.out.println("Ingresar valor compra:");
            valorCompra= entrada.nextDouble();
        System.out.println("Ingrese el porcentaje de descuento:");
            descuento = entrada.nextDouble();
        System.out.println("El descuento de la compra es:" +calcular_descuento(valorCompra, descuento));
    }
    }
    public static double calcular_descuento(double valorCompra, double porcentajeDescuento) {
        double valorDescuento;
        valorDescuento= (valorCompra* porcentajeDescuento /100);
        return valorDescuento;
    }
}
   