package models;

import java.util.ArrayList;
import java.util.List;

public class InventarioModelo {
    private List<Producto> listaDeProductos;

    public InventarioModelo() {
        this.listaDeProductos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        listaDeProductos.add(p);
    }

    public void eliminarProducto(int indice) {
        if(indice >= 0 && indice < listaDeProductos.size()) listaDeProductos.remove(indice);
    }

    public boolean procesarSalida(int indice, int cantidad) {
        if(indice >= 0 && indice < listaDeProductos.size()) {
            return listaDeProductos.get(indice).registrarSalida(cantidad);
        }
        return false;
    }

    public void procesarEntrada(int indice, int cantidad) {
        if(indice >= 0 && indice < listaDeProductos.size()) {
            listaDeProductos.get(indice).registrarEntrada(cantidad);
        }
    }

    public List<Producto> getListaDeProductos() {
        return listaDeProductos;
    }
}