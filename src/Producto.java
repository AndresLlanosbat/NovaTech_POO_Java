public class Producto {

    // Atributos
    private String nombre;
    private double precio;
    private String categoria;
    private int stock;

    // Constructor
    public Producto(String nombre, double precio, String categoria, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.stock = stock;
    }

    // Metodo para mostrar la informacion
    public void mostrarInformacion() {
        System.out.println("========================================");
        System.out.println("          INFORMACION DEL PRODUCTO");
        System.out.println("========================================");
        System.out.println("Nombre:    " + nombre);
        System.out.println("Precio:    $" + precio);
        System.out.println("CategorIa: " + categoria);
        System.out.println("Stock:     " + stock);
        System.out.println("========================================");
    }

    // Metodo  para disminuir el stock
    public void disminuirStock(int cantidad) {
        if (cantidad > 0 && cantidad <= stock) {
            stock -= cantidad;
            System.out.println("Venta realizada correctamente.");
            System.out.println("Unidades vendidas: " + cantidad);
            System.out.println("Stock disponible: " + stock);
        } else {
            System.out.println("No se puede realizar la operacion.");
            System.out.println("Verifique la cantidad y el stock disponible.");
        }
    }

    // Metodo  para aumentar el stock
    public void aumentarStock(int cantidad) {
        if (cantidad > 0) {
            stock += cantidad;
            System.out.println("Nuevo inventario registrado.");
            System.out.println("Unidades ingresadas: " + cantidad);
            System.out.println("Stock actualizado: " + stock);
        } else {
            System.out.println("La cantidad debe ser mayor que cero.");
        }
    }
}
