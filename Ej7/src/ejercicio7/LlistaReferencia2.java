package ejercicio7;

import java.util.LinkedList;

/**
 * Lista por referencias usando el propio LinkedList de Java.
 *
 * @param <E> Tipo de elementos almacenados en la lista.
 * @author Jiasheng y Antoni
 */
public class LlistaReferencia2<E> implements TAD_Llista<E> {
    private LinkedList<E> lista;

    /**
     * Constructor que inicializa una lista vacía.
     */
    public LlistaReferencia2() {
        lista = new LinkedList<>();
    }

    /**
     * Añade un elemento a la lista.
     * Orden complejidad: O(1)
     *
     * @param e Elemento que se va a añadir a la lista.
     */
    @Override
    public void add(E e) {
        lista.add(e);
    }

    /**
     * Elimina todos los elementos de la lista, dejándola vacía.
     * Orden complejidad: O(1)
     */
    @Override
    public void clear() {
        lista.clear();
    }

    /**
     * COmprueba si el elemento existe en la lista
     * Complejidad: O(n)
     *
     * @param e Elemento que comprobaremos si existe
     * @return true si la lista contiene el elemento, false en caso contrario.
     */
    @Override
    public boolean contains(E e) {
        return lista.contains(e);
    }

    /**
     * Comprueba si la lista está vacía.
     * Orden complejidad: O(1)
     *
     * @return true si la lista está vacía, false si no.
     */
    @Override
    public boolean isEmpty() {
        return lista.isEmpty();
    }

    /**
     * Elimina la primera aparición del elemento por parámetro.
     * Complejidad: O(n)
     *
     * @param e Elemento que se va a quitar de la lista.
     */
    @Override
    public void remove(E e) {
        lista.remove(e);
    }
}
