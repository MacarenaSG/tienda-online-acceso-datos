package org.example;

import org.example.dao.ClienteDAO;
import org.example.dao.ConsultasDAO;
import org.example.dao.DetallePedidoDAO;
import org.example.dao.PedidoDAO;
import org.example.dao.ProductoDAO;
import org.example.model.Cliente;
import org.example.model.DetallePedido;
import org.example.model.Pedido;
import org.example.model.Producto;

import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static ClienteDAO clienteDAO = new ClienteDAO();
    static ProductoDAO productoDAO = new ProductoDAO();
    static PedidoDAO pedidoDAO = new PedidoDAO();
    static DetallePedidoDAO detallePedidoDAO = new DetallePedidoDAO();
    static ConsultasDAO consultasDAO = new ConsultasDAO();

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Selecciona una opcion: ");

            switch (opcion) {
                case 1:
                    menuClientes();
                    break;
                case 2:
                    menuProductos();
                    break;
                case 3:
                    menuPedidos();
                    break;
                case 4:
                    menuConsultasAvanzadas();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    public static void mostrarMenuPrincipal() {
        System.out.println("\n===== TIENDA ONLINE DE MAQUILLAJE =====");
        System.out.println("1. Gestionar clientes");
        System.out.println("2. Gestionar productos");
        System.out.println("3. Gestionar pedidos");
        System.out.println("4. Búsquedas y consultas");
        System.out.println("0. Salir");
    }

    public static void menuClientes() {
        int opcion;

        do {
            System.out.println("\n----- GESTION DE CLIENTES -----");
            System.out.println("1. Insertar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Actualizar ciudad de cliente");
            System.out.println("4. Actualizar telefono de cliente");
            System.out.println("5. Eliminar cliente");
            System.out.println("0. Volver");

            opcion = leerEntero("Selecciona una opcion: ");

            switch (opcion) {
                case 1:
                    insertarCliente();
                    break;
                case 2:
                    listarClientes();
                    break;
                case 3:
                    actualizarCiudadCliente();
                    break;
                case 4:
                    actualizarTelefonoCliente();
                    break;
                case 5:
                    eliminarCliente();
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    public static void insertarCliente() {
        System.out.println("\n--- INSERTAR CLIENTE ---");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Apellidos: ");
        String apellidos = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Telefono: ");
        String telefono = scanner.nextLine();

        System.out.print("Ciudad: ");
        String ciudad = scanner.nextLine();

        Cliente cliente = new Cliente(nombre, apellidos, email, telefono, ciudad);
        clienteDAO.insertarCliente(cliente);
    }

    public static void listarClientes() {
        System.out.println("\n--- LISTA DE CLIENTES ---");

        List<Cliente> clientes = clienteDAO.consultarClientes();

        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
        } else {
            for (Cliente cliente : clientes) {
                System.out.println(cliente);
            }
        }
    }

    public static void actualizarCiudadCliente() {
        System.out.println("\n--- ACTUALIZAR CIUDAD DE CLIENTE ---");

        int idCliente;

        while (true) {
            idCliente = leerEntero("Introduce el ID del cliente: ");

            if (clienteDAO.existeCliente(idCliente)) {
                break;
            } else {
                System.out.println("ID no encontrado. Introduce otro.");
            }
        }

        System.out.print("Nueva ciudad: ");
        String ciudad = scanner.nextLine();

        clienteDAO.actualizarCiudad(idCliente, ciudad);
    }

    public static void actualizarTelefonoCliente() {
        System.out.println("\n--- ACTUALIZAR TELEFONO DE CLIENTE ---");

        int idCliente;

        while (true) {
            idCliente = leerEntero("Introduce el ID del cliente: ");

            if (clienteDAO.existeCliente(idCliente)) {
                break;
            } else {
                System.out.println("ID no encontrado. Introduce otro.");
            }
        }

        System.out.print("Nuevo telefono: ");
        String telefono = scanner.nextLine();

        clienteDAO.actualizarTelefono(idCliente, telefono);
    }

    public static void eliminarCliente() {
        System.out.println("\n--- ELIMINAR CLIENTE ---");

        int idCliente;

        while (true) {
            idCliente = leerEntero("Introduce el ID del cliente a eliminar: ");

            if (clienteDAO.existeCliente(idCliente)) {
                break;
            } else {
                System.out.println("ID no encontrado. Introduce otro.");
            }
        }

        clienteDAO.eliminarCliente(idCliente);
    }

    public static void menuProductos() {
        int opcion;

        do {
            System.out.println("\n----- GESTION DE PRODUCTOS -----");
            System.out.println("1. Insertar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Actualizar stock");
            System.out.println("4. Eliminar producto");
            System.out.println("0. Volver");

            opcion = leerEntero("Selecciona una opcion: ");

            switch (opcion) {
                case 1:
                    insertarProducto();
                    break;
                case 2:
                    listarProductos();
                    break;
                case 3:
                    actualizarStockProducto();
                    break;
                case 4:
                    eliminarProducto();
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }


    public static void insertarProducto() {
        System.out.println("\n--- INSERTAR PRODUCTO ---");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        double precio = leerDouble("Precio: ");
        int stock = leerEntero("Stock: ");

        String categoria = elegirCategoria();

        Producto producto = new Producto(nombre, precio, stock, categoria);
        productoDAO.insertarProducto(producto);
    }

    public static String elegirCategoria() {
        String[] categorias = {
                "Base",
                "Corrector",
                "Colorete",
                "Iluminador",
                "Ojos",
                "Labios",
                "Polvos"
        };

        System.out.println("Categorias disponibles:");
        for (int i = 0; i < categorias.length; i++) {
            System.out.println((i + 1) + ". " + categorias[i]);
        }

        int opcion;

        while (true) {
            opcion = leerEntero("Selecciona una categoria: ");

            if (opcion >= 1 && opcion <= categorias.length) {
                return categorias[opcion - 1];
            } else {
                System.out.println("Opcion no valida. Introduce otro numero.");
            }
        }
    }


    public static void listarProductos() {
        System.out.println("\n--- LISTA DE PRODUCTOS ---");

        List<Producto> productos = productoDAO.consultarProductos();

        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
        } else {
            for (Producto producto : productos) {
                System.out.println(producto);
            }
        }
    }

    public static void actualizarStockProducto() {
        System.out.println("\n--- ACTUALIZAR STOCK DE PRODUCTO ---");

        int idProducto;

        while (true) {
            idProducto = leerEntero("Introduce el ID del producto: ");

            if (productoDAO.existeProducto(idProducto)) {
                break;
            } else {
                System.out.println("ID no encontrado. Introduce otro.");
            }
        }

        int nuevoStock = leerEntero("Nuevo stock: ");
        productoDAO.actualizarStock(idProducto, nuevoStock);
    }

    public static void eliminarProducto() {
        System.out.println("\n--- ELIMINAR PRODUCTO ---");

        int idProducto;

        while (true) {
            idProducto = leerEntero("Introduce el ID del producto a eliminar: ");

            if (productoDAO.existeProducto(idProducto)) {
                break;
            } else {
                System.out.println("ID no encontrado. Introduce otro.");
            }
        }

        productoDAO.eliminarProducto(idProducto);
    }

    public static void menuPedidos() {
        int opcion;

        do {
            System.out.println("\n----- GESTION DE PEDIDOS -----");
            System.out.println("1. Crear pedido");
            System.out.println("2. Añadir producto a pedido");
            System.out.println("3. Actualizar estado del pedido");
            System.out.println("0. Volver");

            opcion = leerEntero("Selecciona una opcion: ");

            switch (opcion) {
                case 1:
                    crearPedido();
                    break;
                case 2:
                    anadirProductoAPedido();
                    break;
                case 3:
                    actualizarEstadoPedido();
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    public static void crearPedido() {
        System.out.println("\n--- CREAR PEDIDO ---");
        System.out.println("\nClientes disponibles:");

        List<Cliente> clientes = clienteDAO.consultarClientes();

        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        for (Cliente cliente : clientes) {
            System.out.println("ID: " + cliente.getIdCliente() +
                    " | Nombre: " + cliente.getNombre() +
                    " " + cliente.getApellidos());
        }

        int idCliente;

        while (true) {
            idCliente = leerEntero("Introduce el ID del cliente: ");

            if (clienteDAO.existeCliente(idCliente)) {
                break;
            } else {
                System.out.println("ID no encontrado. Introduce otro.");
            }
        }

        String estado = elegirEstadoPedido();

        Pedido pedido = new Pedido(idCliente, estado);
        int idPedidoGenerado = pedidoDAO.insertarPedido(pedido);

        if (idPedidoGenerado != -1) {
            System.out.println("Pedido creado correctamente con ID: " + idPedidoGenerado);
        }
    }

    public static String elegirEstadoPedido() {
        String[] estados = {
                "pendiente",
                "enviado",
                "entregado",
                "cancelado"
        };

        System.out.println("Estados disponibles:");
        for (int i = 0; i < estados.length; i++) {
            System.out.println((i + 1) + ". " + estados[i]);
        }

        int opcion;

        while (true) {
            opcion = leerEntero("Selecciona un estado: ");

            if (opcion >= 1 && opcion <= estados.length) {
                return estados[opcion - 1];
            } else {
                System.out.println("Opcion no valida. Introduce otro numero.");
            }
        }
    }

    public static void anadirProductoAPedido() {
        System.out.println("\n--- ANADIR PRODUCTO A PEDIDO ---");

        System.out.println("\nPedidos disponibles:");
        pedidoDAO.mostrarPedidosConCliente();

        int idPedido;
        int idProducto;

        while (true) {
            idPedido = leerEntero("Introduce el ID del pedido: ");

            if (!pedidoDAO.existePedido(idPedido)) {
                System.out.println("ID de pedido no encontrado. Introduce otro.");
                continue;
            }

            String estadoPedido = pedidoDAO.obtenerEstadoPedido(idPedido);

            if (estadoPedido == null) {
                System.out.println("No se pudo comprobar el estado del pedido.");
                continue;
            }

            if (estadoPedido.equalsIgnoreCase("enviado")
                    || estadoPedido.equalsIgnoreCase("entregado")
                    || estadoPedido.equalsIgnoreCase("cancelado")) {
                System.out.println("No se pueden añadir productos a un pedido con estado: " + estadoPedido + ".");
                System.out.println("Selecciona un pedido en estado pendiente.");
                continue;
            }

            break;
        }

        System.out.println("\nProductos disponibles:");
        List<Producto> productos = productoDAO.consultarProductos();

        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        for (Producto producto : productos) {
            System.out.println("ID: " + producto.getIdProducto() +
                    " | Nombre: " + producto.getNombre() +
                    " | Stock: " + producto.getStock() +
                    " | Categoria: " + producto.getCategoria());
        }

        Producto productoSeleccionado;

        while (true) {
            idProducto = leerEntero("Introduce el ID del producto: ");

            if (!productoDAO.existeProducto(idProducto)) {
                System.out.println("ID de producto no encontrado. Introduce otro.");
                continue;
            }

            productoSeleccionado = productoDAO.obtenerProductoPorId(idProducto);

            if (productoSeleccionado == null) {
                System.out.println("Error al obtener el producto.");
                continue;
            }

            if (productoSeleccionado.getStock() <= 0) {
                System.out.println("Ese producto no tiene stock disponible. Elige otro.");
                continue;
            }

            break;
        }

        int cantidad;

        while (true) {
            cantidad = leerEntero("Cantidad (stock disponible: " + productoSeleccionado.getStock() + "): ");

            if (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor que 0.");
            } else if (cantidad > productoSeleccionado.getStock()) {
                System.out.println("No hay suficiente stock. Introduce una cantidad menor o igual a " + productoSeleccionado.getStock() + ".");
            } else {
                break;
            }
        }

        DetallePedido detallePedido = new DetallePedido(idPedido, idProducto, cantidad);
        boolean insertado = detallePedidoDAO.insertarDetallePedido(detallePedido);

        if (insertado) {
            int nuevoStock = productoSeleccionado.getStock() - cantidad;
            productoDAO.actualizarStock(idProducto, nuevoStock);
            System.out.println("Producto añadido al pedido y stock actualizado.");
        }
    }


    public static void actualizarEstadoPedido() {
        System.out.println("\n--- ACTUALIZAR ESTADO DE PEDIDO ---");

        System.out.println("\nPedidos disponibles:");
        pedidoDAO.mostrarPedidosConCliente();

        int idPedido;

        while (true) {
            idPedido = leerEntero("Introduce el ID del pedido: ");

            if (pedidoDAO.existePedido(idPedido)) {
                break;
            } else {
                System.out.println("ID no encontrado. Introduce otro.");
            }
        }

        String estado = elegirEstadoPedido();

        pedidoDAO.actualizarEstado(idPedido, estado);
    }

    public static void menuConsultasAvanzadas() {
        int opcion;

        do {
            System.out.println("\n----- BÚSQUEDAS Y CONSULTAS -----");
            System.out.println("1. Consultar todos los pedidos");
            System.out.println("2. Buscar productos por categoria");
            System.out.println("3. Listado de pedidos por cliente");
            System.out.println("4. Mostrar productos con stock menor a 10");
            System.out.println("5. Filtrar productos");
            System.out.println("0. Volver");

            opcion = leerEntero("Selecciona una opcion: ");

            switch (opcion) {
                case 1:
                    verPedidosConClienteYProducto();
                    break;
                case 2:
                    buscarProductosPorCategoria();
                    break;
                case 3:
                    contarPedidosPorCliente();
                    break;
                case 4:
                    mostrarProductosConPocoStock();
                    break;
                case 5:
                    buscarProductosConFiltrosCombinados();
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    public static void verPedidosConClienteYProducto() {
        System.out.println("\n--- LISTADO DE PEDIDOS ---");
        consultasDAO.verPedidosConClienteYProducto();
    }

    public static void buscarProductosPorCategoria() {
        System.out.println("\n--- BUSCAR PRODUCTOS POR CATEGORIA ---");

        List<String> categorias = consultasDAO.obtenerCategorias();

        if (categorias.isEmpty()) {
            System.out.println("No hay categorias disponibles.");
            return;
        }

        System.out.println("Categorias disponibles:");
        for (int i = 0; i < categorias.size(); i++) {
            System.out.println((i + 1) + ". " + categorias.get(i));
        }

        int opcion;

        while (true) {
            opcion = leerEntero("Selecciona una categoria: ");

            if (opcion >= 1 && opcion <= categorias.size()) {
                break;
            } else {
                System.out.println("Opcion no valida. Introduce otro numero.");
            }
        }

        String categoriaSeleccionada = categorias.get(opcion - 1);
        System.out.println("\nCategoria elegida: " + categoriaSeleccionada);

        consultasDAO.buscarProductosPorCategoria(categoriaSeleccionada);
    }

    public static void contarPedidosPorCliente() {
        System.out.println("\n--- LISTADO DE PEDIDOS POR CLIENTE ---");
        consultasDAO.contarPedidosPorCliente();
    }

    public static void mostrarProductosConPocoStock() {
        System.out.println("\n--- PRODUCTOS CON BAJO STOCK ---");
        consultasDAO.mostrarProductosConPocoStock();
    }

    public static void buscarProductosConFiltrosCombinados() {
        System.out.println("\n--- FILTRAR PRODUCTOS ---");

        List<String> categorias = consultasDAO.obtenerCategorias();

        if (categorias.isEmpty()) {
            System.out.println("No hay categorias disponibles.");
            return;
        }

        System.out.println("Categorias disponibles:");
        for (int i = 0; i < categorias.size(); i++) {
            System.out.println((i + 1) + ". " + categorias.get(i));
        }

        int opcionCategoria;

        while (true) {
            opcionCategoria = leerEntero("Selecciona una categoria: ");

            if (opcionCategoria >= 1 && opcionCategoria <= categorias.size()) {
                break;
            } else {
                System.out.println("Opcion no valida. Introduce otro numero.");
            }
        }

        String categoriaSeleccionada = categorias.get(opcionCategoria - 1);

        double precioMaximo = leerDouble("Introduce el precio maximo: ");
        int stockMinimo = leerEntero("Introduce el stock minimo: ");

        consultasDAO.buscarProductosConFiltros(categoriaSeleccionada, precioMaximo, stockMinimo);
    }

    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debes introducir un numero entero.");
            }
        }
    }

    public static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debes introducir un numero valido.");
            }
        }
    }
}