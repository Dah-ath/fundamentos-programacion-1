package bot;

// ============================================================
//  LogicaBot.java  ->  LA LOGICA DE TU BOT (ESTE SI ES TUYO)
//
//  Por ahora es un ECO: responde exactamente lo mismo que le
//  escribas. Sirve para comprobar que tu bot ya quedo conectado
//  y respondiendo en Telegram.
//
//  Mas adelante, este metodo responder() es donde va la logica
//  de tu integradora: pedirle los datos a tu API con ClienteApi
//  y armar la respuesta.
// ============================================================

//Angel Dahir Hernandez Atilano 1B
//Aqui ya inicia mi bot
public class LogicaBot {

    private String[] nombres = new String[30];
    private double[] precios = new double[30];
    private int[] existencias = new int[30];
    private int totalProductos = 0;
    private int estado=0;
    private boolean activo=true;
    private String nombreProducto="";
    private double precioProduc=0;
    private int posicionProdc= -1;

    public String responder(String mensaje) {
        mensaje = mensaje.trim();
        if (mensaje.equalsIgnoreCase("hola")) {
            activo = true;
            estado = 0;
            return "¡Que tal! Bienvenido al inventario.\n\n"+mostrarMenu();
        }
        if (!activo) {
            return "El bot esta ausente, dile hola para comenzar a hablar con el.";
        }
        if (mensaje.equalsIgnoreCase("cancelar")) {
            estado = 0;
            return "Registro cancelado, fue un error perdona.\n\n"+mostrarMenu();
        }
        if (mensaje.equalsIgnoreCase("menu")) {
            estado = 0;
            return mostrarMenu();
        }

        switch (estado) {
            case 0:
                switch (mensaje) {
                    case "1":
                        if (totalProductos == 30) {
                            return "¡El inventario esta lleno, ya no caben mas productos!\n\n" + mostrarMenu();
                        }
                        estado=1;
                        return "Escribe el nombre del producto a registrar:";
                    case "2":
                        return mostrarInventario();
                    case "3":
                        estado=4;
                        return "Escribe el nombre del producto que quieras buscar:";
                    case "4":
                        estado=5;
                        return "Escribe el nombre del producto que quieras vender:";
                    case "5":
                        return generarReporte();
                    case "6":
                        activo=false;
                        return "¡Vuelva pronto! Llamame con un hola cuando quieras volver a entrar al inventario.";
                    default:
                        return "Opcion invalida, intentalo de nuevo.\n\n" + mostrarMenu();
                }

            case 1:
                if (mensaje.isEmpty()) {
                    return "¡El nombre del producto no puede estar vacio!, escribelo:";
                }
                nombreProducto=mensaje;
                estado=2;
                return "Escribe el precio del producto:";
            case 2:
                try {
                    precioProduc= Double.parseDouble(mensaje.replace(",", "."));
                    if (Double.isNaN(precioProduc) || Double.isInfinite(precioProduc) || precioProduc<=0) {
                        return "El precio debe ser mayor que 0. Intenta nuevamente:";
                    }
                    estado=3;
                    return "Escribe la existencia del producto:";
                } catch (NumberFormatException e) {
                    return "Precio no valido, debe de ser mayor que 0, ingresalo nuevamente:";
                }
            case 3:
                try {
                    int existencia = Integer.parseInt(mensaje);
                    if (existencia < 0) {
                        return "La existencia no puede ser negativa, ingresala de nuevo:";
                    }
                    nombres[totalProductos]=nombreProducto;
                    precios[totalProductos]=precioProduc;
                    existencias[totalProductos]=existencia;
                    totalProductos++;
                    estado=0;
                    return "¡El producto ha sido registrado correctamente!\n\n"
                            +"El nombre del producto es: "+nombreProducto
                            +"\nPrecio del producto: $"+String.format(java.util.Locale.US, "%.2f", precioProduc)
                            +"\nExistencia del producto: "+existencia
                            +"\n\n"+mostrarMenu();
                } catch (NumberFormatException e) {
                    return "La existencia no es valida, escribe un numero entero:";
                }
            case 4:
                int posicionBusqueda=buscarProducto(mensaje);
                estado=0;
                if (posicionBusqueda==-1) {
                    return "El producto "+mensaje+" no esta registrado.\n\n"+mostrarMenu();
                } else {
                    return "Producto encontrado:\n"
                            + "Nombre del producto: "+nombres[posicionBusqueda]
                            + "\nPrecio del producto: $"+String.format(java.util.Locale.US, "%.2f", precios[posicionBusqueda])
                            + "\nExistencia del producto: "+existencias[posicionBusqueda]
                            + "\n\n"+mostrarMenu();
                }
            case 5:
                posicionProdc=buscarProducto(mensaje);
                if (posicionProdc== -1) {
                    estado=0;
                    return "El producto "+mensaje+" no esta registrado.\n\n"+mostrarMenu();
                }
                estado=6;
                return "Listo, el producto ha sido encontrado: "+nombres[posicionProdc]
                        + "\nExistencia actual disponible: "+existencias[posicionProdc]
                        + "\n¿Cuantas piezas vas a querer vender?";
            case 6:
                try {
                    int cantidad=Integer.parseInt(mensaje);
                    if (cantidad<=0) {
                        return "La cantidad debe de ser mayor que 0, ingresala nuevamente:";
                    }
                    if (cantidad>existencias[posicionProdc]) {
                        int disponibles=existencias[posicionProdc];
                        estado=0;
                        return "No hay suficientes existencias para realizar ninguna venta."
                                + "\nSolo quedan "+disponibles+" piezas."
                                + "\n¡No se logro realizar la venta!\n\n"+mostrarMenu();
                    }
                    existencias[posicionProdc] -=cantidad;
                    int restantes=existencias[posicionProdc];
                    estado=0;
                    return "¡Venta realizada correctamente!"
                            + "\nNombre del producto: "+nombres[posicionProdc]
                            + "\nPiezas vendidas: "+cantidad
                            + "\nPiezas restantes: "+restantes
                            + "\n\n"+mostrarMenu();
                } catch (NumberFormatException e) {
                    return "Cantidad no valida. Escribe un numero entero:";
                }
            default:
                estado = 0;
                return mostrarMenu();
        }
    }
    private String mostrarMenu() {
        return "MENU DE INVENTARIO\n\n"
                + "1. Agregar producto\n"
                + "2. Mostrar inventario\n"
                + "3. Buscar producto\n"
                + "4. Vender\n"
                + "5. Reporte\n"
                + "6. Salir\n\n"
                + "Selecciona una opcion:";
    }

