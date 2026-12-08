package backtracking;

import java.util.ArrayList;

/**
 * Classe implementació Backtracking
 *
 * @author antoni
 * @author JIASHENG y ANTONI
 */
public class BacktrackingImpl implements Backtracking {
    /**
     * Donat un conjunt numèric, trobar tots els subconjunts que sumen M
     * 
     * @param a conjunt númeric. Tots els elements a són >0
     * @param M Resultat suma dels subconjunts. M>=0
     * @return conjunt dels subconjunts que sumen M
     */
    @Override
     // SEMANTIC CHECK:
     //     a.length > 0 garanteix que l'array no estigui buit
     //     ∀i∈a, i>0 assegura que tots els elements de a[] són positius
     //     M >= 0 assegura que la suma 'M' no és negativa
    public ArrayList<ArrayList<Integer>> sumM(int[] a, int M) {
         // SEMANTIC CHECK:
         // * el resultat s'inicialitza com a ArrayList<ArrayList<Integer>> !null
         // * El mètode retorna subconjunts que sumen 'M', complint la postcondition
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        ArrayList<Integer> subsetAct = new ArrayList<>();
        // SEMANTIC CHECK:
        // * currentSubset s'initzialitza com un ArrayList buit
        sumM(a, result, subsetAct, 0, M);
        return result; //CAS FINAL
    }

    /**
     * Mètode recursiu per anar afegint els subconjunbts que sumen M emprant backtracking
     * 
     * ORDRE DE COMPLEXITAT: O(2^n). És exponencial.
     * 
     * 1. ESPECIFICACIÓN:
     * @pre (a.length>0) AND (∀i∈a, i>0) AND M>=0
     * @post (result != null) AND ( Se devuelve un ArrayList<Integer> que 
     * representa todos los subconjuntos posibles del array a[] cuyos elementos 
     * suman al valor 'M') 
     * 
     * 2. ANÁLISIS DE CASOS:
     * - CAS BASE: Quan la suma del subconjunt actual és igual a M
     * 
     * - CAS RECURSIU: Es miren totes les combinacions possibles d'elements de la 
     * matriu a, iterant a partir de 'k'. S'afegeix l'element actual al subconjunt 
     * actual, es crida a la funció de forma recursiva amb el subconjunt actualitzat i
     * s' elimina l'últim element (anant enrere)
     * 
     * - CAS FINAL: s'obté una llista de tots els subconjunts que sumen 'M'.
     * 
     * 3. IMPLEMENTACIÓ: el codi fet
     * 
     * 4. PROOF: alguns comentaris del codi
     * 
     * @param a conjunt númeric. Tots els elements a són >0
     * @param resultat Array resultat
     * @param subconjuntAct Subconjunt actual
     * @param k índex a partir del qual iterar a[]
     * @param M Resultat suma dels subconjunts. M>=0
     */
    private void sumM(int[] a, ArrayList<ArrayList<Integer>> resultat, ArrayList<Integer> subconjuntAct, int k, int M) {
        if (sum(subconjuntAct) == M) { //CAS BASE
            resultat.add(0,new ArrayList<>(subconjuntAct)); //añadimos al índice 0 (inicio) para coincidir con el orden de los tests
        }

        for (int i = k; i < a.length; i++) { //CAS RECURSIU
             // * El bucle itera sobre la matriu a partir de l'índex 'k'
             // * currentSubset s'actualitza afegint l'element actual 'a[i]'
            subconjuntAct.add(a[i]);
            sumM(a, resultat, subconjuntAct, i + 1, M);
            
             // * La CRIDADA recursiva explora totes les combinacions possibles 
             // amb el subconjunt actual actualitzat
             
             // * 'i + 1' assegura que cada element s'utilitza com a màxim 1 vegada en un subconjunt
            
            subconjuntAct.remove(subconjuntAct.size() - 1); // Backtracking
        }
    }

    // Mètode auxiliar per calcular la suma d'elements d'un subconjunt
    private int sum(ArrayList<Integer> subset) {
        int sum = 0;
        for (int num : subset) {
            sum += num;
        }
        return sum;
    }
}
