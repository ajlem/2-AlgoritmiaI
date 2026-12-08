package ejercicio7;

import java.util.Arrays;

/**
 * Clase que implementa una lista por cursores.
 *
 * @param <E> Tipo de elementos almacenados en la lista.
 * @author Jiasheng y Antoni
 */
public class LlistaCursors<E> implements TAD_Llista<E> {
    /* NOTA: Precondición y postcondición en javadoc interfície TAD_Llista */
    
    private static final int CAPACITAT_INICIAL = 10;
    private Object[] elements;
    private int tam;
    
    /**
     * Constructor que inicializa una lista vacía.
     */
    public LlistaCursors(){
        this.elements = new Object[CAPACITAT_INICIAL];
        this.tam = 0;
    }
    
    /**
     * Añade un elemento a la lista.
     * Orden complejidad: O(1)
     *
     * @param e Elemento que se va a añadir a la lista.
     */
    @Override
    public void add(E e) {
        if (tam == elements.length) {
            afegirCapacitat();
        }
        elements[tam++] = e;    }

    /**
     * Elimina todos los elementos de la lista, dejándola vacía.
     * Orden complejidad: O(1)
     */
    @Override
    public void clear() {
        tam = 0;
        elements = new Object[CAPACITAT_INICIAL];    }

    /**
     * COmprueba si el elemento existe en la lista.
     * Orden complejidad: O(n)
     *
     * @param e Elemento que comprobaremos si existe
     * @return true si la lista contiene el elemento, false en caso contrario.
     */
    @Override
    public boolean contains(E e) {
        for (int i = 0; i < tam; i++) {
            if (e.equals(elements[i])) {
                return true;
            }
        }
        return false;
    }

    /**
     * Comprueba si la lista está vacía.
     * Orden complejidad: O(1)
     *
     * @return true si la lista está vacía, false si no.
     */
    @Override
    public boolean isEmpty() {
        return tam == 0;
    }

    /**
     * Elimina la primera aparición del elemento por parámetro.
     * Orden complejidad: O(n)
     *
     * @param e Elemento que se va a quitar de la lista.
     */
    @Override
    public void remove(E e) {
        int index = -1;
        for (int i = 0; i < tam; i++) {
            if (e.equals(elements[i])) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            for (int i = index; i < tam - 1; i++) {
                elements[i] = elements[i + 1];
            }
            tam--;
        }
    }
    
    /**
    * Aumenta la capacidad de la lista en su longitud + una constante, y
    * sustituye la lista original "elements" haciendo una copia de todos los
    * elementos de la original a este array ampliado
    */
    private void afegirCapacitat() {
        elements = Arrays.copyOf(elements, elements.length + CAPACITAT_INICIAL); 
    }
    
}
