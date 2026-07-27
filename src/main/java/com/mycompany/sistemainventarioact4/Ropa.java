package com.mycompany.sistemainventarioact4;

public class Ropa extends Producto implements Descontable {
    private String talla;

    public Ropa(String id, String nombre, double precioBase, int stock, String talla) {
        super(id, nombre, precioBase, stock);
        this.talla = talla;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase * 1.08; // 8% impuesto textil
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        this.precioBase -= this.precioBase * (porcentaje / 100);
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println("   -> [Ropa] Talla: " + talla);
    }
}