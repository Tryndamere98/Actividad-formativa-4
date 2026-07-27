package com.mycompany.sistemainventarioact4;

public class Electronico extends Producto implements Descontable {
    private int garantiaMeses;

    public Electronico(String id, String nombre, double precioBase, int stock, int garantiaMeses) {
        super(id, nombre, precioBase, stock);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase * 1.16; // Aplica 16% IVA
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        this.precioBase -= this.precioBase * (porcentaje / 100);
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println("   -> [Electronico] Garantia: " + garantiaMeses + " meses");
    }
}