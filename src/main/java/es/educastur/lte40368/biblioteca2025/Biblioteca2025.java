/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package es.educastur.lte40368.biblioteca2025;

import java.lang.reflect.Array;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.text.Position;
import jdk.management.jfr.FlightRecorderMXBean;

/**
 *
 * @author 1dawd18
 */
public class Biblioteca2025 {

    private static ArrayList<Libro> libros = new ArrayList();
    private static ArrayList<Usuario> usuarios = new ArrayList();
    private static ArrayList<Prestamo> prestamos = new ArrayList();
    private static Scanner sc = new Scanner(System.in);
    private static ArrayList<Prestamo> prestamosHist = new ArrayList();

    public static void main(String[] args) {
        cargaDatosPrueba();
        //menu(); COMENTAR - ESTA SERÍA LA LLAMADA AL METODO CON LOS MENUS DE VUESTRA APLICACION
        //uno();
        //dos();
        tres();
        cuatro();
        cinco();

    }

    //MÉTODO PARA MOSTRAR Y CONTABILIZAR LOS PRESTAMOS DE UN USUARIO/A
    public static void muetra() {
        System.out.print("DNI usuario para consultar prestamos:");
        String dni = sc.next();
        int pos = buscaDni(dni);
        if (pos == -1) {
            System.out.println("Ese no DNI no existe en la biblioteca");
        } else {
            System.out.println("Prestamos activos de " + libros.get(pos).getTitulo());
            int cuentaActivos = 0;
            for (Prestamo p : prestamos) {
                if (p.getUsuarioPrest().equals(usuarios.get(pos))) {
                    System.out.println(p);
                    cuentaActivos++;
                }
            }
            System.out.println(usuarios.get(pos).getNombre() + " tiene " + cuentaActivos + " prestamos actualmente");

            System.out.println("\nPrestamos históricos de " + usuarios.get(pos).getNombre());
            int cuentaHistoricos = 0;
            for (Prestamo p : prestamosHist) {
                if (p.getUsuarioPrest().getDni().equalsIgnoreCase(dni)) {
                    System.out.println(p);
                    cuentaHistoricos++;
                }
            }
            System.out.println(usuarios.get(pos).getNombre() + " tiene " + cuentaHistoricos + " prestamos historicos");
            int totales = cuentaActivos + cuentaHistoricos;
            System.out.println(usuarios.get(pos).getNombre() + " tiene " + totales + " prestamos en total");
        }
    }

    public static void uno() {
        System.out.println("CONTABILIZAR METODO LIBROS");
        System.out.print("ISBN  DE LIBRO PARA CONSULTAR:");
        String isbn = sc.next();
        int pos = buscaLibros(isbn);
        if (pos == -1) {
            System.out.println("Ese no DNI no existe en la biblioteca");
        } else {
            System.out.println("Prestamos activos de " + libros.get(pos).getTitulo());
            int cuentaActivos = 0;
            for (Prestamo p : prestamos) {
                if (p.getLibroPrest().equals(libros.get(pos))) {
                    System.out.println(p);
                    cuentaActivos++;
                }
            }
            System.out.println(libros.get(pos).getTitulo() + " tiene " + cuentaActivos + " prestamos actualmente");
            System.out.println("\nPrestamos históricos de " + libros.get(pos).getTitulo());
            int cuentaHistoricos = 0;
            for (Prestamo p : prestamosHist) {
                if (p.getLibroPrest().getIsbn().equalsIgnoreCase(isbn)) {
                    System.out.println(p);
                    cuentaHistoricos++;
                }
            }
            System.out.println(libros.get(pos).getTitulo() + " tiene " + cuentaHistoricos + " prestamos historicos");
            int totales = cuentaActivos + cuentaHistoricos;
            System.out.println(libros.get(pos).getTitulo() + " tiene " + totales + " prestamos en total");
        }
    }

