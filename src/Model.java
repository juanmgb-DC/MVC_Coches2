import java.util.ArrayList;

/**
 * Capa de datos de la aplicación
 *
 * <p>Gestiona la colección de coches almacenados en el parking y expone
 * operaciones para crearlos, consultarlos y modificar su estado</p>
 *
 * @author Juan Martínez
 * @version 26/05
 *
 */
public class Model {

    /**
     * Lista que actúa como parking virtual donde se almacenan todos los coches
     */
    ArrayList<Coche> parking = new ArrayList<>();

    /**
     * Crea un nuevo Coche y lo añade al parking.
     *
     * @param modelo    nombre del modelo del coche
     * @param matricula matrícula única del coche
     * @return Coche creado
     */
    public Coche crearCoche(String modelo, String matricula) {
        Coche aux = new Coche(modelo, matricula);
        parking.add(aux);
        return aux;
    }

    /**
     * Busca y devuelve el coche que corresponde a la matrícula indicada
     *
     * @param matricula matrícula del coche a buscar
     * @return el Coche encontrado, o null si no existe
     */
    public Coche getCoche(String matricula) {
        for (Coche e : parking) {
            if (e.matricula.equals(matricula)) {
                return e;
            }
        }
        return null;
    }

    /**
     * Añade litros de gasolina al depósito del coche
     *
     * @param matricula matrícula del coche
     * @param litros    litros a añadir
     * @return litros totales tras repostar
     * @throws NullPointerException si no existe ningún coche con esa matrícula
     */
    public double ponerGasolina(String matricula, double litros) {
        Coche coche = getCoche(matricula);
        coche.gasolina += litros;
        return coche.gasolina;
    }

    /**
     * Devuelve los litros de gasolina actuales del coche
     *
     * @param matricula matrícula del coche
     * @return litros de gasolina actuales
     * @throws NullPointerException si no existe ningún coche con esa matrícula
     */
    public double getGasolina(String matricula) {
        return getCoche(matricula).gasolina;
    }

    /**
     * Calcula el consumo de gasolina según la velocidad del coche
     *
     * <p>A mayor velocidad, mayor consumo de combustible</p>
     *
     * @param velocidad velocidad actual del coche
     * @param metros distancia recorrida
     * @return litros consumidos
     */
    public double calcularConsumo(int velocidad, int metros) {

        double consumo;

        if (velocidad <= 50) {
            consumo = metros * 0.00005;
        } else if (velocidad <= 100) {
            consumo = metros * 0.0001;
        } else {
            consumo = metros * 0.0002;
        }

        return consumo;
    }

    /**
     * Cambia la velocidad actual del coche identificado por su matrícula
     *
     * @param matricula matrícula del coche a modificar
     * @param v         nueva velocidad en km/h
     * @return la velocidad tras la modificación
     * @throws NullPointerException si no existe ningún coche con esa matrícula
     *
     */
    public int cambiarVelocidad(String matricula, Integer v) {
        getCoche(matricula).velocidad = v;
        return getCoche(matricula).velocidad;
    }

    /**
     * Devuelve la velocidad actual del coche identificado por su matrícula
     *
     * @param matricula matrícula del coche a consultar
     * @return velocidad actual en km/h
     * @throws NullPointerException si no existe ningún coche con esa matrícula
     */
    public int getVelocidad(String matricula) {
        return getCoche(matricula).velocidad;
    }

    /**
     * Avanza el coche la distancia indicada en metros, acumulando
     * el recorrido en el contador de kilómetros del coche. Por otro lado resta
     * litros de gasolina según la velocidad y la distancia recorrida
     *
     * <p>La conversión se realiza dividiendo los metros entre 1000
     * Ejemplo: avanzar 500 metros suma 0.5 km al contador</p>
     *
     * @param matricula matrícula del coche que va a avanzar
     * @param metros    distancia a recorrer en metros
     * @return kilómetros totales acumulados tras el avance y gasolina restante
     * @throws NullPointerException si no existe ningún coche con esa matrícula
     */
    public double avanzar(String matricula, int metros) {
        Coche coche = getCoche(matricula);
        coche.kilometros += metros / 1000.0;
        double consumo = calcularConsumo(coche.velocidad, metros);
        coche.gasolina -= consumo;
        if (coche.gasolina < 0) {
            coche.gasolina = 0;
        }
        System.out.printf("Gasolina restante: %.2f litros%n", coche.gasolina);
        return coche.kilometros;
    }

    /**
     * Devuelve los kilómetros totales recorridos por el coche
     *
     * @param matricula matrícula del coche a consultar
     * @return kilómetros totales acumulados
     * @throws NullPointerException si no existe ningún coche con esa matrícula
     */
    public double getKilometros(String matricula) {
        return getCoche(matricula).kilometros;
    }
}