package models;

public class Producto {
    private String nombre;
    private String categoria;
    private String talla;
    private int cantidad;
    private double precio;

    public Producto(String nombre, String categoria, String talla, int cantidad, double precio) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.talla = talla;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getTalla() { return talla; }
    public void setTalla(String talla) { this.talla = talla; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    // Métodos de Stock
    public boolean registrarSalida(int unidades) {
        if (unidades > 0 && this.cantidad >= unidades) {
            this.cantidad -= unidades;
            return true;
        }
        return false;
    }

    public void registrarEntrada(int unidades) {
        if (unidades > 0) this.cantidad += unidades;
    }
}