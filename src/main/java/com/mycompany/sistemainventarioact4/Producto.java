package com.mycompany.sistemainventarioact4;

// Clase abstracta base
public abstract class Producto {
    protected String id;
    protected String nombre;
    protected double precioBase;
    protected int stock;

    public Producto(String id, String nombre, double precioBase, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    // Método abstracto que cada tipo de producto debe implementar
    public abstract double calcularPrecioFinal();

    // Método concreto común
    public void mostrarDetalles() {
        System.out.println("ID: " + id + " | Nombre: " + nombre + 
                           " | Stock: " + stock + " unidades" +
                           " | Precio Base: $" + precioBase +
                           " | Precio Final: $" + String.format("%.2f", calcularPrecioFinal()));
    }

    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }
}
