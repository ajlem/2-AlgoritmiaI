/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio4;

/**
 * Clase Nodo.
 *
 * @param <E> Tipo de elementos a poner en el nodo
 */
public class Nodo<E> {

    /**
     * El valor almacenado en el nodo.
     */
    private E valor;
    /**
     * El siguiente nodo
     */
    private Nodo nextNodo;

    /**
     * Constructor que crea un nuevo nodo con cierto valor
     *
     * @param valor Valor que se pondrá
     */
    public Nodo(E valor) {
        this.valor = valor;
        nextNodo = null;
    }

    /**
     * Obtiene el valor del nodo.
     *
     * @return valor almacenado en el nodo
     */
    public E getValor() {
        return valor;
    }

    /**
     * Pone un valor en el nodo
     *
     * @param valor El nvalor que pondremos.
     */
    public void setValor(E valor) {
        this.valor = valor;
    }

    /**
     * Obtiene el siguiente nodo
     *
     * @return Siguiente nodo
     */
    public Nodo getNextNodo() {
        return nextNodo;
    }

    /**
     * Inserta el siguiente nodo.
     *
     * @param nextNodo Siguiente nodo
     */
    public void setNextNodo(Nodo nextNodo) {
        this.nextNodo = nextNodo;
    }
}
