package heap;

/**
 *
 * @author antoni
 * @author ANTONI y JIASHENG
 * @param <E>
 */
public class HeapSortImpl<E extends Comparable<E>> implements HeapSort<E> {

    /**
     * Esta clase implementa el algoritmo heapSort para un array de elementos de tipo E.
     * El método heapSort ordena el array de entrada en orden ascendente utilizando una estructura de datos de max heap.
     * El método Heap es un método auxiliar que construye el max heap inicial a partir del array de entrada.
     * 
     * Complejidad: O(n log(n)). 
     * Explicación: El heapify del principio tarda O(n) y el proceso de quitar y
     * ir rehaciendo eñ montículo se realiza n veces, pero cada vez tarda O(log n).
     * Por propiedades nos queda entonces O(n*log2(n)).
     * 
     * En cuanto a la optimización, no se puede optimizar mucho más el uso de memoria,
     * por la propia naturaleza del heapSort que nos obliga a ir iterando a través del árbol
     * 
     * @param h El array de elementos que se ordenará utilizando heapSort.
     */
    @Override
    public void heapSort(E[] h) {
        int N = h.length;

        // Construir montículo (reorganizar el array)
        for (int i = N / 2 - 1; i >= 0; i--){   
            heapify(h, N, i);   
        }

        // Extraer uno por uno un los elementos del montículo
        for (int i = N - 1; i > 0; i--) {
            // Mover la raíz actual al final
            E temp = h[0];
            h[0] = h[i];
            h[i] = temp;

            // Llamar a heapify máximo en el montículo reducido
            heapify(h, i, 0);
        }
    }


    /**
     * Este método auxiliar privado construye un max heap a partir del array de 
     * entrada utilizando el proceso de heapify.
     *
     * @param h El array de elementos que se transformará en un max heap.
     * @param N El número total de elementos en el array.
     * @param i El índice del elemento actual en el array.
     */
    void heapify(E h[], int N, int i) {
        int mayorElemento = i; // Inicializar mayorElemento en la raíz
        int izq = 2 * i + 1; // izquierda = 2*i + 1
        int der = 2 * i + 2; // derecha = 2*i + 2

        // Si el hijo izquierdo es mayor que la raíz:
        if (izq < N && h[izq].compareTo(h[mayorElemento]) > 0){
            mayorElemento = izq;
        }

        // Si el hijo derecho es mayor que el más grande hasta ahora:
        if (der < N && h[der].compareTo(h[mayorElemento]) > 0) {
            mayorElemento = der;
        }
            
        // Si el más grande no es la raíz, entonceS:
        if (mayorElemento != i) {
            // Intercambiar el elemento actual con el más grande
            E swap = h[i];
            h[i] = h[mayorElemento];
            h[mayorElemento] = swap;

            // Recursivamente hacemos heapify() en el subárbol actual
            heapify(h, N, mayorElemento);
        }
    }
  
    
    
    
    /*    
        //OTRA IMPLEMENTACIÓN
    
    @Override
    public void heapSort(E[] h) {
        // Paso 1: Construir el max heap a partir del array de entrada
        Heap(h);

        // Paso 2: Realizar heapSort en el max heap
        for (int i = h.length - 1; i > 0; i--) {
            // Intercambiar la raíz (elemento máximo) con el último elemento en el heap
            E temp = h[0];
            h[0] = h[i];
            h[i] = temp;

            // Reorganizar el heap para mantener la propiedad de max heap
            int dadPos = 0;
            int leftPos;
            int rightPos;

            // Actualizar posiciones de hijos izquierdo y derecho en cada iteración
            while (true) {
                leftPos = 2 * dadPos + 1;
                rightPos = leftPos + 1;

                int maxPos = dadPos;

                // Encontrar la posición del elemento máximo entre el padre y sus hijos
                if (leftPos < i && h[leftPos].compareTo(h[maxPos]) > 0) {
                    maxPos = leftPos;
                }

                if (rightPos < i && h[rightPos].compareTo(h[maxPos]) > 0) {
                    maxPos = rightPos;
                }

                // Si el elemento máximo es el propio padre, romper el bucle
                if (maxPos == dadPos) {
                    break;
                }

                // Intercambiar el padre con el elemento máximo
                E aux = h[dadPos];
                h[dadPos] = h[maxPos];
                h[maxPos] = aux;

                // Actualizar la posición del padre para la próxima iteración
                dadPos = maxPos;
            }
        }
    }

    private void Heap(E[] h) {
        // Encontrar la posición del último nodo padre en el heap
        int lastDadPos = (h.length / 2) - 1;

        // Comenzando desde el último nodo padre, realizar el proceso de heapify en cada nodo padre
        for (int i = lastDadPos; i >= 0; i--) {
            int dadPos = i;
            int leftPos;
            int rightPos;

            // Actualizar posiciones de hijos izquierdo y derecho en cada iteración
            while (true) {
                leftPos = 2 * dadPos + 1;
                rightPos = leftPos + 1;

                int maxPos = dadPos;

                // Encontrar la posición del elemento máximo entre el padre y sus hijos
                if (leftPos < h.length && h[leftPos].compareTo(h[maxPos]) > 0) {
                    maxPos = leftPos;
                }

                if (rightPos < h.length && h[rightPos].compareTo(h[maxPos]) > 0) {
                    maxPos = rightPos;
                }

                // Si el elemento máximo es el propio padre, romper el bucle
                if (maxPos == dadPos) {
                    break;
                }

                // Intercambiar el padre con el elemento máximo
                E aux = h[dadPos];
                h[dadPos] = h[maxPos];
                h[maxPos] = aux;

                // Actualizar la posición del padre para la próxima iteración
                dadPos = maxPos;
            }
        }
    }*/
    

}
