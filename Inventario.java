/**
 * Inventario
 */
import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Inventario {
    public static void main(String[] args) {
        String[] productos = {
            "Teclado", "Mouse", "Monitor", "Audifonos", "Webcam",
            "Parlantes", "Memoria USB", "Disco SSD", "Cable HDMI", "Cargador"
        };

        int[] stock = { 15, 8, 4, 20, 3, 12, 25, 6, 18, 5 };

        double[] precios = {
            85000, 45000, 650000, 120000, 180000,
            95000, 30000, 280000, 35000, 70000
        };

        Scanner input = new Scanner(System.in);

        int opcion;
        do {
            System.out.println("\nMenú de Inventario:");
            System.out.println("• 1 → Mostrar inventario.");
            System.out.println("• 2 → Buscar producto.");
            System.out.println("• 3 → Mostrar productos para reponer.");
            System.out.println("• 4 → Clasificar stock.");
            System.out.println("• 5 → Mostrar producto más caro.");
            System.out.println("• 6 → Mostrar valor total.");
            System.out.println("• 7 → Finalizar.");
            System.out.print("Ingrese una opción: ");

            opcion = input.nextInt();
            input.nextLine(); // limpiar buffer

            if (opcion == 1) {
                // Mostrar inventario
                double totalPrecio = 0;
                for (int i = 0; i < productos.length; i++) {
                    System.out.println("Stock: " + stock[i] +
                                       " | Producto: " + productos[i] +
                                       " | Precio: $" + precios[i]);
                    totalPrecio += precios[i];
                }
                System.out.println("Valor acumulado de precios: $" + totalPrecio);

            } else if (opcion == 2) {
                // Buscar producto
                System.out.print("Ingrese el nombre del producto a buscar: ");
                String buscarProducto = input.nextLine();
                boolean encontrado = false;

                for (int i = 0; i < productos.length; i++) {
                    if (productos[i].equalsIgnoreCase(buscarProducto)) {
                        System.out.println("Producto encontrado: " + productos[i] +
                                           " | Stock: " + stock[i] +
                                           " | Precio: $" + precios[i]);
                        encontrado = true;
                        break;
                    }
                }
                if (!encontrado) {
                    System.out.println("Producto no encontrado.");
                }

            } else if (opcion == 3) {
                // Mostrar productos para reponer
                System.out.println("Productos con stock crítico (≤5):");
                for (int i = 0; i < stock.length; i++) {
                    if (stock[i] <= 5) {
                        System.out.println(productos[i] + " → " + stock[i] + " unidades");
                    }
                }

            } else if (opcion == 4) {
                // Clasificar stock
                int agotados = 0, criticos = 0, bajos = 0, suficientes = 0;

                for (int i = 0; i < productos.length; i++) {
                    if (stock[i] == 0) {
                        System.out.println("Agotado → " + productos[i]);
                        agotados++;
                    } else if (stock[i] >= 1 && stock[i] <= 5) {
                        System.out.println("Crítico → " + productos[i]);
                        criticos++;
                    } else if (stock[i] >= 6 && stock[i] <= 10) {
                        System.out.println("Bajo → " + productos[i]);
                        bajos++;
                    } else if (stock[i] > 10) {
                        System.out.println("Suficiente → " + productos[i]);
                        suficientes++;
                    }
                }

                System.out.println("Resumen → Agotados: " + agotados +
                                   " | Críticos: " + criticos +
                                   " | Bajos: " + bajos +
                                   " | Suficientes: " + suficientes);

            } else if (opcion == 5) {
                // Producto más caro
                double maximo = Arrays.stream(precios).max().getAsDouble();
                int indiceMaximo = IntStream.range(0, precios.length)
                                            .filter(i -> precios[i] == maximo)
                                            .findFirst()
                                            .orElse(-1);

                System.out.println("El producto más caro es: " +
                                   productos[indiceMaximo] + " → $" + precios[indiceMaximo]);

            } else if (opcion == 6) {
                // Valor total
                double totalPrecio = Arrays.stream(precios).sum();
                System.out.println("Valor total de todos los productos: $" + totalPrecio);

            } else if (opcion == 7) {
                System.out.println("Finalizando programa...");
            } else {
                System.out.println("Opción inválida, intente nuevamente.");
            }

        } while (opcion != 7);

        input.close();
    }
}
