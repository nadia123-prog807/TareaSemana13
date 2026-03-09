/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author UserPC
 */
import java.util.Scanner;

public class TareaSemana13 {

    public static double calcularTotal(double precio, int cantidad) {
        double total = precio * cantidad;
        return total;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double precioProducto;
        int cantidadProducto;
        double resultado;

        System.out.println("==== CALCULADORA DE TOTAL DE COMPRA ====");
        System.out.print("Ingrese el precio del producto: $");
        precioProducto = scanner.nextDouble();

        System.out.print("Ingrese la cantidad de productos: ");
        cantidadProducto = scanner.nextInt();

        resultado = calcularTotal(precioProducto, cantidadProducto);

        System.out.println("\n--- RESULTADO DE LA COMPRA ---");
        System.out.println("Precio unitario: $" + precioProducto);
        System.out.println("Cantidad: " + cantidadProducto);
        System.out.println("Total a pagar: $" + resultado);

        scanner.close();
    }
}
