package colecciones;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private final ArrayList<Producto> productos = new ArrayList<>();

    // ------------- Metodos requeridos ----------------
    public void agregarProducto(Producto p) {
        if (p != null) productos.add(p);
    }

    public void listarProductos() {
        for (Producto p : productos) p.mostrarInfo(); // usa for-each
    }

    public Producto buscarProductoPorId(String id) {
        for (Producto p : productos) {
            if (p.getId().equals(id)) return p;
        }
        return null;
    }

    public boolean eliminarProducto(String id) {
        return productos.removeIf(p -> p.getId().equals(id));
    }

    public boolean actualizarStock(String id, int nuevaCantidad) {
        Producto p = buscarProductoPorId(id);
        if (p == null) return false;
        p.setCantidad(nuevaCantidad);
        return true;
    }

    public List<Producto> filtrarPorCategoria(CategoriaProducto categoria) {
        ArrayList<Producto> out = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getCategoria() == categoria) out.add(p);
        }
        return out;
    }

    public int obtenerTotalStock() {
        int total = 0;
        for (Producto p : productos) total += p.getCantidad();
        return total;
    }

    public Producto obtenerProductoConMayorStock() {
        if (productos.isEmpty()) return null;
        Producto max = productos.get(0);
        for (Producto p : productos) {
            if (p.getCantidad() > max.getCantidad()) max = p;
        }
        return max;
    }

    public List<Producto> filtrarProductosPorPrecio(double min, double max) {
        ArrayList<Producto> out = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getPrecio() >= min && p.getPrecio() <= max) out.add(p);
        }
        return out;
    }

    public void mostrarCategoriasDisponibles() {
        int i = 1;
        for (CategoriaProducto c : CategoriaProducto.values()) {
            System.out.println(i++ + ") " + c + " - " + c.getDescripcion());
        }
    }
}
