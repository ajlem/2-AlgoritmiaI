package ejercicio4;

import java.util.ArrayList;

/**
 * Pila genérica por cursor utilizando ArrayList.
 *
 * @param <E> El tipo de elementos que se almacenan en la pila.
 */
public class PilaCursor<E> implements InterfacePila<E> {

    /**
     * ArrayList que almacena los elementos de la pila.
     */
    private ArrayList<E> elementos;

    /**
     * Constructor que inicializa la pila.
     *
     * @param numElems El número inicial de elementos que se quiere almacenar.
     */
    public PilaCursor(int numElems) {
        elementos = new ArrayList(numElems);
    }
    
    /**
     * Agrega un elemento al top of stack.
     *
     * @param elemento Elemento a añadir.
     */
    @Override
    public void push(E elemento) {
        elementos.add(elemento);
    }

    /**
     * Elimina y devuelve el elemento top of stack.
     *
     * @return El elemento en el top of stack.
     * @throws PilaVacia Si se intenta realizar pop en una pila vacía.
     */
    @Override
    public E pop() throws PilaVacia {
        E e = null;
        e = top();
        elementos.remove(elementos.size()-1);
        return e;
    }
    
    /**
     * Devuelve el elemento top of stack sin eliminarlo.
     *
     * @return El elemento top of stack.
     * @throws PilaVacia Si se intenta realizar top() en una pila vacía.
     */
    @Override
    public E top() throws PilaVacia{
        if(isEmpty()) throw new PilaVacia();
        return elementos.get(elementos.size()-1);
    }
    
    /**
     * Comprueba si la pila está vacía.
     *
     * @return TRUE si la pila está vacía, FALSE si hay elementos.
     */
    public boolean isEmpty(){
        return elementos.isEmpty();
    }

}
