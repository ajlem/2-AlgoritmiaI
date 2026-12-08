/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio4;

import java.util.EmptyStackException;

/**
 * Implementació d'una cua circular mitjançant nodes.
 *
 * @param <E> Tipus d'elements.
 */
public class CoaPunter<E> implements InterfaceCola<E> {
    private class Node {
        E element;
        Node seguent;
    }
    
    private Node top;
    private Node cua;
    private int longitud;
    
    /**
     * Constructor que inicialitza una cua buida amb 0 elements.
     */
    public CoaPunter(){
        top = null;
        cua = null;
        longitud =0;
    }

    /**
     * Afegeix un element a la cua.
     *
     * @param e Element a afegir
     */
    @Override
    public void enqueue(E e) {
        Node aux = new Node();
        aux.element = e;
        aux.seguent = null;
        if (isEmpty()) {
            top = aux;
            top = aux;
        } else {
            cua.seguent = aux;
            cua = aux;
        }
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
        E e = top.element;
        top = top.seguent;
        if (top == null) {
            cua = null; // Queue is empty
        }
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
        return top.element;
    }

    /**
     * Comprova si la cua està buida.
     *
     * @return True si la cua està buida o False si no ho està.
     */
    @Override
    public boolean isEmpty() {
        return longitud==0;
    }

}
