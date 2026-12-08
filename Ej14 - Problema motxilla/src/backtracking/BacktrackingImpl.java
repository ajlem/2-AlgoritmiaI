/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package backtracking;

/**
 *
 * @author antoni
 * @author Jiasheng
 * @author Antoni
 */
public class BacktrackingImpl implements Backtracking {
    
    /**
     * Mètode per resoldre el problema de la motxilla. 
     * 
     * COMPLEJIDAD: O(2^n), donde 'n' es el número de elementos en el problema de la mochila.
     * La razón de que sea exponencial es debido a ser recursivo: knapSackHelper() se llama 
     * para cada elemento en 2 escenarios: 
     *     1- cuando el elemento actual se incluye en la mochila 
     *     2- cuando no se incluye
     * Esto se traduce en un **árbol binario** de llamadas recursivas, donde cada nodo en el árbol 
     * representa el punto donde decidimos si incluir o excluir un elemento. Dado que hay 
     * 2 posibilidades ya dichas para cada elemento, el número total de nodos es 2^n, que a efectos
     * prácticos termina siendo la complejidad promedio.
     * 
     * 1. ESPECIFICACIÓ:
     * @pre  w.length == p.lenght AND w.length > 0 AND cada w[i] > 0 AND cada p[i] > 0
     * @post devuelve la selección más óptima como un conjunto de son valores binarios (0 o 1), 
     * en que bestSelection[i] es 1 si el elemento i está incluido en la solución óptima y 0 si no.
     * Además, el peso total de los elementos solución es menor o igual a W.
     * 
     * 2. ANÀLISIS DE CASOS:
     *  1- Caso Base i == n: todos los nodos han sido viistados. Si la combinación actual 
     *  tiene un valor total más alto que la mejor combinación conocida, se actualiza con la actual.
     * 
     *  2- Caso Recursivo: Para cada elemento, el algoritmo tiene 2 posibilidades:
     *       a) Incluir el elemento si su peso es menor o igual a la capacidad restante
     *       b) Excluir el elemento
     *  Las llamadas recursivas visitan diferentes combinaciones (ramas/nodos) y 
     *  actualizan las selecciones actuales
     * 
     * 3. IMPLEMENTACIÓN: ver código
     * 
     * 4. PROOF: ver comentarios 'inline' (los de doble barra //)
     * 
     * @param W pes màxim de la motxilla, >0
     * @param w conjunt de pesos de cada element, cada w[i] > 0
     * @param p conjunt del profit de cada element, cada p[i] > 0
     * @return selecció més òptima
     */
    @Override
    public int[] knapSack(int W, int[] w, int[] p) {
        int n = w.length;
        int[] currentSelection = new int[n];
        int[] bestSelection = new int[n];
        int[] currentWeightProfit = new int[]{0, 0};
        int[] bestWeightProfit = new int[]{0, 0};

        knapSackHelper(0, W, w, p, n, currentSelection, currentWeightProfit, bestSelection, bestWeightProfit);

        return bestSelection;
    }

    /** Método auxiliar para el problema de la mochila. Recursivo.
     * 
     * @param i Índice del elemento actual
     * @param remainingWeight Peso restante en la mochila
     * @param w conjunt de pesos de cada element, cada w[i] > 0
     * @param p conjunt del profit de cada element, cada p[i] > 0
     * @param n Núm total de elementos disponibles
     * @param currentSelection Array que representa la selección actual (1 incluido, 0 excluido).
     * @param currentWeightProfit Array que contiene {peso, beneficio acumulado}
     * @param bestSelection Array que almacena la mejor selección de elementos encontrada por ahora
     * @param bestWeightProfit Array que almacena la mejor combinación de peso y beneficio de momento
    */
    private void knapSackHelper(int i, int remainingWeight, int[] w, int[] p, int n,int[] currentSelection, int[] currentWeightProfit, int[] bestSelection, int[] bestWeightProfit) {
        // Verificamos si hemos alcanzado el final de la recursión. CAS BASE.
        if (i == n) {
            // Comparamos la solución actual con la mejor conocida
            if (currentWeightProfit[1] > bestWeightProfit[1]) {
                // Actualizamos la mejor solución encontrada
                System.arraycopy(currentSelection, 0, bestSelection, 0, n);
                System.arraycopy(currentWeightProfit, 0, bestWeightProfit, 0, 2);
            }
            return;
        }

        // Verificamos si el elemento actual cabe en la mochila
        if (w[i] <= remainingWeight) {
            // Incluimos el elemento en la selección actual
            currentSelection[i] = 1;
            currentWeightProfit[0] += w[i];
            currentWeightProfit[1] += p[i];

            // Llamada recursiva para incluir el elemento actual. CAS RECURSIU a)
            knapSackHelper(i + 1, remainingWeight - w[i], w, p, n, currentSelection, currentWeightProfit, bestSelection, bestWeightProfit);

            // Excluye el elemento actual de la selección
            currentSelection[i] = 0;
            currentWeightProfit[0] -= w[i];
            currentWeightProfit[1] -= p[i];
        }

        // Llamada recursiva para excluir el elemento actual. CAS RECURSIU b)
        knapSackHelper(i + 1, remainingWeight, w, p, n, currentSelection, currentWeightProfit, bestSelection, bestWeightProfit);
    }
    
    
    
    
    //No se ha hecho paso de recursivo a iterativo ya que lo hemos visto en clase
}
