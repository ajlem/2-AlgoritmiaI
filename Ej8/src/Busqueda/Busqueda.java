package Busqueda;

/**
 * Clase que contiene métodos para realizar búsquedas en arrays de elementos comparables.
 * @author Jiasheng y Antoni
 */
public class Busqueda {
    /**
     * Realiza una búsqueda lineal iterativa en el array.
     * 
     * COMPLEJIDAD: O(1) mejor caso O(n) peor caso, al ser lineal
     * 
     * @param a     Array de elementos comparables en el que se realizará la búsqueda.
     * @param value Valor que se desea encontrar en el array.
     * @param <E>   Tipo de los elementos en el array.
     * @return      Un array de dos enteros: el primero es el índice donde se 
     * encontró el valor (-1 si no se encontró), y el segundo es el número de 
     * comparaciones realizadas durante la búsqueda.
     */
    public static <E> int[] cercaLineal(Comparable<E>[] a, E value) {
        if (a == null) {
            return new int[]{-1, 0};
        }

        int numComparacions = 0;

        for (int i = 0; i < a.length; i++) {
            Comparable<E> comparable = a[i];
            numComparacions++;
            if (comparable.compareTo(value) == 0) {
                return new int[]{i, numComparacions};
            }
        }
        return new int[]{-1, numComparacions};
    }

    
    
    
    
    /**
     * Realiza una búsqueda lineal recursiva en el array para encontrar un 
     * valor.
     * 
     * NOTA: En conjuntos muy grandes, STACK OVERFLOW
     * 
     * COMPLEJIDAD: O(1) mejor caso O(n) peor caso, al ser lineal
     * 
     * @param a     Array de elementos comparables en el que se realizará la búsqueda.
     * @param value Valor que se desea encontrar en el array.
     * @param <E>   Tipo de los elementos en el array.
     * @return      Un array de dos enteros: el primero es el índice donde se 
     * encontró el valor (-1 si no se encontró), y el segundo es el número de 
     * comparaciones realizadas durante la búsqueda.
     */
    public static <E> int[] rCercaLineal(Comparable<E>[] a, E value) {
        if (a == null) {
            return new int[]{-1, 0};
        }

        return cercaLineal(a, value, 0);
    }

    /**
     * Realiza una búsqueda lineal recursiva en una parte específica del array.
     * 
     * NOTA: En conjuntos muy grandes, STACK OVERFLOW
     * 
     * Continuación para rCercaLineal
     * COMPLEJIDAD: O(1) mejor caso O(n) peor caso, al ser lineal
     * 
     * @param a     Array de elementos comparables en el que se realizará la búsqueda.
     * @param value Valor que se desea encontrar en el array.
     * @param i     Índice actual de búsqueda.
     * @param <E>   Tipo de los elementos en el array.
     * @return      Un array de dos enteros: el primero es el índice donde se 
     * encontró el valor (-1 si no se encontró), y el segundo es el número de 
     * comparaciones realizadas durante la búsqueda.
     */
    private static <E> int[] cercaLineal(Comparable<E>[] a, E value, int i) {
        try{
            if (i == a.length) {
                return new int[]{-1, i};
            }
            if (a[i].compareTo(value) == 0) {
                return new int[]{i, i};
            }
            return cercaLineal(a, value, i + 1);
        }
        catch(StackOverflowError e){
            System.err.println("STACK OVERFLOW :( ha petado en i="+i);
        }
        return null;
    }
    
