package clases;

import java.util.ArrayList;

public class TiendaElectronica {
    private ArrayList<ProductoElectrodomestico> listaDeProductos;

    public TiendaElectronica() {
        this.listaDeProductos = new ArrayList<>();
    }

    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
    }

    public void mostrarInventario() {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            producto.mostrarInformacion();
        }
    }

    public ProductoElectrodomestico buscarProductoPorNombre(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null; // Si no se encuentra el producto
    }

    public void realizarVenta(String nombre){
        ProductoElectrodomestico producto = buscarProductoPorNombre(nombre);
    
        if (producto == null){
            System.out.println("El producto no existe.");
            return;
        }
        if (producto.getCantidadDisponible() > 0){
            producto.setCantidadDisponible(producto.getCantidadDisponible() - 1);
            System.out.println("Venta realizada. Nuevo stock de " + producto.getNombre() + ": " + producto.getCantidadDisponible());
        } else {
            System.out.println("Producto agotado.");
        }
    }
    
}
