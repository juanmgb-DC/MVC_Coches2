/**
 * Punto de entrada de la aplicación y coordinador del patrón MVC
 *
 * <p>Instancia View y el Model, carga datos iniciales
 * de prueba en el parking y lanza el menú interactivo.</p>
 *
 * @author Juan Martínez
 * @version 26/05
 *
 */
public class Controller {

    /**
     * Método principal. Crea las capas del MVC, precarga tres coches
     * de ejemplo y entrega el control al menú interactivo de el View
     *
     * @param args argumentos de línea de comandos (no utilizo)
     */
    public static void main(String[] args) {

        View miView = new View();
        Model miModel = new Model();

        // Datos de prueba precargados al arrancar
        miModel.crearCoche("LaFerrari", "SBC 1234");
        miModel.crearCoche("Alpine", "HYU 4567");
        miModel.crearCoche("Aston Martin", "FGH 3333");

        // Lanza el menú
        miView.iniciar(miModel);
    }
}
