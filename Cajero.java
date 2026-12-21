import java.util.Scanner;

public class Cajero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Departamento departamento = new Departamento();

        System.out.println("==CAJERO==");
        int cantidadProductos;

        do {
            System.out.print("Ingrese la cantidad de productos: ");
            cantidadProductos = scanner.nextInt();

            if (cantidadProductos < 2) {
                System.out.println("Debe comprar al menos 2 productos");
            }
        } while (cantidadProductos < 2);

        Producto[] productos = new Producto[cantidadProductos];

        for (int i = 0; i < cantidadProductos; i++) {

            System.out.println("Producto " + (i + 1) + ":");
            scanner.nextLine();

            System.out.print("Ingrese el nombre del producto: ");
            String nombre = scanner.nextLine();

            System.out.println ("Seleccione el departamento del producto:");
            System.out.println("0. Ropa");
            System.out.println("1. Electrónica y tecnología");
            System.out.println("2. Higiene y cuidado personal");
            System.out.println("3. Alimentos");

            System.out.print("Ingrese el número del departamento: ");
            int indiceDepartamento = scanner.nextInt();

            System.out.print("Precio del producto: ");
            double precio = scanner.nextDouble();

            productos[i] = new Producto(nombre, departamento, indiceDepartamento, precio);
        }

double total = 0;

for (int i = 0; i < productos.length; i++) {
    total += productos[i].getPrecio();
    }

System.out.println("Total a pagar: " + total);

double pago;
do {
    System.out.print("Ingrese el pago: ");
    pago = scanner.nextDouble();

    if (pago < total) {
        System.out.println("Dinero insuficiente. Intente nuevamente.");
    }     
} while (pago < total);

Ticket ticket = new Ticket(productos, pago);

System.out.println("\n" + ticket);

scanner.close();
    }
}   

