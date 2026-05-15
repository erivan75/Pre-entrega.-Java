import java.util.*; 
public class Main {
    // Atributos de clase (Variables estáticas) para guardar los datos en memoria
    private static ArrayList<Producto> inventario = new ArrayList<>();
    private static ArrayList<Pedido> historialPedidos = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;
        do {
            System.out.println("\n================ SISTEMA DE GESTIÓN ================");
            System.out.println("1) Agregar producto");
            System.out.println("2) Listar productos");
            System.out.println("3) Buscar/Actualizar producto");
            System.out.println("4) Eliminar producto");
            System.out.println("5) Crear un pedido");
            System.out.println("6) Listar pedidos");
            System.out.println("7) Salir");
            System.out.print("\nElija una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {
                    case 1: agregarProducto(); break;
                    case 2: listarProductos(); break;
                    case 3: buscarActualizar(); break;
                    case 4: eliminarProducto(); break;
                    case 5: crearPedido(); break;
                    case 6: listarPedidos(); break;
                    case 7: System.out.println("Finalizando programa. ¡Hasta luego!"); break;
                    default: System.out.println("Opción no válida, intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor, ingrese un número entero.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado: " + e.getMessage());
            }

        } while (opcion != 7);
    }

    private static void agregarProducto() {
        System.out.print("Nombre del producto: ");
        String nombre = sc.nextLine();
        System.out.print("Precio: ");
        double precio = Double.parseDouble(sc.nextLine());
        System.out.print("Cantidad en Stock: ");
        int stock = Integer.parseInt(sc.nextLine());

        Producto nuevo = new Producto(nombre, precio, stock);
        inventario.add(nuevo);
        System.out.println("Producto agregado correctamente.");
    }

    private static void listarProductos() {
        System.out.println("\n--- LISTA DE PRODUCTOS ---");
        if (inventario.isEmpty()) {
            System.out.println("No hay productos registrados.");
        } else {
            for (int i = 0; i < inventario.size(); i++) {
                System.out.println(inventario.get(i).toString());
            }
        }
    }

    private static void buscarActualizar() {
        System.out.print("Ingrese el ID del producto a buscar/actualizar: ");
        int idBuscado = Integer.parseInt(sc.nextLine());
        boolean encontrado = false;

        for (int i = 0; i < inventario.size(); i++) {
            Producto p = inventario.get(i);
            if (p.getId() == idBuscado) {
                System.out.println("Producto encontrado: " + p);
                System.out.print("Ingrese nuevo precio (o el mismo para no cambiar): ");
                p.setPrecio(Double.parseDouble(sc.nextLine()));
                System.out.print("Ingrese nuevo stock: ");
                p.setStock(Integer.parseInt(sc.nextLine()));
                System.out.println("Datos actualizados.");
                encontrado = true;
                break;
            }
        }
        if (!encontrado) System.out.println("No se encontró el producto.");
    }

    private static void eliminarProducto() {
        System.out.print("Ingrese el ID del producto a eliminar: ");
        int idEliminar = Integer.parseInt(sc.nextLine());
        boolean encontrado = false;

        for (int i = 0; i < inventario.size(); i++) {
            if (inventario.get(i).getId() == idEliminar) {
                inventario.remove(i);
                encontrado = true;
                System.out.println("Producto eliminado.");
                break;
            }
        }
        if (!encontrado) System.out.println("No se encontró el ID.");
    }

    private static void crearPedido() {
        if (inventario.isEmpty()) {
            System.out.println("No hay productos para vender.");
            return;
        }

        Pedido nuevoPedido = new Pedido();
        System.out.print("¿Cuántos productos diferentes desea agregar al pedido? ");
        int cantidadItems = Integer.parseInt(sc.nextLine());

        try {
            for (int i = 0; i < cantidadItems; i++) {
                System.out.print("Ingrese ID del producto: ");
                int idBuscado = Integer.parseInt(sc.nextLine());
                System.out.print("Cantidad deseada: ");
                int cantidadDeseada = Integer.parseInt(sc.nextLine());

                Producto encontrado = null;
                for (int j = 0; j < inventario.size(); j++) {
                    if (inventario.get(j).getId() == idBuscado) {
                        encontrado = inventario.get(j);
                        break;
                    }
                }

                if (encontrado == null) {
                    System.out.println("Ese producto no existe. Intente con otro.");
                    i--; 
                    continue;
                }

                if (encontrado.getStock() < cantidadDeseada) {
                    throw new StockInsuficienteException("Stock insuficiente para " + encontrado.getNombre() + ". Disponible: " + encontrado.getStock());
                }

                encontrado.setStock(encontrado.getStock() - cantidadDeseada);
                nuevoPedido.agregarProducto(encontrado, cantidadDeseada);
            }

            historialPedidos.add(nuevoPedido);
            System.out.println("¡Pedido creado exitosamente!");

        } catch (StockInsuficienteException e) {
            System.out.println("Error en el pedido: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ocurrió un error al procesar el pedido.");
        }
    }

    private static void listarPedidos() {
        System.out.println("\n--- HISTORIAL DE PEDIDOS ---");
        if (historialPedidos.isEmpty()) {
            System.out.println("Aún no se han realizado pedidos.");
        } else {
            for (int i = 0; i < historialPedidos.size(); i++) {
                historialPedidos.get(i).mostrarPedido();
            }
        }
    }
}

    