    private String mostrarInventario() {
        if (totalProductos==0) {
            return "El inventario esta vacio.\n\n"+mostrarMenu();
        }
        String resultado="INVENTARIO DE PRODUCTOS REGISTRADOS\n\n";
        for (int i=0; i<totalProductos; i++) {
            resultado +=(i + 1)+". "+nombres[i]
                    + "\nPrecio del producto: $"+String.format(java.util.Locale.US, "%.2f", precios[i])
                    + "\nExistencia del producto: "+existencias[i]
                    + "\n\n";
        }
        return resultado+mostrarMenu();
    }
    private int buscarProducto(String nombre) {
        for (int i=0; i<totalProductos; i++) {
            if (nombres[i].equalsIgnoreCase(nombre.trim())) {
                return i;
            }
        }
        return -1;
    }
    private String generarReporte() {
        double valorTotal=0;
        int posicionMayor= -1;
        for (int i=0; i<totalProductos; i++) {
            valorTotal+=precios[i]*existencias[i];
            if (posicionMayor== -1 || precios[i]>precios[posicionMayor]) {
                posicionMayor=i;
            }
        }
        String resultado="REPORTE DEL INVENTARIO\n\n";
        resultado+="El valor total del inventario es de: $"
                + String.format(java.util.Locale.US, "%.2f", valorTotal);
        if (posicionMayor != -1) {
            resultado+="\n\nEl producto mas caro es: "+nombres[posicionMayor]
                    + "\nY su precio es de: $"+String.format(java.util.Locale.US, "%.2f", precios[posicionMayor]);
        } else {
            resultado+="\n\nNo hay productos registrados.";
        }
        return resultado+"\n\n" + mostrarMenu();
    }
}