package hanoi;

import java.util.Stack;

/**
 * Implementació algoritme Hanoi
 * Només en la seva versió recursiva, no iterativa
 * 
 * @author antoni
 * @author Jiasheng i Antoni
 */
public class HanoiImpl<E extends Comparable<E>> implements Hanoi<E> {

    private final boolean DEBUG = false; 
    
    /**
     * 1. ESPECIFICACIÓ: 
     * Precondició: h >= 1
     * Postcondició: El stack queda ordenat segons hanoi
     * 
     * 2. ANÀLISI DE CASOS:
     * Si h==1: El disc petit es mou directament d'origen a destí
     * 
     * Si h>1: la torre h-1 es mou de la font a 'b', 
     * el disc més gran es mou d'origen a destí i la torre h-1 es mou 
     * de font a destí
     * 
     * 3. IMPLEMENTACIÓ (codi)
     * 
     * 4. PROOF (comentaris)
     * 
     * COMPLEXITAT: Aquest algoritme té una complexitat O(2^n)
     * En general, comparat amb un arbre binari, Hanoi és menys eficient, els arbres binaris
     * en canvi oscil·len normalment entre complexitats de O(log n) i O(n) segons l'implementació
     * 
     * @param h Altura torre
     * @param a Stack d'origen (torre a)
     * @param b Stack auxiliar (torre b)
     * @param c Stack de destí (torre c)
     */
    @Override
    // SYNTACTIC CHECK:
    // El subprograma es crida amb la forma correcta i el nombre de paràmetres 
    // i els seus tipus corresponen a l'especificació.
    public void recursiuHanoi(int h, Stack<E> a, Stack<E> b, Stack<E> c) {
        // SEMANTIC CHECK: es cobreixen tots els estats especificats a la precondició
        if (h == 1) {
            // L'algorisme és correcte per al cas base
            // La crida al subprograma compleix la seva postcondició
            move(a, c);
            if(DEBUG){printStacks(a, b, c);}
        } else if(h>1) {
            recursiuHanoi(h - 1, a, c, b); // Crida recursiva
            move(a, c); // La crida al subprograma compleix la seva postcondició
            if(DEBUG){printStacks(a, b, c);}
            recursiuHanoi(h - 1, b, a, c); // Crida recursiva
        }
    }
    private void move(Stack<E> a, Stack<E> b) { 
        // SYNTACTIC CHECK: el nombre de paràmetres i els seus tipus corresponen a la especificació
        // SEMANTIC CHECK: la crida al subprograma compleix la seva postcondició
        b.push(a.pop());
        // SEMANTIC CHECK: la mida dels paràmetres involucrats a les 
        // crides recursives és menor que aquella proporcionada a la crida al subprograma
    }

    /**
     * Método para imprimir los estados de TODOS los stacks
     */
    public void printStacks(Stack<E> a, Stack<E> b, Stack<E> c) {
        System.out.println("En a: " + mirarStack(a) + "\nEn b: " + mirarStack(b)
                + "\nEn c: " + mirarStack(c) + "\n");
    }
    
    /**
     * Método devuelve una representación de los elementos en la pila.
     */
    public String mirarStack(Stack<E> stack) {
        if (stack.isEmpty()) {
            return "NADA";
        } else {
            StringBuilder result = new StringBuilder();
            for (E item : stack) {
                result.append(item).append(" ");
            }
            return result.toString().trim();
        }
    }

    /**
     * Según enunciado: no hace falta implementarlo
     */
    @Override
    public void iteratiuHanoi(int h, Stack<E> a, Stack<E> b, Stack<E> c) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}