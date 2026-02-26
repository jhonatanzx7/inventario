package inventarioone;

import controllers.InventarioControlador;
import models.InventarioModelo;
import views.Inventario;

 
public class Inventarioone {

    public static void main(String[] args) {
        Inventario vista = new Inventario();
        InventarioModelo modelo = new InventarioModelo();

        InventarioControlador controlador = new InventarioControlador(vista, modelo);

        controlador.iniciar();
    }
}