    //Otra versión, hace Stack Overflow igualmente con muchos números pero 
    // "tarda más" en hacerlo
    /*private static int contadorCL = 0;
    public static <E> int rCercaLineal(Comparable<E>[] a, E value) {
        contadorCL = 0;
        if (a == null) {
            contadorCL=0;
            return -1;
        }

        return cercaLineal(a, value, 0);
    }

    private static <E> int cercaLineal(Comparable<E>[] a, E value, int i) {
        try{
            //System.out.println("i="+i);
            contadorCL=i;
            if (i == a.length) {
                return -1;
            }
            if (a[i].compareTo(value) == 0) {
                return i;
            }
            return cercaLineal(a, value, i + 1);
        }
        catch(StackOverflowError e){
            System.err.println("STACK OVERFLOW :( ha petado en i="+i);
        }
        return -2;
    }
    
    public static int getContadorCL(){
        return contadorCL;
    }*/

    
    
    
    /**
     * Realiza una búsqueda dicotómica (binaria) en el array para encontrar 
     * un valor dado de manera iterativa.
     * 
     * COMPLEJIDAD: O(log n) peor caso, por ser dicotómica/binaria
     * 
     * @param a     Array de elementos comparables en el que se realizará la 
     * búsqueda.
     * @param value Valor que se desea encontrar en el array.
     * @param <E>   Tipo de los elementos en el array.
     * @return      Un array de dos enteros: el primero es el índice donde se 
     * encontró el valor (-1 si no se encontró), y el segundo es el número de 
     * comparaciones realizadas durante la búsqueda.
     */
    public static <E> int[] cercaDicotomica(Comparable<E>[] a, E value) {
        if (a == null) {
            return new int[]{-1, 0};
        }

        int numComparacions = 0;

        int i = 0;
        int f = a.length - 1;
        while (i <= f) {
            int m = (i + f) / 2;
            Comparable<E> midValue = a[m];
            numComparacions++;
            if (midValue.compareTo(value) == 0) {
                return new int[]{m, numComparacions};
            } else if (midValue.compareTo(value) > 0) {
                f = m - 1;
            } else {
                i = m + 1;
            }
        }
        return new int[]{-1, numComparacions};
    }

    
    
    
    /**
     * Realiza una búsqueda dicotómica (binaria) recursiva en el array 
     * para encontrar un valor por parámetro.
     * 
     * COMPLEJIDAD: O(log n) peor caso, por ser dicotómica/binaria
     * 
     * @param a     Array de elementos comparables en el que se realizará la 
     * búsqueda.
     * @param value Valor que se desea encontrar en el array.
     * @param <E>   Tipo de los elementos en el array.
     * @return      Un array de dos enteros: el primero es el índice donde se 
     * encontró el valor (-1 si no se encontró), y el segundo es el número de 
     * comparaciones realizadas durante la búsqueda.
     */
    public static <E> int[] rCercaDicotomica(Comparable<E>[] a, E value) {
        if (a == null) {
            return new int[]{-1, 0};
        }

        int[] result = cercaDicotomica(a, value, 0, a.length - 1);
        return new int[]{result[0], result[1]};
    }

    /**
     * Realiza una búsqueda dicotómica (binaria) recursiva en una parte 
     * específica del array.
     * 
     * Método que continua a rCercaDicotomica
     * COMPLEJIDAD: O(log n) peor caso, por ser dicotómica/binaria
     * 
     * @param a     Array de elementos comparables en el que se realizará la 
     * búsqueda.
     * @param value Valor que se desea encontrar en el array.
     * @param i     Índice de inicio de la búsqueda.
     * @param j     Índice de fin de la búsqueda.
     * @param <E>   Tipo de los elementos en el array.
     * @return      Un array de dos enteros: el primero es el índice donde se 
     * encontró el valor (-1 si no se encontró), y el segundo es el número de 
     * comparaciones realizadas durante la búsqueda.
     */
    private static <E> int[] cercaDicotomica(Comparable<E>[] a, E value, int i, int j) {
        if (i == j) {
            int comparison = a[i].compareTo(value) == 0 ? 1 : 2;
            return new int[]{a[i].compareTo(value) == 0 ? i : -1, comparison};
        } else {
            int m = (i + j) / 2;
            Comparable<E> midValue = a[m];
            int numComparacions = 1;
            if (midValue.compareTo(value) == 0) {
                return new int[]{m, numComparacions};
            } else if (midValue.compareTo(value) < 0) {
                int[] result = cercaDicotomica(a, value, m + 1, j);
                result[1] += numComparacions; 
                return result;
            } else {
                int[] result = cercaDicotomica(a, value, i, m - 1);
                result[1] += numComparacions; 
                return result;
            }
        }
    }
}
