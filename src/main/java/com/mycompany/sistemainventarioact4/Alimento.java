package com.mycompany.sistemainventarioact4;

public class Alimento extends Producto {
    private String fechaVencimiento;

    public Alimento(String id, String nombre, double precioBase, int stock, String fechaVencimiento) {
        super(id, nombre, precioBase, stock);
        this.fechaVencimiento = fechaVencimiento;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase; // Exento de IVA
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println("   -> [Alimento] Caduca: " + fechaVencimiento);
    }
}