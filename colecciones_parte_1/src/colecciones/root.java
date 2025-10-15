package colecciones;

/**
 *
 * @author andres.piuzzi
 */
public class root {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Inventario inv = new Inventario();

        // 1) Crear 5 productos (distintas categorias) y agregarlos
        inv.agregarProducto(new Producto("P001", "Leche", 1200.0, 30, CategoriaProducto.ALIMENTOS));
        inv.agregarProducto(new Producto("P002", "TV 43\"", 250000.0, 8, CategoriaProducto.ELECTRONICA));
        inv.agregarProducto(new Producto("P003", "Remera", 6500.0, 50, CategoriaProducto.ROPA));
        inv.agregarProducto(new Producto("P004", "Sabana 2 plazas", 11000.0, 18, CategoriaProducto.HOGAR));
        inv.agregarProducto(new Producto("P005", "Arroz 1kg", 950.0, 70, CategoriaProducto.ALIMENTOS));

//        // 2) Listar todos los productos
//        System.out.println("== Listado de productos ==");
//        inv.listarProductos();
//
//        // 3) Buscar un producto por ID y mostrar su info
//        System.out.println("\n== Buscar ID P003 ==");
//        Producto buscado = inv.buscarProductoPorId("P003");
//        if (buscado != null) buscado.mostrarInfo();

//        // 4) Filtrar por categoria
//        System.out.println("\n== Productos ALIMENTOS ==");
//        for (Producto p : inv.filtrarPorCategoria(CategoriaProducto.ALIMENTOS)) p.mostrarInfo();

//        // 5) Eliminar un producto por ID y listar restantes
//        System.out.println("\n== Eliminar P002 y listar restantes ==");
//        inv.eliminarProducto("P002");
//        inv.listarProductos();

//        // 6) Actualizar el stock de un producto existente
//        System.out.println("\n== Actualizar stock P003 a 80 ==");
//        inv.actualizarStock("P003", 80);
//        inv.buscarProductoPorId("P003").mostrarInfo();

//        // 7) Mostrar total de stock
//        System.out.println("\nTotal de stock: " + inv.obtenerTotalStock());
//
//        // 8) Producto con mayor stock
//        System.out.println("\nProducto con mayor stock:");
//        System.out.println(inv.obtenerProductoConMayorStock());
//
//        // 9) Filtrar por precio entre $1000 y $3000
//        System.out.println("\n== Productos entre $1000 y $3000 ==");
//        List<Producto> rango = inv.filtrarProductosPorPrecio(1000, 3000);
//        for (Producto p : rango) p.mostrarInfo();
//
//        // 10) Mostrar categorias disponibles con descripciones
//        System.out.println("\n== Categorias disponibles ==");
//        inv.mostrarCategoriasDisponibles();
    }
}
