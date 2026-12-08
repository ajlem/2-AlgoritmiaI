/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package backtracking;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author antoni
 * @author Jiasheng
 * @author Antoni
 */
public class BacktrackingImplTest {
    
    public BacktrackingImplTest() {
    }

    /**
     * Test of knapSack method, of class BacktrackingImpl.
     */
    @Test
    public void testKnapSack() {
        System.out.println("knapSack");
        int W = 3;
        int w[] = {2, 3, 2, 1};
        int p[] = {3, 3, 1, 10};
        int[] expResult = {1, 0, 0, 1};
        BacktrackingImpl instance = new BacktrackingImpl();
        int[] result = instance.knapSack(W, w, p);
        assertArrayEquals(expResult, result);
    }
    
    
    /* ---------------------------
            TESTS ADICIONALES 
       --------------------------- */
    
    
    @Test
    public void testKnapSack1() {
        System.out.println("testKnapSack1");
        BacktrackingImpl instance = new BacktrackingImpl();
        int W = 10;
        int[] w = {2, 3, 4, 5};
        int[] p = {3, 4, 5, 6};
        int[] expResult = {1, 1, 0, 1}; 
        assertArrayEquals(expResult, instance.knapSack(W, w, p));
    }

    @Test
    public void testKnapSackNingunElementoSeleccionado() {
        System.out.println("testKnapSackNingunElementoSeleccionado");
        BacktrackingImpl instance = new BacktrackingImpl();
        int W = 5;
        int[] w = {6, 7, 8};
        int[] p = {1, 2, 3};
        int[] expResult = {0, 0, 0}; 
        assertArrayEquals(expResult, instance.knapSack(W, w, p));
    }

    @Test
    public void testKnapSackPesosIguales() {
        System.out.println("testKnapSackPesosIguales");
        BacktrackingImpl instance = new BacktrackingImpl();
        int W = 15;
        int[] w = {5, 5, 5};
        int[] p = {10, 20, 30};
        int[] expResult = {1, 1, 1}; 
        assertArrayEquals(expResult, instance.knapSack(W, w, p));
    }
}
