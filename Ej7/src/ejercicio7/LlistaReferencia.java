package ejercicio7;

/**
 * Clase que implementa una lista por referencia.
 *
 * @param <E> Tipo de elementos almacenados en la lista.
 * @author Jiasheng y Antoni
 */
public class LlistaReferencia<E> implements TAD_Llista<E> {
    /* NOTA: Precondición y postcondición en javadoc interfície TAD_Llista */
    
    /**
    * Clase interna que representa un nodo en una lista por referencias.
    * Cada nodo contiene un elemento de datos de tipo genérico, un índice y 
    * una referencia al siguiente nodo en la lista.
    *
    * @param <E> El tipo de datos del elemento contenido en el nodo.
    */
    private class Node<E> {
        E dada;
        int index;
        Node<E> next;

        /**
        * Constructor para crear un nuevo nodo con cierto dado e índice
        *
        * @param data  Dato a guardar en el nodo
        * @param index Índice de este nodo
        */
        public Node(E dada, int index) {
            this.dada = dada;
            this.index = index;
            this.next = null;
        }
    }
    
  /* --------------------------------------------- */   
    
    private Node<E> cap;
    private Node<E> cua;
    
    /**
     * Constructor que inicializa una lista vacía.
     */
    public LlistaReferencia(){
        cap = null;
        cua = null;
    }
    
    /**
     * Añade un elemento a la lista.
     * Orden complejidad: O(1)
     *
     * @param e Elemento que se va a añadir a la lista.
     */
    @Override
    public void add(E e) {
        Node<E> temp = new Node<>(e, cua == null ? 0 : cua.index + 1); //indice condicional

        if (cap == null) {
            cap = temp;
            cua = temp;
        } else {
            cua.next = temp;
            cua = temp;
        }
    }

    /**
     * Elimina todos los elementos de la lista, dejándola vacía.
     * Orden complejidad: O(1)
     */
    @Override
    public void clear() {
        cap = null;
    }

    /**
     * COmprueba si el elemento existe en la lista.
     * Orden complejidad: O(n)
     *
     * @param e Elemento que comprobaremos si existe
     * @return true si la lista contiene el elemento, false en caso contrario.
     */
    @Override
    public boolean contains(E e) {
        Node<E> actual = cap;
        while (actual != null) {
            if (actual.dada.equals(e)) {
                return true;
            }
            actual = actual.next;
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
        return cap == null;
    }

    /**
     * Elimina la primera aparición del elemento por parámetro.
     * Orden complejidad: O(n)
     *
     * @param e Elemento que se va a quitar de la lista.
     */
    @Override
    public void remove(E e) {
        Node<E> actual = cap;
        Node<E> prev = null;

        while (actual != null) {
            if (actual.dada.equals(e)) {
                if (prev == null) {
                    cap = actual.next;
                } else {
                    prev.next = actual.next;
                }
                actual = null; // Mark the node for garbage collection
            } else {
                prev = actual;
                actual = actual.next;
            }
        }
    }
    
    /*@Override
    public String toString() {
        String str = "";
        Node<E> actual = cap;
        while (actual != null) {
            str = str+actual.dada;
            if (actual.next != null) {
                str = str+" ; ";
            }
            actual = actual.next;
        }
        return "[" + str + "]";
    }*/
    
}
