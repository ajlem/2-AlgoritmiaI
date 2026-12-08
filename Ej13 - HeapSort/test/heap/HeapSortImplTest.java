/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package heap;

import java.util.Random;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author antoni
 */
public class HeapSortImplTest {
    
    public HeapSortImplTest() {
    }

    /**
     * Test of heapSort method, of class HeapSortImpl.
     */
    @Test
    public void testHeapSort() {
        System.out.println("heapSort");
        Integer a[] = new Integer[100];
        Random r = new Random();

        for (int i = 0; i < a.length; i++) {
            a[i] = r.nextInt(100);
        }

        HeapSortImpl<Integer> hs = new HeapSortImpl<>();
        hs.heapSort(a);

        boolean result = true;
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] > a[i + 1]) {
                result = false;
            }
        }
        assertEquals(true, result);
    }
    
    /*
     - - - - - - - - - - - - - - - - - - - - - - -
     - - - - - - - TESTS ADICIONALES - - - - - - -
     - - - - - - - - - - - - - - - - - - - - - - -
    */
    
    @Test
    public void testHeapSortArrayVacio() {
        System.out.println("testHeapSortArrayVacio");
        Integer a[] = new Integer[0];

        HeapSortImpl<Integer> hs = new HeapSortImpl<>();
        hs.heapSort(a);

        assertEquals(0, a.length);
    }
    
    @Test
    public void testHeapSortArrayOrdenado() {
        System.out.println("testHeapSortArrayOrdenado");
        Integer a[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        HeapSortImpl<Integer> hs = new HeapSortImpl<>();
        hs.heapSort(a);

        boolean result = true;
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] > a[i + 1]) {
                result = false;
            }
        }
        assertEquals(true, result);
    }

    @Test
    public void testHeapSortArrayOrdenadoInverso() {
        System.out.println("testHeapSortArrayOrdenadoInverso");
        Integer a[] = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};

        HeapSortImpl<Integer> hs = new HeapSortImpl<>();
        hs.heapSort(a);

        boolean result = true;
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] > a[i + 1]) {
                result = false;
            }
        }
        assertEquals(true, result);
    }
    
    @Test
    public void testHeapSortConDuplicados() {
        System.out.println("heapSortConDuplicados");
        Integer a[] = {5, 3, 2, 8, 5, 1, 4, 2, 9, 3};

        HeapSortImpl<Integer> hs = new HeapSortImpl<>();
        hs.heapSort(a);

        boolean result = true;
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] > a[i + 1]) {
                result = false;
            }
        }
        assertEquals(true, result);
    }



}
