package com.mycompany.calculadoradescuento;
import java.util.Scanner;

public class CalculadoraDescuento {

    // 1. DEFINICIÓN DE LA FUNCIÓN (MÉTODO)
    // Recibe dos parámetros: el precio original y el porcentaje de descuento
    // Retorna el precio final después de aplicar el descuento
    public static double calcularPrecioFinal(double precio, double porcentaje) {
        double descuento = precio * (porcentaje / 100);
        double precioFinal = precio - descuento;
        
        // Uso de RETURN para devolver el resultado al programa principal
        return precioFinal;
    }

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.println("--- SISTEMA DE CAJA REGISTRADORA ---");

        // Entrada de datos
        System.out.print("Ingrese el precio del producto: ");
        double precioBase = leer.nextDouble();

        System.out.print("Ingrese el porcentaje de descuento (ej. 15): ");
        double tasaDescuento = leer.nextDouble();

        // 2. LLAMADA A LA FUNCIÓN
        // Guardamos el valor que retorna la función en una variable
        double totalAPagar = calcularPrecioFinal(precioBase, tasaDescuento);

        // 3. MOSTRAR EL RESULTADO
        System.out.println("\n--- TICKET DE VENTA ---");
        System.out.println("Precio original: $" + precioBase);
        System.out.println("Descuento aplicado: " + tasaDescuento + "%");
        System.out.println("TOTAL A PAGAR: $" + totalAPagar);
        
        leer.close();
    }
}