// 1. CLASE BASE (Superclase)
// Esta clase define los atributos y métodos comunes que serán heredados.
class Producto {
    String nombre;
    double precio;
    int cantidadEnStock;

    // Constructor de la clase base
    public Producto(String nombre, double precio, int cantidadEnStock) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadEnStock = cantidadEnStock;
    }

    // Método general para mostrar detalles que después será sobrescrito (redefinido)
    public void mostrarDetalles() {
        System.out.println("Producto: " + nombre + " | Precio: $" + precio + " | Stock: " + cantidadEnStock);
    }

    // Método común que será heredado tal cual por todas las subclases
    public void venderMaterial(int cantidadVendida) {
        if (cantidadVendida <= cantidadEnStock) {
            cantidadEnStock -= cantidadVendida;
            System.out.println("¡Venta exitosa! Se vendieron " + cantidadVendida + " unidades de " + nombre + ".");
        } else {
            System.out.println("Error: No hay suficiente stock de " + nombre + ".");
        }
    }
}

// 2. CLASE DERIVADA (Subclase)
// Usamos la palabra 'extends' para indicar la Herencia Simple.
class Ventana extends Producto {
    // Atributo exclusivo de la subclase Ventana
    String tipoMarco;

    // Constructor de la subclase
    public Ventana(String nombre, double precio, int cantidadEnStock, String tipoMarco) {
        // 'super' llama al constructor de la Clase Base para reutilizar ese código
        super(nombre, precio, cantidadEnStock);
        this.tipoMarco = tipoMarco;
    }

    // REDEFINICIÓN DE MÉTODOS (Sobrescritura)
    // Modificamos el método original para adaptarlo a esta subclase
    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles(); // Ejecuta el método original de la Clase Base
        System.out.println("Tipo de Marco: " + tipoMarco); // Agrega funcionalidad nueva
    }

    // Método exclusivo de la subclase Ventana
    public void abrirVentana() {
        System.out.println("Acción: La ventana de " + tipoMarco + " se ha deslizado para abrirse.");
    }
}

// 3. OTRA CLASE DERIVADA (Subclase)
class Puerta extends Producto {
    // Atributo exclusivo de la subclase Puerta
    boolean esVidrioTemplado;

    public Puerta(String nombre, double precio, int cantidadEnStock, boolean esVidrioTemplado) {
        super(nombre, precio, cantidadEnStock);
        this.esVidrioTemplado = esVidrioTemplado;
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        String tipoVidrio = esVidrioTemplado ? "Sí" : "No";
        System.out.println("¿Es vidrio templado?: " + tipoVidrio);
    }

    // Método exclusivo de la subclase Puerta
    public void instalarCerradura() {
        System.out.println("Acción: Se ha instalado una chapa de seguridad en la puerta.");
    }
}

// PROGRAMA PRINCIPAL
public class Main {
    public static void main(String[] args) {
        System.out.println("--- SISTEMA DE INVENTARIO CON HERENCIA ---\n");

        // 4. INSTANCIACIÓN DE OBJETOS DE LAS SUBCLASES
        Ventana ventana1 = new Ventana("Ventana Corrediza 1.20x1.20", 1850.50, 15, "Aluminio 2 pulgadas");
        Puerta puerta1 = new Puerta("Puerta de Baño", 3200.00, 5, true);

        // Prueba de métodos redefinidos (Muestran la información base + la información exclusiva)
        System.out.println("--- Detalles del Inventario ---");
        ventana1.mostrarDetalles();
        System.out.println("-");
        puerta1.mostrarDetalles();
        System.out.println("-------------------------------\n");

        // Prueba de métodos exclusivos de cada clase
        System.out.println("--- Acciones Exclusivas ---");
        ventana1.abrirVentana();
        puerta1.instalarCerradura();
        System.out.println("---------------------------\n");

        // Prueba de métodos heredados de la clase base (ambos objetos usan el mismo código para vender)
        System.out.println("--- Movimientos de Stock ---");
        ventana1.venderMaterial(3);
        puerta1.venderMaterial(10); // Debe dar error porque solo hay 5
    }
}