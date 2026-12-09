package bot;

public class LogicaBot {

    String[] nombresProductos = new String[30];
    double[] preciosProductos = new double[30];
    int[] cantidadesProductos = new int[30];

    int cantidadProductos = 0;
    int estadoActual = 0;
    boolean botActivo = false;

    String nombreProducto;
    double precioProducto;
    int productoSeleccionado;

    public String responder(String mensaje) {
        mensaje = mensaje.trim();

        if (mensaje.equalsIgnoreCase("hola")) {
            botActivo = true;
            estadoActual = 0;
            return menuPrincipal();
        }

        if (!botActivo) {
            return "Escribe hola para comenzar";
        }

        if (mensaje.equalsIgnoreCase("cancelar")) {
            estadoActual = 0;
            return "Operacion cancelada\n\n" + menuPrincipal();
        }

        if (mensaje.equalsIgnoreCase("menu")) {
            estadoActual = 0;
            return menuPrincipal();
        }

        if (estadoActual == 1) {
            nombreProducto = mensaje;
            estadoActual = 2;
            return "Escribe el precio del producto:";
        } else if (estadoActual == 2) {
            try {
                double precioIngresado = Double.parseDouble(mensaje);
                if (precioIngresado <= 0) {
                    return "El precio debe ser mayor que cero:";
                }
                precioProducto = precioIngresado;
                estadoActual = 3;
                return "Escribe la cantidad de productos:";
            } catch (NumberFormatException error) {
                return "Escribe un precio valido:";
            }
        } else if (estadoActual == 3) {
            try {
                int cantidadIngresada = Integer.parseInt(mensaje);
                if (cantidadIngresada < 0) {
                    return "La cantidad no puede ser negativa:";
                }

                nombresProductos[cantidadProductos] = nombreProducto;
                preciosProductos[cantidadProductos] = precioProducto;
                cantidadesProductos[cantidadProductos] = cantidadIngresada;
                cantidadProductos++;
                estadoActual = 0;

                return "Producto agregado correctamente\n\n" + menuPrincipal();
            } catch (NumberFormatException error) {
                return "Escribe una cantidad valida:";
            }
        } else if (estadoActual == 4) {
            estadoActual = 0;
            return consultarProducto(mensaje);
        } else if (estadoActual == 5) {
            productoSeleccionado = encontrarProducto(mensaje);
            if (productoSeleccionado == -1) {
                estadoActual = 0;
                return "El producto no esta registrado\n\n" + menuPrincipal();
            }
            estadoActual = 6;
            return "Cuantas piezas deseas vender?";
        } else if (estadoActual == 6) {
            try {
                int cantidadVenta = Integer.parseInt(mensaje);
                if (cantidadVenta <= 0) {
                    return "La cantidad debe ser mayor que cero:";
                }
                if (cantidadVenta > cantidadesProductos[productoSeleccionado]) {
                    estadoActual = 0;
                    return "No hay suficientes piezas. Solo quedan "
                            + cantidadesProductos[productoSeleccionado]
                            + "\n\n" + menuPrincipal();
                }

                cantidadesProductos[productoSeleccionado] =
                        cantidadesProductos[productoSeleccionado] - cantidadVenta;
                estadoActual = 0;

                return "Venta realizada correctamente\nPiezas restantes: "
                        + cantidadesProductos[productoSeleccionado]
                        + "\n\n" + menuPrincipal();
            } catch (NumberFormatException error) {
                return "Escribe una cantidad valida:";
            }
        }

        switch (mensaje) {
            case "1":
                if (cantidadProductos >= 30) {
                    return "El inventario esta lleno\n\n" + menuPrincipal();
                }
                estadoActual = 1;
                return "Escribe el nombre del producto:";

            case "2":
                return mostrarProductos();

            case "3":
                estadoActual = 4;
                return "Escribe el nombre del producto que deseas buscar:";

            case "4":
                estadoActual = 5;
                return "Escribe el nombre del producto que deseas vender:";

            case "5":
                return generarReporte();

            case "6":
                botActivo = false;
                estadoActual = 0;
                return "Gracias por utilizar el inventario. Hasta pronto.";

            default:
                return "Opcion no valida. Escribe un numero del 1 al 6.";
        }
    }

    public String menuPrincipal() {
        return "MENU DE INVENTARIO\n\n"
                + "1. Agregar producto\n"
                + "2. Mostrar inventario\n"
                + "3. Buscar producto\n"
                + "4. Vender\n"
                + "5. Reporte\n"
                + "6. Salir";
    }

    public String mostrarProductos() {
        if (cantidadProductos == 0) {
            return "El inventario esta vacio\n\n" + menuPrincipal();
        }

        String resultado = "INVENTARIO DE LA TIENDA\n\n";
        for (int posicion = 0; posicion < cantidadProductos; posicion++) {
            resultado = resultado + (posicion + 1) + ". "
                    + nombresProductos[posicion]
                    + "\nPrecio: $" + String.format("%.2f", preciosProductos[posicion])
                    + "\nExistencia: " + cantidadesProductos[posicion] + "\n\n";
        }

        return resultado + menuPrincipal();
    }

    public int encontrarProducto(String nombreBuscado) {
        for (int posicion = 0; posicion < cantidadProductos; posicion++) {
            if (nombresProductos[posicion].equalsIgnoreCase(nombreBuscado)) {
                return posicion;
            }
        }
        return -1;
    }

    public String consultarProducto(String nombreBuscado) {
        int posicionEncontrada = encontrarProducto(nombreBuscado);

        if (posicionEncontrada == -1) {
            return "El producto no esta registrado\n\n" + menuPrincipal();
        }

        return "Producto encontrado\nNombre: " + nombresProductos[posicionEncontrada]
                + "\nPrecio: $" + String.format("%.2f", preciosProductos[posicionEncontrada])
                + "\nExistencia: " + cantidadesProductos[posicionEncontrada]
                + "\n\n" + menuPrincipal();
    }

    public String generarReporte() {
        if (cantidadProductos == 0) {
            return "El inventario esta vacio\n\n" + menuPrincipal();
        }

        double valorInventario = 0;
        int posicionProductoMasCaro = 0;

        for (int posicion = 0; posicion < cantidadProductos; posicion++) {
            valorInventario = valorInventario
                    + preciosProductos[posicion] * cantidadesProductos[posicion];

            if (preciosProductos[posicion] > preciosProductos[posicionProductoMasCaro]) {
                posicionProductoMasCaro = posicion;
            }
        }

        return "REPORTE DEL INVENTARIO\n\n"
                + "Valor total: $" + String.format("%.2f", valorInventario)
                + "\nProducto mas caro: " + nombresProductos[posicionProductoMasCaro]
                + "\nPrecio: $" + String.format("%.2f", preciosProductos[posicionProductoMasCaro])
                + "\n\n" + menuPrincipal();
    }
}
