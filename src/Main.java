public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("       NOVATECH - SISTEMA DE POO");
        System.out.println("========================================");
        System.out.println();

        // Crear un objeto de la clase Producto
        Producto laptop = new Producto(
            "Laptop Lenovo",
            2500000,
            "Computadores",
            10
        );

        // Mostrar informacion inicial
        laptop.mostrarInformacion();

        // Simular una venta
        System.out.println("\n--- REALIZANDO VENTA ---");
        laptop.disminuirStock(2);

        // Simular llegada de nuevo inventario
        System.out.println("\n--- LLEGO NUEVO INVENTARIO ---");
        laptop.aumentarStock(5);

        // Mostrar informacion final
        System.out.println("\n--- INFORMACION ACTUALIZADA ---");
        laptop.mostrarInformacion();

        System.out.println("\nPrograma ejecutado correctamente.");
    }
}
