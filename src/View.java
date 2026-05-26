import java.util.Scanner;

/**
 * Capa de presentación de la aplicación (patrón MVC)
 *
 * <p>Gestiona toda la interacción con el usuario: muestra el menú,
 * recoge las entradas por teclado y presenta los resultados por consola
 * </p>
 *
 * @author Juan Martínez
 * @version 26/05
 *
 */
public class View {

    /** Scanner compartido para leer la entrada del usuario por consola */
    private Scanner sc = new Scanner(System.in);

    // Menú principal

    /**
     * Inicia el bucle principal del menú, manteniéndolo activo hasta que
     * el usuario elige la opción de salir
     *
     * <p>Actúa como punto de entrada de la interfaz de usuario y delega
     * cada acción al Model recibido como parámetro.</p>
     *
     * @param miModel instancia del modelo que gestiona los datos de los coches
     */
    public void iniciar(Model miModel) {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    crearCocheMenu(miModel);
                    break;
                case 2:
                    mostrarVelocidadMenu(miModel);
                    break;
                case 3:
                    avanzarMenu(miModel);
                    break;
                case 4:
                    verKilometrosMenu(miModel);
                    break;
                case 5:
                    ponerGasolinaMenu(miModel);
                    break;
                case 6:
                    System.out.println("Saliendo del programa");
                    break;
                default:
                    System.out.println("Opción no válida");
            }

        } while (opcion != 6);
    }

    /**
     * Imprime por consola las opciones disponibles del menú principal
     */
    public void mostrarMenu() {
        System.out.println("\nMENÚ");
        System.out.println("1. Crear coche");
        System.out.println("2. Ver velocidad de un coche");
        System.out.println("3. Avanzar (metros)");
        System.out.println("4. Ver kilómetros recorridos");
        System.out.println("5. Poner gasolina");
        System.out.println("6. Salir");
    }

    /**
     * Lee y devuelve la opción numérica introducida por el usuario
     *
     * @return entero con la opción elegida
     */
    public int leerOpcion() {
        System.out.print("Elige una opción: ");
        return sc.nextInt();
    }

    // Opción 1: Crear coche

    /**
     * Solicita al usuario el modelo y la matrícula, crea el coche en el
     * Model y confirma la operación por pantalla
     *
     * @param miModel instancia del modelo donde se registrará el nuevo coche
     */
    private void crearCocheMenu(Model miModel) {
        sc.nextLine();

        System.out.print("Introduce el modelo del coche: ");
        String modelo = sc.nextLine();

        System.out.print("Introduce la matrícula del coche: ");
        String matricula = sc.nextLine();

        Coche nuevo = miModel.crearCoche(modelo, matricula);

        if (nuevo != null) {
            System.out.println("Coche '" + modelo + "' con matrícula "
                    + matricula + " creado correctamente.");
        } else {
            System.out.println("Error al crear el coche.");
        }
    }

    // Opción 2: Ver velocidad

    /**
     * Solicita la matrícula al usuario y muestra la velocidad actual
     * del coche correspondiente. Informa si la matrícula no existe
     *
     * @param miModel instancia del modelo de donde se obtiene la velocidad
     */
    private void mostrarVelocidadMenu(Model miModel) {
        sc.nextLine();

        System.out.print("Introduce la matrícula del coche: ");
        String matricula = sc.nextLine();

        Coche coche = miModel.getCoche(matricula);

        if (coche != null) {
            muestraVelocidad(matricula, miModel.getVelocidad(matricula));
        } else {
            System.out.println("No se encontró ningún coche con la matrícula: "
                    + matricula);
        }
    }

    // Opción 3: Avanzar

    /**
     * Solicita la matrícula y los metros a avanzar, delega la operación
     * en Model y muestra los kilómetros totales acumulados mediante
     *
     * <p>Si la matrícula no existe, informa al usuario sin lanzar excepción</p>
     *
     * @param miModel instancia del modelo que actualiza el contador de km
     */
    private void avanzarMenu(Model miModel) {
        sc.nextLine();

        System.out.print("Introduce la matrícula del coche: ");
        String matricula = sc.nextLine();

        Coche coche = miModel.getCoche(matricula);

        if (coche == null) {
            System.out.println("No se encontró ningún coche con la matrícula: "
                    + matricula);
            return;
        }

        System.out.print("Introduce los metros a avanzar: ");
        int metros = sc.nextInt();

        double kmTotales = miModel.avanzar(matricula, metros);
        muestraKilometros(matricula, kmTotales);
    }

    // Opción 4: Ver kilómetros

    /**
     * Solicita la matrícula al usuario y muestra los kilómetros totales
     * recorridos por el coche correspondiente
     *
     * @param miModel instancia del modelo de donde se obtienen los km
     */
    private void verKilometrosMenu(Model miModel) {
        sc.nextLine();

        System.out.print("Introduce la matrícula del coche: ");
        String matricula = sc.nextLine();

        Coche coche = miModel.getCoche(matricula);

        if (coche != null) {
            muestraKilometros(matricula, miModel.getKilometros(matricula));
        } else {
            System.out.println("No se encontró ningún coche con la matrícula: "
                    + matricula);
        }
    }

    // Opción 5: Poner gasolina

    /**
     * Solicita la matrícula y los litros a repostar, delega en
     * ponerGasolina y muestra el total
     *
     * @param miModel instancia del modelo que actualiza la gasolina
     */
    private void ponerGasolinaMenu(Model miModel) {
        sc.nextLine();

        System.out.print("Introduce la matrícula del coche: ");
        String matricula = sc.nextLine();

        Coche coche = miModel.getCoche(matricula);

        if (coche == null) {
            System.out.println("No se encontró ningún coche con la matrícula: "
                    + matricula);
            return;
        }

        System.out.print("Introduce los litros a añadir: ");
        double litros = sc.nextDouble();

        double totalGasolina = miModel.ponerGasolina(matricula, litros);
        System.out.printf("%s: %.2f litros en el depósito%n", matricula, totalGasolina);
    }

    // Métodos de presentación

    /**
     * Muestra por consola la velocidad actual de un coche
     *
     * @param matricula matrícula del coche a mostrar
     * @param v         velocidad en km/h
     * @return {@code true} si la información se mostró correctamente
     */
    public boolean muestraVelocidad(String matricula, Integer v) {
        System.out.println(matricula + ": " + v + " km/h");
        return true;
    }

    /**
     * Muestra por consola los kilómetros totales acumulados de un coche
     *
     * @param matricula  matrícula del coche a mostrar
     * @param kilometros kilómetros totales recorridos
     * @return {@code true} si la información se mostró correctamente
     */
    public boolean muestraKilometros(String matricula, double kilometros) {
        System.out.printf("%s: %.3f km recorridos en total%n", matricula, kilometros);
        return true;
    }
}