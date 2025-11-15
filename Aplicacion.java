import clases.*;

public class Aplicacion {
    public static void main(String[] args) {
        TiendaElectronica tienda = new TiendaElectronica();

        // Crear productos
        Televisor tv1 = new Televisor("Samsung Smart TV", 799.99, 10, 55, "4K");
        Televisor tv2 = new Televisor("LG OLED TV", 1299.99, 5, 65, "4K");
        ComputadoraPortatil laptop1 = new ComputadoraPortatil("Dell XPS 13", 999.99, 7, "Intel i7", 16, "De556587");

        // Agregar productos a la tienda
        tienda.agregarProducto(tv1);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(laptop1);

        // Mostrar inventario
        System.out.println("Inventario de la Tienda Electrónica:");
        tienda.mostrarInventario();

        // Realizar ventas
        System.out.println("Realizando ventas:");
        tienda.realizarVenta("Samsung Smart TV");
        tienda.realizarVenta("LG OLED TV");
        tienda.realizarVenta("Sony Bravia"); // Producto no existente

        // Mostrar inventario actualizado
        System.out.println("Inventario actualizado:");
        tienda.mostrarInventario();
    }
    
}
