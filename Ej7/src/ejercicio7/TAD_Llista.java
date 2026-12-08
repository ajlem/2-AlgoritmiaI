package ejercicio7;

/**
 * La interfaz TAD_Llista define un conjunto de operaciones que una estructura 
 * de datos lista debe implementar. Proporciona métodos para agregar elementos, 
 * eliminar elementos, verificar si la lista está vacía y verificar si un 
 * elemento está contenido en la lista.
 *
 * @param <E> Tipo de elementos contenidos en la lista.
 */
public interface TAD_Llista<E> {
    
    /**
     * Añade un elemento a la lista.
     * 
     * PRECONDICIÓN: El elemento debe ser del mismo tipo E aceptado por 
     * la lista en que se va a añadir
     * POSTCONDICIÓN: El elemento "e" está al final de la lista
     *
     * @param e Elemento que se va a añadir a la lista.
     */
    public void add(E e);
    
    /**
     * Elimina todos los elementos de la lista, dejándola vacía.
     * 
     * PRECONDICIÓN: Una lista no nula
     * POSTCONDICIÓN: La lista está vaciada
     */
    public void clear();
    
    /**
     * COmprueba si el elemento existe en la lista.
     * 
     * PRECONDICIÓN: El elemento debe ser del mismo tipo E aceptado por 
     * la lista en que se va a añadir
     * POSTCONDICIÓN: La lista no se modifica y obtenemos un booleano
     * de si el elemento existe o no
     *
     * @param e Elemento que comprobaremos si existe
     * @return true si la lista contiene el elemento, false en caso contrario.
     */
    public boolean contains(E e);
    
    /**
     * Comprueba si la lista está vacía.
     * 
     * PRECONDICIÓN: Una lista no nula
     * POSTCONDICIÓN: Obtenemos un booleano de si está vacía o no
     *
     * @return true si la lista está vacía, false si no.
     */
    public boolean isEmpty();
    
    /**
     * Elimina la primera aparición del elemento por parámetro.
     * 
     * PRECONDICIÓN: El elemento debe ser del mismo tipo E aceptado por 
     * la lista en que se va a añadir
     * POSTCONDICIÓN: Si existe, el primer elemento coincidente se ha quitado
     * de la lista
     *
     * @param e Elemento que se va a quitar de la lista.
     */
    public void remove(E e);
}
