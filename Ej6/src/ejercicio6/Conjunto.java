package ejercicio6;

import java.util.ArrayList;
import java.util.Random;

/**
 * Esta clase representa una colección genérica de elementos comparables entre sí mediante compareTo()
 * 
 * @author Jiasheng Liu y Antoni Jaume
 * @param <E> Tipo genérico que debe ser Comparable para permitir la ordenación de elementos.
 */
public class Conjunto<E extends Comparable<E>> {

    private ArrayList<E> elementos;
    private Random random;

    /**
     * Constructor que inicializa un conjunto vacío.
     */
    public Conjunto() {
        this.elementos = new ArrayList<>();
    }
    
    /**
     * Crea un conjunto aleatorio de elementos de un tipo específico (Integer o String).
     *
     * @param tipoElemento Clase del tipo de elementos a generar (Integer.class o String.class).
     * @param numElems     Número de elementos a generar.
     */
    public void crearConjuntoAleatorio(Class tipoElemento,int numElems){ 
        random = new Random();
        for (int i = 0; i < numElems; i++) {
            if (tipoElemento == Integer.class) {
                int numeroAleatorio = random.nextInt(0, numElems + 1);
                elementos.add((E) Integer.valueOf(numeroAleatorio));
            }
            if (tipoElemento == String.class) {
                elementos.add((E) generarCadena());
            }
        }
        sortElems();
    }
    
    /**
     * Ordena los elementos del conjunto de manera ascendente (según su compareTo)
     */
    public void sortElems(){
        elementos.sort(null); 
    }
    
    /**
     * Agrega un elemento al conjunto.
     *
     * @param e Elemento a agregar.
     */
    public void add(E e){
        elementos.add(e);
    }
    
    /**
     * Agrega un elemento en una posición específica del conjunto.
     *
     * @param index Índice en el que se agregará el elemento.
     * @param e     Elemento a agregar.
     */
    public void add(int index,E e){
        elementos.add(index,e);
    }
    
    /**
     * Elimina un elemento del conjunto 
     * (el primero de la lista que coincida)
     *
     * @param e Elemento a eliminar.
     */
    public void remove(E e){
        elementos.remove(e);
    }
    
    /**
     * Elimina un elemento del conjunto en una posición específica.
     *
     * @param index Índice del elemento a eliminar.
     */
    public void remove(int index){
        elementos.remove(index);
    }

    /**
     * Obtiene un elemento del conjunto en una posición específica.
     *
     * @param index Índice del elemento a obtener.
     * @return Elemento en la posición indicada.
     */
    public E getElem(int index) {
        return elementos.get(index);
    }
    
    /**
     * Obtiene una lista de elementos del conjunto.
     *
     * @return Lista de elementos del conjunto.
     */
    public ArrayList<E> getElementos() {
        return elementos;
    }
    
    /**
     * Obtiene el tamaño del conjunto, es decir, la cantidad de elementos contenidos.
     *
     * @return Tamaño del conjunto.
     */
    public int tam(){
        return elementos.size();
    }

    /**
     * Establece la lista de elementos del conjunto.
     *
     * @param elementos Nueva lista de elementos.
     */
    public void setElementos(ArrayList<E> elementos) {
        this.elementos = elementos;
    }

    /**
     * Devuelve una representación en String del conjunto.
     *
     * @return String que representa el conjunto.
     */
    @Override
    public String toString() {
        return "Conjunto{" + "elementos=" + elementos + '}';
    }
    
    /**
     * Realiza una búsqueda dicotómica (binarySearch) en el conjunto ordenado para encontrar un elemento dado.
     * 
     * Pre-condición: El conjunto no es nulo y está ordenado.
     * 
     * Post-condición: 
     * Devuelve -1 si no se encuentra el elemento. 
     * Devuelve el número que representa la posición del elemento en caso de encontrarlo. 
     * El elemento de entrada no se modifica.
     * 
     * @param buscado Elemento a buscar en el conjunto.
     * @return Posición del elemento encontrado o -1 si no se encuentra.
     */
    public int cercaDicotomica(E buscado){
        int i = 0;
        int f = elementos.size() - 1;
        while (i <= f) {
            int m = (i + f) / 2;
            int comparacion = elementos.get(m).compareTo(buscado);

            if (comparacion == 0) {
                return m; // Encontrado
            } else if (comparacion > 0) {
                f = m - 1; // Buscar en la mitad izquierda
            } else {
                i = m + 1; // Buscar en la mitad derecha
            }
        }
        return -1; // No encontrado
    }

    /**
     * Genera una cadena aleatoria de carácteres en minúscula.
     *
     * @return Cadena aleatoria generada (String).
     */
    private String generarCadena() {
        int longitud = random.nextInt(1, 7);
        char[] s = new char[longitud];
        for (int i = 0; i < longitud; i++) {
            s[i] = (char) (random.nextInt(0, 26) + 'a');
        }
        return String.valueOf(s);
    }



}
