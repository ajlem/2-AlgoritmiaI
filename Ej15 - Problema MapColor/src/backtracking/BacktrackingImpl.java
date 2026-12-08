/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package backtracking;

import java.util.Arrays;
import java.util.Stack;


public class BacktrackingImpl implements Backtracking {
    
    private final boolean DEBUG_ENABLE = false;

    
        
        /**
        * Donat un map, indica si és pot colorejar amb un màxim de nColors de forma 
    que les regions veïnades del mapa, no comparteixin nColors.
        * @param map mapa, on per cada regió es llisten les regions veïnades
        * @param nColors número màxim de colors a utilitzar
        * @return indica si es pot colorejar amb el nColors o no
        * 
        * COMPLEXITAT: O(nColors^nRegions) <==> O(nColors^map.length)
        * Relació amb arbre binari: Tanto los árboles binarios como el algoritmo de la coloración
        * del mapa se basan esencialmente en nodos y grafos, de manera que son estructuras parecidas
        * a efectos prácticos. Sin embargo, al usar arrays 2D, es como tener varios grafos
        * interrelacionados, a diferencia de un árbol binairo que tiene solo un grafo con nodos.
        * Por ello, un árbol binario simple tiene una complejidad menor, típicamente O(n)
        * donde n es el numero de nodos. Aquí, en cambio, tenemos que considerar que tenemos
        * varios grafos con varios nodos, cosa que afecta a la complejidad final que en este caso 
        * se vuelve exponencial
        * 
        * 
        * @pre PRECONDICIONS:
        * - map es una matriz 2D no nula que representa las regiones y los vecinos de cada región
        * - nColors es un entero positivo que representa el número de colores
        * - colorAssignment.length == número de regiones en el mapa.
        * 
        * @post POSTCONDITIONS:
        * - Devuelve un bool que indica si se encontró una asignación de colores válida
        * - Si true, el array colorAssignment contiene una asignación de colores válida para cada región
        * 
        * ANÀLISIS DE CASOS:
        * 1. Caso Base: Si la región actual es la última y se encuentra una asignación
        * de colores válida, devuelve verdadero.
        * 2. Caso Recursivo: Se llama a sí mismo con la siguiente región si la asignación
        * de colores actual es válida.
        */
    public boolean mapColor(int map[][], int nColors) {
        int[] colorAssignment = new int[map.length];
        return mapColorHelper(map, nColors, colorAssignment, 0);
    }


    private boolean mapColorHelper(int[][] map, int colors, int[] colorAssignment, int region) {
        // Caso Base
        colorAssignment[region] = -1;
        while (colorAssignment[region] < colors - 1) {
            colorAssignment[region]++;
            // Caso Recursivo
            if (isValid(map, colorAssignment, region)) {
                if (region == colorAssignment.length - 1) {
                    if(DEBUG_ENABLE){display(colorAssignment);}
                    return true;
                } else if (mapColorHelper(map, colors, colorAssignment, region + 1)) {
                    return true;
                }
            }
        }

        
        // Backtracking:
        // Si no se encuentra una asignación de colores válida, restablece la asignación
        // de colores para la región actual
        colorAssignment[region] = -1;
        return false;
    }

    private boolean isValid(int[][] map, int[] colorAssignment, int region) {
        for (int i = 0; i < map[region].length; i++) {
            if (colorAssignment[region] == colorAssignment[map[region][i]]) {
                return false;
            }
        }
        return true;
    }

    private void display(int[] colorAssignment) {
        System.out.println(Arrays.toString(colorAssignment));
    }
    
    
    
    /*  ------------------------------------
        ------ IMPLEMENTACIÓ ITERATIU ------
        ------------------------------------
    */
    
    public boolean iteratiu(int map[][], int nColors) {
        int[] colorAssignment = new int[map.length];
        Stack<Integer> stack = new Stack<>(); //Usamos Stack
        stack.push(0); // Empexzamos en la primera región

        while (!stack.isEmpty()) {
            int region = stack.pop();

            while (colorAssignment[region] < nColors) {
                colorAssignment[region]++;

                if (isValid(map, colorAssignment, region)) {
                    if (region == colorAssignment.length - 1) {
                        if(DEBUG_ENABLE){display(colorAssignment);}
                        return true;
                    } else {
                        stack.push(region + 1);
                        region++;
                        colorAssignment[region] = 0; // Reset color para la siguiente región
                    }
                }
            }

            colorAssignment[region] = 0; // Reset del color para esta region
        }

        return false;
    }
    

}
