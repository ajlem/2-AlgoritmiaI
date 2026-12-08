/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 * 2.-TAD Pila i Coa: heu d'implementar amb punters i amb cursos, i de forma genèrica, 
 * aquests TAD amb java. Per a la Pila i la Coa heu de definir una Interfície.
 * Si no sabeu quina especificació utilitzar podeu usar la de l'API de Java. Heu de documentar el codi amb JavaDoc.
 */
package ejercicio4;

/**
 * Interfaz para pila genérica.
 *
 * @param <E> El tipo de elementos que se pondrán en la pila.
 */
public interface InterfacePila<E> {

    /**
     * Elimina y devuelve el elemento top of stack.
     *
     * @return El elemento en el top of stack.
     * @throws PilaVacia Si se intenta realizar pop en una pila vacía.
     */
    public E pop() throws PilaVacia;

    /**
     * Agrega un elemento al top of stack.
     *
     * @param elemento Elemento a añadir.
     */
    public void push(E elemento);

    /**
     * Devuelve el elemento top of stack sin eliminarlo.
     *
     * @return El elemento top of stack.
     * @throws PilaVacia Si se intenta realizar top() en una pila vacía.
     */
    public E top() throws PilaVacia;
    
    /**
     * Comprueba si la pila está vacía.
     *
     * @return TRUE si la pila está vacía, FALSE si hay elementos.
     */
    public boolean isEmpty();

    /**
     * Una excepción personalizada que se lanza cuando se intenta realizar una operación en una pila vacía.
     */
    public static class PilaVacia extends Exception { //Solo hay de pila vacia porque con pila puntero y cursor no hay problema de pila llena. 
        public PilaVacia() {
            super("Pila vacía");
        }
    }
}
