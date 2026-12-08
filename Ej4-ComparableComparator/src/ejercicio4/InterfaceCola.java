/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio4;

/**
 * Interfaz para cola.
 *
 * @param <E> Tipo de elementos
 */
public interface InterfaceCola<E> {

    /**
     * Afegeix un element a la cua.
     *
     * @param e Element a afegir
     */
    public void enqueue(E e);

    /**
     * Elimina i retorna l'element més antic de la cua.
     *
     * @return L'element més antic de la cua.
     */
    public E dequeue();

    /**
     * Retorna l'element més antic de la cua, sense eliminar-lo.
     *
     * @return L'element més antic de la cua.
     */
    public E top();

    /**
     * Comprova si la cua està buida.
     *
     * @return True si la cua està buida o False si no ho està.
     */
    public boolean isEmpty();
    
    /**
     * Retorna la longitud actual de la cua.
     *
     * @return Longitud de la cua.
     */
    public int length();
}
