// 1. CREACIÓN DE CLASES
// Esta es nuestra clase principal, funciona como el "molde" para nuestros productos.
class Producto {

    // 2. DEFINICIÓN DE ATRIBUTOS
    // Son las características que tendrá cada producto de aluminio o vidrio.
    String nombre;
    String tipo; // Puede ser "Aluminio" o "Vidrio"
    double precio;
    int cantidadEnStock;

    // 3. CONSTRUCTOR
    // Es el método especial que "construye" el objeto cuando lo creamos.
    // Nos pide los datos iniciales para guardarlos en los atributos.
    public Producto(String nombre, String tipo, double precio, int cantidadEnStock) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.cantidadEnStock = cantidadEnStock;
    }

    // 4. IMPLEMENTACIÓN DE MÉTODOS
    // Las acciones que puede hacer nuestro producto.

    // Método para mostrar la información del producto en la pantalla
    public void mostrarDetalles() {
        System.out.println("--- Detalles del Producto ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock disponible: " + cantidadEnStock + " unidades");
        System.out.println("-----------------------------");
    }

    // Método para simular que vendemos material y restar del inventario
    public void venderMaterial(int cantidadVendida) {
        if (cantidadVendida <= cantidadEnStock) {
            cantidadEnStock = cantidadEnStock - cantidadVendida;
            System.out.println("¡Venta exitosa! Se vendieron " + cantidadVendida + " unidades de " + nombre + ".");
        } else {
            System.out.println("Error: No hay suficiente stock de " + nombre + " para vender " + cantidadVendida + " unidades.");
        }
    }
}

// ESTE ES EL PROGRAMA PRINCIPAL (Donde arranca la aplicación)
public class Main {
    public static void main(String[] args) {

        System.out.println("¡Bienvenido al Sistema de Gestión de Aluminio y Vidrio!\n");

        // 5. INSTANCIACIÓN DE OBJETOS
        // Aquí "fabricamos" productos reales usando el molde (la clase Producto).
        Producto ventana = new Producto("Ventana Corrediza 1.20x1.20", "Aluminio", 1850.50, 15);
        Producto puerta = new Producto("Puerta Baño Templada", "Vidrio", 3200.00, 5);

        // 6. PRUEBA DE LOS MÉTODOS
        // Mostramos los detalles de lo que acabamos de crear
        ventana.mostrarDetalles();
        puerta.mostrarDetalles();

        // Simulamos unas ventas
        System.out.println("\n--- Registrando Ventas ---");
        ventana.venderMaterial(3); // Vendemos 3 ventanas
        puerta.venderMaterial(10); // Intentamos vender 10 puertas (debería dar error porque solo hay 5)

        // Mostramos cómo quedó el inventario de las ventanas después de la venta
        System.out.println("\n--- Inventario Actualizado ---");
        ventana.mostrarDetalles();
    }
}