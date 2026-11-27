import java.util.Scanner;

public class Main {
    
    private static final String VARIANTE = "D";
    private static final double LIMITE_APROBACION = 14.0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorArchivos gestorArchivos = new GestorArchivos();
        GestionAcademica gestion = new GestionAcademica(LIMITE_APROBACION);

        gestion.setEstudiantes(gestorArchivos.cargarRegistros());

        int opcion = 0;
        do {
            mostrarMenu();
            String entrada = sc.nextLine().trim();

            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    registrarNuevoEstudiante(sc, gestion);
                    break;
                case 2:
                    gestion.listarEstudiantes();
                    break;
                case 3:
                    buscarEstudiante(sc, gestion);
                    break;
                case 4:
                    gestion.generarReporteAcademico();
                    break;
                case 5:
                    gestorArchivos.guardarRegistros(gestion.getEstudiantes());
                    break;
                case 6:
                    System.out.println("Guardando registros antes de salir...");
                    gestorArchivos.guardarRegistros(gestion.getEstudiantes());
                    System.out.println("Saliendo del sistema AulaLogic. Hasta pronto.");
                    break;
                default:
                    System.out.println("Opcion invalida. Por favor ingrese un numero entre 1 y 6.");
            }
        } while (opcion != 6);

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n===================");
        System.out.println("SISTEMA AULALOGIC (Variante " + VARIANTE + " - Min: " + LIMITE_APROBACION + ")");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Listar estudiantes");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Generar reporte academico");
        System.out.println("5. Guardar registros");
        System.out.println("6. Salir");
        System.out.println("===================");
        System.out.print("Seleccione una opcion: ");
    }

    private static void registrarNuevoEstudiante(Scanner sc, GestionAcademica gestion) {
        System.out.println("\n--- REGISTRO DE ESTUDIANTE ---");
        String codigo;
        while (true) {
            System.out.print("Ingrese codigo del estudiante: ");
            codigo = sc.nextLine().trim();
            if (codigo.isEmpty() || codigo.contains(";")) {
                System.out.println("Error: El codigo no puede estar vacio ni contener punto y coma (;).");
            } else if (gestion.existeCodigo(codigo)) {
                System.out.println("Error: Ya existe un estudiante registrado con el codigo " + codigo + ".");
            } else {
                break;
            }
        }

        String nombre;
        while (true) {
            System.out.print("Ingrese nombre completo: ");
            nombre = sc.nextLine().trim();
            if (nombre.isEmpty() || nombre.contains(";")) {
                System.out.println("Error: El nombre no puede estar vacio ni contener punto y coma (;).");
            } else {
                break;
            }
        }

        int[] notas = new int[3];
        for (int i = 0; i < 3; i++) {
            notas[i] = leerNotaValida(sc, i + 1);
        }

        Estudiante est = new Estudiante(codigo, nombre, notas);
        gestion.registrarEstudiante(est);
        System.out.println("Estudiante registrado con exito.");
    }

    private static int leerNotaValida(Scanner sc, int numNota) {
        int nota;
        while (true) {
            System.out.print("Ingrese Calificacion " + numNota + " (0 - 20): ");
            String input = sc.nextLine().trim();
            try {
                nota = Integer.parseInt(input);
                if (nota >= 0 && nota <= 20) {
                    return nota;
                } else {
                    System.out.println("Error: La calificacion debe estar entre 0 y 20.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un numero entero valido.");
            }
        }
    }

    private static void buscarEstudiante(Scanner sc, GestionAcademica gestion) {
        System.out.print("\nIngrese el codigo del estudiante a buscar: ");
        String codigo = sc.nextLine().trim();
        Estudiante e = gestion.buscarPorCodigo(codigo);

        if (e == null) {
            System.out.println("No se encontro ningun estudiante con el codigo: " + codigo);
        } else {
            int[] n = e.getNotas();
            System.out.println("\n--- DATOS DEL ESTUDIANTE ---");
            System.out.println("Codigo       : " + e.getCodigo());
            System.out.println("Nombre       : " + e.getNombre());
            System.out.println("Calificacion 1: " + n[0]);
            System.out.println("Calificacion 2: " + n[1]);
            System.out.println("Calificacion 3: " + n[2]);
            System.out.printf("Promedio     : %.2f%n", e.calcularPromedio());
            System.out.println("Nota maxima  : " + e.obtenerNotaMaxima());
            System.out.println("Nota minima  : " + e.obtenerNotaMinima());
            System.out.println("Estado       : " + e.obtenerEstado(gestion.getLimiteAprobacion()));
        }
    }
}
