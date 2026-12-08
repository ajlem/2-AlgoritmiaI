package ejercicio4;

import java.util.Comparator;

/**
 * Esta clase contiene dos métodos de ordenación que utilizan el algoritmo "burbuja mejorada". Uno de los métodos
 * ordena elementos que implementan la interfaz Comparable y el otro ordena elementos utilizando un Comparator.
 * @author Antoni Jaume
 * @author Jiasheng Liu
 */
public class Ejercicio4 {
    /**
     * Método principal de inicio.
     *
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {
        new Ejercicio4().MetodoPrincipal();
    }

    /**
     * Método que inicializa la ordenación usando ambos tipos de ordenación (Comparator/Comparable)
     */
    private void MetodoPrincipal() {
        System.out.println("Haremos pruebas de cada tipo de ordenación. Asumiremos ordenación mayor>menor");
        Comparator C = Comparator.naturalOrder();
        Integer[] array1 = {33, 98, 432, 123, 13, 10540, 4, 666, 844, 1};
        Integer[] array2 = {103, 34, 38, 42, 69, 6777, 41, 23, 89, 0};
        comparableSort(array1);
        comparatorSort(C, array2); //Un método de comparador que impone el orden natural de los elementos. 
    }

    /**
     * Ordena un array de elementos E utilizando el algoritmo de burbuja mejorada y la interfaz Comparable.
     *
     * @param <E>       Tipo de elementos.
     * @param elementos El array de elementos a ordenar.
     */
    private <E extends Comparable<E>> void comparableSort(E[] elementos) {
        //En la cabezada, aseguro que el E (elemento genérico) sea comparable, o sea, que pueda usar el metodo compareTo
        final int N = elementos.length;
        E aux;
        int i = 0;
        while (i < N - 1) {
            int lj = N; //lj indica la ultima posicion en la que se realizó un intercambio de posicion
            for (int j = N - 2; j >= i; j--) {
                if (elementos[j + 1].compareTo(elementos[j]) == 1) {
                    aux = elementos[j + 1];
                    elementos[j + 1] = elementos[j];
                    elementos[j] = aux;
                    lj = j;
                }
            }
            i = lj + 1;
        }
        System.out.println("Aquí empieza ordenación por Comparable");

        for (int indice = 0; indice < elementos.length; indice++) {
            System.out.println(elementos[indice]);
        }
    }

    /**
     * Ordena un array de elementos E utilizando el algoritmo de burbuja mejorada y un Comparator.
     *
     * @param <E>       Tipo de elementos.
     * @param comparator El Comparator utilizado para comparar elementos y definir el orden.
     * @param elementos El array de elementos a ordenar.
     */
    private <E> void comparatorSort(Comparator<E> comparator, E[] elementos) {
        final int N = elementos.length;
        E aux;
        int i = 0;
        while (i < N - 1) {
            int lj = N; //lj indica la ultima posicion en la que se realizó un intercambio de posicion
            for (int j = N - 2; j >= i; j--) {
                if ((comparator.compare(elementos[j + 1], elementos[j])) == 1) { //Utilizar el metodo de compare del comparator
                    aux = elementos[j + 1];
                    elementos[j + 1] = elementos[j];
                    elementos[j] = aux;
                    lj = j;
                }
            }
            i = lj + 1;
        }
        System.out.println("Aquí empieza ordenación por Comparator");
        for (int indice = 0; indice < elementos.length; indice++) {
            System.out.println(elementos[indice]);
        }

    }

}
