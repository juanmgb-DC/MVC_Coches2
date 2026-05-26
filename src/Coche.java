/**
 * Representa un coche con matrícula, modelo, velocidad y kilómetros recorridos
 *
 * <p>Esta clase actúa como entidad de datos dentro del patrón MVC
 * Es instanciada y gestionada por el Model </p>
 *
 * @author Juan Martínez
 * @version 26/05
 */
public class Coche {

    /** Matrícula única que identifica al coche */
    String matricula;

    /** Modelo o nombre comercial del coche */
    String modelo;

    /** Velocidad actual del coche en km/h */
    Integer velocidad;

    /**
     * Kilómetros totales recorridos por el coche
     * Se incrementa cada vez que se llama
     */
    double kilometros;

    /**
     * Litros de gasolina actuales del coche.
     * Se incrementa cada vez que se llama a ponerGasolina
     */

    double gasolina;

    /**
     * Construye un nuevo Coche con velocidad 0 y kilómetros 0
     *
     * @param modelo    nombre del modelo del coche
     * @param matricula matrícula única del coche
     */
    public Coche(String modelo, String matricula) {
        this.modelo = modelo;
        this.matricula = matricula;
        this.velocidad = 0;
        this.kilometros = 0.0;
        this.gasolina = 0.0;
    }
}