    public static void dos() {
        System.out.println("\nListado de libros nunca prestado");
       
        int sinPrestar = 0;
        for (Prestamo p : prestamos) {
            boolean prestado=false;
            if (p.getLibroPrest().equals(p.getUsuarioPrest())) {
                 prestado=true;
                 break;
            }
            System.out.println(p);
        }
          
    }

    public static void tres() {
        System.out.println("Listado usuarios con pretamos");
        LocalDate hoy = LocalDate.now();
        int presActuales = 0;
        for (Prestamo p : prestamos) {
            if (p.getUsuarioPrest().equals(p.getLibroPrest()) && p.getFechaPrest().equals(hoy)) {
                presActuales++;
                break;
            }
            System.out.println(p.getUsuarioPrest().getNombre() + " " + p.getUsuarioPrest().getEmail() + p.getUsuarioPrest().getTelefono());
        }
    }

    public static void cuatro() {

    }

    public static void cinco() {

    }

    public static void cargaDatosPrueba() {
        libros.add(new Libro("1-11", "El Hobbit", "JRR Tolkien", "Aventuras", 3));
        libros.add(new Libro("1-22", "El Silmarillon", "JRR Tolkien", "Aventuras", 3));
        libros.add(new Libro("1-33", "El Medico", "N. Gordon", "Aventuras", 4));
        libros.add(new Libro("1-44", "Chaman", "N. Gordon", "Aventuras", 3));
        libros.add(new Libro("1-55", "Momo", "M. Ende", "Aventuras", 2));
        libros.add(new Libro("1-66", "Paraiso inhabitado", "A.M.Matute", "Aventuras", 2));
        libros.add(new Libro("1-77", "Olvidado Rey Gudu", "A.M.Matute", "Aventuras", 0));
        libros.add(new Libro("1-88", "El ultimo barco", "D.Villar", "Novela Negra", 3));
        libros.add(new Libro("1-99", "Ojos de agua", "D.Villar", "Novela Negra", 0));

        usuarios.add(new Usuario("11", "Ana", "ana@email.com", "621111111"));
        usuarios.add(new Usuario("22", "David", "david@email.com", "622222222"));
        usuarios.add(new Usuario("33", "Bea", "bea@email.com", "623333333"));
        usuarios.add(new Usuario("44", "Lucas", "lucas@email.com", "624444444"));
        usuarios.add(new Usuario("55", "Carlota", "carlota@email.com", "625555555"));
        usuarios.add(new Usuario("66", "Juan", "juan@email.com", "626666666"));

        LocalDate hoy = LocalDate.now(); //OBTENEMOS LA FECHA DE HOY CON EL MÉTODO now()

        //PRESTAMOS "NORMALES" REALIZADOS HOY Y QUE SE HAN DE DEVOLVER EN 15 DÍAS
        prestamos.add(new Prestamo(libros.get(0), usuarios.get(0), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(1), usuarios.get(0), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(5), usuarios.get(0), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(0), usuarios.get(4), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(0), usuarios.get(1), hoy, hoy.plusDays(15)));
        //PRESTAMOS QUE YA TENIAN QUE HABER SIDO DEVUELTOS PORQUE SU FECHA DE DEVOLUCIÓN ES ANTERIOR A HOY
        prestamos.add(new Prestamo(libros.get(5), usuarios.get(1), hoy.minusDays(17), hoy.minusDays(2)));
        prestamos.add(new Prestamo(libros.get(1), usuarios.get(4), hoy.minusDays(18), hoy.minusDays(3)));
        prestamos.add(new Prestamo(libros.get(2), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(3), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));

        //PRESTAMOS HISTORICOS QUE YA HAN SIDO DEVUELTOS Y POR TANTO ESTÁN EN LA COLECCION prestamosHist
        prestamosHist.add(new Prestamo(libros.get(0), usuarios.get(0), hoy.minusDays(30), hoy.minusDays(15)));
        prestamosHist.add(new Prestamo(libros.get(2), usuarios.get(0), hoy.minusDays(30), hoy.minusDays(15)));
        prestamosHist.add(new Prestamo(libros.get(7), usuarios.get(4), hoy.minusDays(30), hoy.minusDays(15)));
        prestamosHist.add(new Prestamo(libros.get(5), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(15)));
        prestamosHist.add(new Prestamo(libros.get(1), usuarios.get(1), hoy.minusDays(20), hoy.minusDays(5)));
        prestamosHist.add(new Prestamo(libros.get(7), usuarios.get(2), hoy.minusDays(10), hoy));
        prestamosHist.add(new Prestamo(libros.get(6), usuarios.get(3), hoy.minusDays(10), hoy));
    }

