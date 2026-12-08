package ejercicio4;

/**
 * Una implementación de una pila genérica utilizando una estructura de lista enlazada
 * representada por nodos.
 *
 * @param <E> El tipo de elementos que se almacenan en la pila.
 */
public class PilaPuntero<E> implements InterfacePila<E> {

    /**
     * El nodo top of stack.
     */
    private Nodo<E> top;

    /**
     * Constructor que inicializa la pila sin nada (null).
     */
    public PilaPuntero() {
        top = null;
    }

    /**
     * Elimina y devuelve el elemento top of stack.
     *
     * @return El elemento en el top of stack.
     * @throws PilaVacia Si se intenta realizar pop en una pila vacía.
     */
    @Override
    public E pop() throws PilaVacia {
        E valor = null;
        if (isEmpty()) { //Exception de pila vacia
            throw new PilaVacia();
        } else { //Si la pila no es vacia entonces se devuelve el valor del elemento de la cima. 
            valor = top.getValor();
            top = top.getNextNodo(); //Y el nodo anterior de la cima se convierte en la nueva cima. 
        }
        return valor;
    }

    /**
     * Agrega un elemento al top of stack.
     *
     * @param elemento Elemento a añadir.
     */
    @Override
    public void push(E elemento) {
        if (isEmpty()) {
            top = new Nodo(elemento);
        } else {
            Nodo aux = new Nodo(elemento);
            aux.setNextNodo(top);
            top = aux;
        }
    }

    /**
     * Devuelve el elemento top of stack sin eliminarlo.
     *
     * @return El elemento top of stack.
     * @throws PilaVacia Si se intenta realizar top() en una pila vacía.
     */
    @Override
    public E top() throws PilaVacia {
        if (isEmpty()) {
            throw new PilaVacia();
        }
        E valor = top.getValor();
        return valor;
    }
    
    /**
     * Comprueba si la pila está vacía.
     *
     * @return TRUE si la pila está vacía, FALSE si hay elementos.
     */
    public boolean isEmpty(){
        return top == null;
    }

}
