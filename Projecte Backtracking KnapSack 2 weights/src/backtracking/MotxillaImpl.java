/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backtracking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Implementación de la mochila con dos pesos cada elemento, y dos pesos máximos
 * en la mochila como tal
 * 
 * @author Jiasheng Liu y Antoni Jaume
 */
public class MotxillaImpl implements Motxilla{
    
    private final boolean DEBUG = false; //Per activar la funció de debugging
    
    /**
     * Resol la variant de la motxilla de l'enunciat de forma recursiva
     * @param a conjunt d'elements
     * @param W1 >= 0, límit per al weight1
     * @param W2 >= 0, límit per al weight2
     * @return conjunt de forma que cada pes sigui inferior o 
     * igual a un límit determinat i el profit sigui el més gran possible
     * 
     * 
     * COMPLEXITAT: O(2^n), donde n es el número de elementos en la mochila
     * Alternativamente, O(2^a.length)
     * Por qué?
     * 1. En cada llamada recursiva, se consideran 2 opciones para el elemento: incluir/excluir
     * 2. Por cada llamada recursiva, se hacen llamadas recursivas al elemento
     * previo, con weights/pesos actualizados
     * 3- Esto crea un árbol binario de llamadas recursivas, en total llegando a 
     * 2^n o 2^a.length veces.
     */
    @Override 
    public ElementMotxilla[] recursiu(ElementMotxilla a[], double W1, double W2) {
        if(DEBUG){ //DEBUGGING
            System.out.println("DEBUG RECURSIU");
            ElementMotxilla[] tests = recursiveHelper(a, a.length - 1, W1, W2);
            System.out.println("to print "+tests.length);
            printElements(tests);
            System.out.println("printed "+tests.length);
            return tests;
        }
        
        return recursiveHelper(a, a.length - 1, W1, W2); //Inicio recursión
    }
    
    /**
    * Funció auxiliar/helper per aquesta implementació del problema de la motxilla
    *
    * @param a conjunt d'elements
    * @param W1 >= 0, límit per al weight1
    * @param W2 >= 0, límit per al weight2
    * @param i Índex per a la recursivitat
    * @return conjunt d'elements ElementMotxilla
    */
    private ElementMotxilla[] recursiveHelper(ElementMotxilla a[], int i, double W1, double W2) {
        if (i < 0 || W1 < 0 || W2 < 0) { //PODA
            return new ElementMotxilla[0]; //La poda retorna una motxilla buida
        }

        ElementMotxilla element = a[i]; //Element actual

        // Camí 1: Excloure l'element actual i continuar amb la crida recursiva
        ElementMotxilla[] excloure = recursiveHelper(a, i - 1, W1, W2); //BACKTRACKING

        // Camí 2: Incloure l'element actual (si no excedeix els limits de pesos) 
        // i continuar amb la recursivitat
        ElementMotxilla[] incloure = new ElementMotxilla[0];
        if (element.getWeigth1() <= W1 && element.getWeigth2() <= W2) {
            incloure = recursiveHelper(a, i - 1, W1 - element.getWeigth1(), W2 - element.getWeigth2()); //BACKTRACKING
            // Afegir l'element actual a la motxilla
            ElementMotxilla[] temp = new ElementMotxilla[incloure.length + 1];
            System.arraycopy(incloure, 0, temp, 0, incloure.length);
            temp[incloure.length] = element;
            incloure = temp;
        }

        // Comparar els profits i decidir quina solució és millor
        if (ElementMotxilla.profit(incloure) > ElementMotxilla.profit(excloure)) {
            return incloure; //És millor la solució que inclou aquest element
        } else {
            return excloure; //És millor la solució que NO inclou (exclou) l'element
        }
    }
    
    
    /**
     * Resol la variant de la motxilla de l'enunciat de forma iterativa
     * 
     * @param a conjunt d'elements
     * @param W1 >= 0, límit per al weight1
     * @param W2 >= 0, límit per al weight2
     * @return conjunt de forma que cada pes sigui inferior o 
     * igual a un límit determinat i el profit sigui el més gran possible
     * 
     * ORDRE DE COMPLEXITAT: O(a.length)*O(W1)*O(W2) ==> O(W1*W2*a.length)
     * Per què? Per l'ús dels fors un darrera l'altre, i per propietats de 
     * l'ordre de complexitat
     */
    @Override
    public ElementMotxilla[] iteratiu(ElementMotxilla a[], double W1, double W2) {
        double[][][] res_intermedios = new double[a.length + 1][(int) W1 + 1][(int) W2 + 1]; //Formato matriz 3D

        for (int i = 0; i <= a.length; i++) { //Bucle 1: de 0 a a.length
            for (int w1 = 0; w1 <= W1; w1++) { //Bucle 2: mientras w1<=W1
                for (int w2 = 0; w2 <= W2; w2++) { //Bucle 3: mientras w2<=W2
                    if (i == 0 || w1 == 0 || w2 == 0) { //Prune
                        res_intermedios[i][w1][w2] = 0;
                    } else {
                        ElementMotxilla element = a[i - 1];
                        // Es pot afegir l'element a la motxilla?
                        if (element.getWeigth1() <= w1 && element.getWeigth2() <= w2) {
                            // Math.max per decidir quin incloure
                            res_intermedios[i][w1][w2] = 
                                    Math.max(
                                        res_intermedios[i - 1][w1 - (int)element.getWeigth1()][w2 - (int)element.getWeigth2()] + element.getProfit() ,
                                        res_intermedios[i - 1][w1][w2]
                                    );
                        } else { // Si no podem afegirlo, tornam enrere (element equivalent en fila i-1)
                            res_intermedios[i][w1][w2] = res_intermedios[i - 1][w1][w2];
                        }
                    }
                }
            }
        }

        //Construir resultat final de profits maximizats
        List<ElementMotxilla> resultado = new ArrayList<>();
        int i = a.length;
        while (i > 0 && W1 > 0 && W2 > 0) {
            ElementMotxilla element = a[i - 1];
            if (res_intermedios[i][(int)W1][(int)W2] != res_intermedios[i - 1][(int)W1][(int)W2]) {
                resultado.add(element);
                W1 -= element.getWeigth1();
                W2 -= element.getWeigth2();
            }
            i--;
        }

        // Los elementos se añaden al revés, así que antes del return invertimos
        Collections.reverse(resultado);
        ElementMotxilla[] resultadoArray = resultado.toArray(new ElementMotxilla[0]);

        if(DEBUG){ //DEBUGGING
            System.out.println("DEBUG ITERATIU");
            System.out.println("to print "+resultadoArray.length);
            printElements(resultadoArray);
            System.out.println("printed "+resultadoArray.length);
            return resultadoArray;
        }
        
        return resultadoArray;
    }
    
    
    
    /**
     * PARA DEBUGGING: Imprime los elementos de la mochila.
     * 
     * ** SE HA AÑADIDO UN MÉTODO toString() EN ElementMotxilla
     *
     * @param elements Array de elementos de tipo ElementMotxilla
     */
    public static void printElements(ElementMotxilla[] elements) { //PARA  TESTING
        for (ElementMotxilla element : elements) {
            System.out.println(element.toString());
        }
    }
}