    /*public static void cargaDatos() {

        libros.add(new Libro("1-11", "El Hobbit", "JRR Tolkien", "Aventuras", 3));
        libros.add(new Libro("1-22", "El Silmarillon", "JRR Tolkien", "Aventuras", 3));
        libros.add(new Libro("1-33", "El Medico", "N. Gordon", "Aventuras", 4));
        libros.add(new Libro("1-44", "Chaman", "N. Gordon", "Aventuras", 3));
        libros.add(new Libro("1-55", "Momo", "M. Ende", "Aventuras", 2));
        libros.add(new Libro("1-66", "Paraiso inhabitado", "A.M.Matute", "Aventuras", 2));
        libros.add(new Libro("1-77", "Olvidado Rey Gudu", "A.M.Matute", "Aventuras", 0));
        libros.add(new Libro("1-88", "El ultimo barco", "D.Villar", "Novela Negra", 3));
        libros.add(new Libro("1-99", "Ojos de agua", "D.Villar", "Novela Negra", 0));

        usuarios.add(new Usuario("11", "Ana", "ana@email.com", "621111111"));
        usuarios.add(new Usuario("22", "David", "david@email.com", "622222222"));
        usuarios.add(new Usuario("33", "Bea", "bea@email.com", "623333333"));
        usuarios.add(new Usuario("44", "Lucas", "lucas@email.com", "624444444"));
        usuarios.add(new Usuario("55", "Carlota", "carlota@email.com", "625555555"));
        usuarios.add(new Usuario("66", "Juan", "juan@email.com", "626666666"));

        LocalDate hoy = LocalDate.now();
        prestamos.add(new Prestamo(libros.get(0), usuarios.get(0), hoy.minusDays(20), hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(0), usuarios.get(0), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(5), usuarios.get(0), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(5), usuarios.get(0), hoy.minusDays(20), hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(1), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(2), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(3), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(6), usuarios.get(4), hoy, hoy.plusDays(2)));
        prestamos.add(new Prestamo(libros.get(6), usuarios.get(1), hoy, hoy.plusDays(5)));
    }*/
    public static void prorroga() {
        System.out.println("DNI usuario");
        String dni = sc.next();
        System.out.println("ISBN Libro");
        String isbn = sc.next();
        int posPrestamos = buscaPrestamo(dni, isbn);
        if (posPrestamos == -1) {
            System.out.println("No hay ningun Prestamo con esos datos");
        } else {
            prestamos.get(posPrestamos).setFechaDev(prestamos.get(posPrestamos).getFechaDev().plusDays(15));
            System.out.println("Prorroga realizada");
        }
    }

    public static void devoluciones() {
        //<editor-fold defaultstate="collapsed" desc="DEVOLUCION">

        System.out.println("");
        System.out.println("DNI usuario");
        String dni = sc.next();
        System.out.println("ISBN Libro");
        String isbn = sc.next();
        // Buscamos la posición del préstamo en la lista
        int posPrestamos = buscaPrestamo(dni, isbn);
        // Si no existe el préstamo
        if (posPrestamos == -1) {
            System.out.println("No hay nigun prestamos");
        } else {

            // Sumamos 15 días a la fecha de devolución
            prestamos.get(posPrestamos).setFechaDev(LocalDate.now());
            libros.get(buscaLibros(isbn)).setEjemplares(libros.get(buscaLibros(isbn)).getEjemplares() + 1);

            //se agreaga al historial historico 
            prestamosHist.add(prestamos.get(posPrestamos));

            // se remueve del prestamo porque lo agregamos a prestamos historicos donde
            // se guardaran las devoluciones
            prestamos.remove(posPrestamos);
        }
        //</editor-fold>
    }

