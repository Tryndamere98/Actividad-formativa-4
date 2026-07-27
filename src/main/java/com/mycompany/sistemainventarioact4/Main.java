package com.mycompany.sistemainventarioact4;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Producto> inventario = new ArrayList<>();

        // Polimorfismo: Guardamos diferentes objetos en una lista del tipo Producto
        inventario.add(new Electronico("E01", "Laptop Gaming", 15000.00, 5, 24));
        inventario.add(new Alimento("A01", "Leche Entera 1L", 28.50, 50, "2026-08-15"));
        inventario.add(new Ropa("R01", "Playera Algodon", 350.00, 20, "M"));

        System.out.println("=== DEMOSTRACION DE POLIMORFISMO EN INVENTARIO ===\n");

        for (Producto p : inventario) {
            p.mostrarDetalles();
            System.out.println("--------------------------------------------------");
        }

        System.out.println("\n=== APLICANDO DESCUENTO DEL 10% A PRODUCTOS ELEGIBLES ===");
        for (Producto p : inventario) {
            if (p instanceof Descontable) {
                ((Descontable) p).aplicarDescuento(10);
                System.out.println("Descuento aplicado a: " + p.getNombre());
                p.mostrarDetalles();
                System.out.println("--------------------------------------------------");
            }
        }
    }
}