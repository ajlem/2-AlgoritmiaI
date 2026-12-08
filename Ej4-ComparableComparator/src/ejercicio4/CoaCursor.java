/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio4;

import java.util.EmptyStackException;

/**
 * Implementació d'una cua circular mitjançant un array amb increments.
 *
 * @param <E> Tipus d'elements.
 */
public class CoaCursor<E> implements InterfaceCola<E> {
    private static final int INCREMENT = 10;
    private E[] elements;
    private int top;
    private int cua;
    private int longitud;

    /**
     * Constructor que inicialitza una cua buida amb una capacitat inicial de {@value INCREMENT} elements.
     */
    public CoaCursor() {
        elements = (E[]) new Object[INCREMENT];
        top = 0;
        cua = -1;
        longitud = 0;
    }

    /**
     * Afegeix un element a la cua.
     *
     * @param e Element a afegir
     */
    @Override
    public void enqueue(E e) {
        if (longitud == elements.length) {
            // Double the array size if it's full
            augmentarLongitud();
        }
        cua = (cua + 1) % elements.length;
        elements[cua] = e;
        longitud++;
    }

    /**
     * Elimina i retorna l'element més antic de la cua.
     *
     * @return L'element més antic de la cua.
     * @throws EmptyStackException Si la cua està buida.
     */
    @Override
    public E dequeue() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        E e = (E) elements[top];
        elements[top] = null; // Remove the reference to the dequeued element
        top = (top + 1) % elements.length;
        longitud--;
        return e;
    }

    /**
     * Retorna la longitud actual de la cua.
     *
     * @return Longitud de la cua.
     */
    @Override
    public int length() {
        return longitud;
    }

    /**
     * Retorna l'element més antic de la cua, sense eliminar-lo.
     *
     * @return L'element més antic de la cua.
     * @throws EmptyStackException Si la cua està buida.
     */
    @Override
    public E top() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return (E) elements[top];
    }

    /**
     * Comprova si la cua està buida.
     *
     * @return True si la cua està buida o False si no ho està.
     */
    @Override
    public boolean isEmpty() {
        return longitud == 0;
    }

    /**
     * Serveix per augmentar la capacitat de l'array en {@value INCREMENT} elements quan està ple.
     * Crea un array auxiliar amb la nova capacitat i hi copia els elements actuals, després substitueix l'original per aquest auxiliar.
     */
    private void augmentarLongitud() {
        Object[] aux = new Object[elements.length+INCREMENT];
        for (int i = 0; i < longitud; i++) {
            aux[i] = elements[(top + i) % elements.length];
        }
        elements = (E[]) aux;
        top = 0;
        cua = cua - 1;
    }
}