    public static int buscaDni(String dni) {
        /*
        PARA UN BUSCA DE DNI O CUALQUIER OTRA BUSQUEDA 
        SE REALIZA ESTE METODO USUANDO UN INT Y NO VOID SE DECLRAN LOS STRING 
        EN ESTE CASO ES DNI
         */
        int pos = -1;
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getDni().equals(dni)) {
                pos = i;
                break;
            }
        }
        return pos;
    }

    public static void listadosTodo() {
        //<editor-fold defaultstate="collapsed" desc="TODOS LOS LISTADOS">

        for (Libro l : libros) {
            System.out.println(l.getIsbn() + "-" + l.getTitulo() + "-" + l.getAutor() + "-" + l.getGenero() + "-" + l.getEjemplares());
        }
        for (Usuario u : usuarios) {
            System.out.println(u.getDni() + "-" + u.getNombre() + "-" + u.getEmail() + "-" + u.getTelefono());
        }
        for (Prestamo p : prestamos) {
            System.out.println(p.getUsuarioPrest() + "/" + p.getLibroPrest() + "/" + p.getFechaPrest() + "/" + p.getFechaDev());
        }
    }

    public static void listaLibro() {
        for (Libro l : libros) {
            System.out.println(l.getIsbn() + "-" + l.getTitulo() + "-" + l.getAutor() + "-" + l.getGenero() + "-" + l.getEjemplares());
        }
//</editor-fold>
    }

    public static void listaUsuario() {
        for (Usuario u : usuarios) {
            System.out.println(u.getDni() + "-" + u.getNombre() + "-" + u.getEmail() + "-" + u.getTelefono());
        }
    }

    public static void listaPrestamo() {
        for (Prestamo p : prestamos) {
            System.out.println(p.getUsuarioPrest() + " / " + p.getLibroPrest() + " / " + p.getFechaPrest() + " / " + p.getFechaDev());
        }
    }

    public static int buscaPrestamo(String dni, String isbn) {
        //<editor-fold defaultstate="collapsed" desc="BUSCA PRESTAMO DOBLE">


        /*
        ESTO ES UN BUSCADOR DOBLE NOS 
        EN IF SE CONDICIONA PARA QUE BUSQUE EL DNI DE USUARIO
        ISBN
         */
        int pos = -1;
        for (int i = 0; i < prestamos.size(); i++) {
            if (prestamos.get(i).getUsuarioPrest().getDni().equals(dni) && prestamos.get(i).getLibroPrest().getIsbn().equals(isbn)) {
                pos = i;
                break;
            }
            i++;
        }
        return pos;
        //</editor-fold>
    }

    public static void nuevoPrestamos() {
        //<editor-fold defaultstate="collapsed" desc="Nuevos Prestamos">
        System.out.println("PRESTAMO DE LIBRO");
        System.out.println("DNI de Usuario");
        String dni, isbn;
        int posUsuario, posLibros;
        dni = sc.next();
        posUsuario = buscaDni(dni);
        if (posUsuario == -1) {
            System.out.println("El usuario no exite");
        } else {
            System.out.println("Teclea el isbn del libro que desea llevar");
            isbn = sc.next();
            posLibros = buscaLibros(isbn);
            LocalDate hoy = LocalDate.now();
            prestamos.add(new Prestamo(libros.get(posLibros), usuarios.get(posUsuario), hoy, hoy.plusDays(15)));
            libros.get(posLibros).setEjemplares(libros.get(posLibros).getEjemplares() - 1);
            System.out.println("Prestamos grabado en el arrayList");
            listaPrestamo();
        }
        //</editor-fold>
    }
    // Otra manera de hacerlo es mas efectiva la de arriba

    /*  public static void devolucionPrestamo() {
        //<editor-fold defaultstate="collapsed" desc="DEVOLUCION">

        System.out.println("DEVOLVER LIBRO");
        System.out.println("Teclea un DNI del Usuario aquien se le resto el libro");
        String dni, isbn;
        dni = sc.next();
        int posUsuario, posLibros;

        posUsuario = buscaDni(dni);
        if (posUsuario == -1) {
            System.out.println("El usuario no exite");
        } else {
            System.out.println("Teclea el isbn del libro que se va a devolver");
            isbn = sc.next();
            posLibros = buscaLibros(isbn);
            for (Prestamo p : prestamos) {
                LocalDate hoy = LocalDate.now();
                if (p.getUsuarioPrest().equals(usuarios.get(posUsuario)) && p.getLibroPrest().equals(libros.get(posLibros)) && p.getFechaDev().isAfter(hoy)) {
                    libros.get(posLibros).setEjemplares(libros.get(posLibros).getEjemplares() + 1);
                    listaPrestamo();
                }
            }
   
        }
        //</editor-fold>
    }*/
    public static void modificaUsuario() {
        //<editor-fold defaultstate="collapsed" desc="MODIFICAR USUARIOS">

        System.out.println("\nTeclea el Nombre del usuario");
        String nombre = sc.next();
        int n = buscaUsuario(nombre);
        if (n == -1) {
            System.out.println("El libro no existe");
        } else {
            System.out.println("\nTeclea un dni");
            String dni = sc.next();
            System.out.println("Tecla nombre de Usuario");
            nombre = sc.next();
            System.out.println("Teclea el correo");
            String email = sc.next();
            System.out.println("Teclea el telefono");
            String telefono = sc.next();
            usuarios.get(n).setDni(dni);
            usuarios.get(n).setNombre(nombre);
            usuarios.get(n).setEmail(email);
            usuarios.get(n).setTelefono(telefono);
        }
        //</editor-fold>
    }

    public static int buscaUsuario(String nombre) {
        int pos = -1;
        int i = 0;
        for (Usuario u : usuarios) {
            if (u.getNombre().equalsIgnoreCase(nombre)) {
                pos = i;
                break;
            }
            i++;
        }
        return pos;
    }

    public static void añadeUsuario() {
        System.out.print("\nDNI del nuevo usuario: ");
        String dni = sc.next();
        System.out.print("\nNombre del nuevo usuario: ");
        String nombre = sc.next();
        System.out.print("\nCorreo del nuevo usuario: ");
        String email = sc.next();
        System.out.print("\nTelefono del nuevo usuario: ");
        String telefono = sc.next();
        usuarios.add(new Usuario(dni, nombre, email, telefono));
    }

    public static void borraUsuario() {
        System.out.println("Teclea el nombre de Usuario a borrar");
        String nombre = sc.next();
        int p = buscaUsuario(nombre);
        if (p == -1) {

        } else {
            usuarios.remove(p);
            System.out.println("El usuario a sido borrado");
        }
    }

    public static void añadeLibro() {
        System.out.print("\nISBN del nuevo libro: ");
        String isbn = sc.next();
        System.out.print("\nTITULO del libro: ");
        String titulo = sc.next();
        System.out.print("\nAUTOR del libro: ");
        String autor = sc.next();
        System.out.print("\nGENERO del libro: ");
        String genero = sc.next();
        System.out.print("\nEJEMPLARES del libro: ");
        int ejemplares = sc.nextInt();
        libros.add(new Libro(isbn, titulo, autor, genero, ejemplares));
    }

    public static void modificaLibro() {
        System.out.println("\nTeclea el ISBN del libro a modificar");
        String isbn = sc.next();
        int n = buscaLibros(isbn);
        int i = 0;
        if (n == -1) {
            System.out.println("El libro no existe");
        } else {
            System.out.println("\n\nTeclea los Ejemplares");
            int ejemplares = sc.nextInt();
            libros.get(n).setEjemplares(ejemplares);
        }
    }

    public static void borraLibro() {
        System.out.println("\nTeclea el Titulo del libro que desea borrar");
        String isbn = sc.next();
        int p = buscaLibros(isbn);
        if (p == -1) {
            System.out.println("El titulo no existe");
        } else {
            libros.remove(p);
            System.out.println("El libro a sido borrado");
        }
    }

    /*
    Metodo para buscar un  libro en especifico
     */
    public static int buscaLibros(String isbn) {
        //<editor-fold defaultstate="collapsed" desc="BUSCA ISBN">
        int pos = -1;
        int i = 0;
        for (Libro l : libros) {
            if (l.getIsbn().equalsIgnoreCase(isbn)) {
                pos = i;
                break;
            }
            i++;
        }
        return pos;
        //</editor-fold>
    }

    public static void menuOpciones() {
        //<editor-fold defaultstate="collapsed" desc="MENUS">

        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t\tMENU DE OPCIONES\n");
            System.out.println("\t\t\t\t1 - GESTION DE LIBROS");
            System.out.println("\t\t\t\t2 - GESTION DE USUARIOS");
            System.out.println("\t\t\t\t3 - GETIOND DE PRESTAMO");
            System.out.println("\t\t\t\t4 - LISTADOS");
            System.out.println("\t\t\t\t5 - SALIR");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    gestionLibro();
                    break;
                case 2:
                    gestionUsuarios();
                    break;
                case 3:
                    gestionPrestamo();
                    break;
                case 4:
                    listadosTodo();
                    break;
                default:
                    throw new AssertionError();
            }
        } while (opcion != 5);
        //</editor-fold>
    }

    public static void gestionUsuarios() {
        //<editor-fold defaultstate="collapsed" desc="MENU USUARIOS">

        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t\tMENU DE USUARIO\n");
            System.out.println("\t\t\t\t1 - NUEVO USUARIO");
            System.out.println("\t\t\t\t2 - LISTA DE USUARIO");
            System.out.println("\t\t\t\t3 - MODIFICAR USUARIO");
            System.out.println("\t\t\t\t4 - BORRAR USUARIO");
            System.out.println("\t\t\t\t9 - SALIR");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    añadeUsuario();
                    break;
                case 2:
                    listaUsuario();
                    break;
                case 3:
                    modificaUsuario();
                    break;
                case 4:
                    borraUsuario();
                    break;
                default:
                    throw new AssertionError();
            }
        } while (opcion != 9);
        //</editor-fold>
    }

    public static void gestionLibro() {
        //<editor-fold defaultstate="collapsed" desc="MENU LIBRO">

        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t\tMENU DE LIBROS\n");
            System.out.println("\t\t\t\t1 - NUEVO LIBRO");
            System.out.println("\t\t\t\t2 - LISTA DE LIBRO");
            System.out.println("\t\t\t\t3 - MODIFICAR LIBRO");
            System.out.println("\t\t\t\t4 - BORRAR LIBRO");
            System.out.println("\t\t\t\t9 - SALIR");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    añadeLibro();
                    break;
                case 2:
                    listaLibro();
                    break;
                case 3:
                    modificaLibro();
                    break;
                case 4:
                    borraLibro();
                    break;
                default:
            }
        } while (opcion != 9);
        //</editor-fold>

    }

    public static void gestionPrestamo() {
        //<editor-fold defaultstate="collapsed" desc="MENU PRESTAMO">
        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t\tMENU DE PRESTAMO\n");
            System.out.println("\t\t\t\t1 - NUEVO PRESTAMO");
            System.out.println("\t\t\t\t2 - DEVOLUCION");
            System.out.println("\t\t\t\t3 - LISTA DE PRESTAMO");
            System.out.println("\t\t\t\t4 - BORRAR PRESTAMO");
            System.out.println("\t\t\t\t9 - SALIR");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    nuevoPrestamos();
                    break;
                case 2:
                    devoluciones();
                    break;
                case 3:
                    listaPrestamo();
                    break;
                case 4:
                    //eliminaPrestamo();
                    break;
                default:
            }
        } while (opcion != 9);
        //</editor-fold>
    }
}
