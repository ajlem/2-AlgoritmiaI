/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package backtracking;

import org.junit.Test;
import static org.junit.Assert.*;

public class BacktrackingImplTest {
    
    public BacktrackingImplTest() {
    }

    /**
     * Test of mapColor method, of class BacktrackingImpl.
     */
    @Test
    public void testMapColor() {
        System.out.println("mapColor");
        int[][] map = {{1,3},{0,2,3,4},{1,4},{0,1},{1,2}};
        int nColors = 3;
        BacktrackingImpl instance = new BacktrackingImpl();
        boolean expResult = true;
        boolean result = instance.mapColor(map, nColors);
        assertEquals(expResult, result);
        //ITERATIU (descomentar para probar)
        /*System.out.println("mapColor - iteratiu");
        result = instance.iteratiu(map, nColors);
        assertEquals(expResult, result);*/
    }
    
    
        
    
    /*  ---------------------------------
                TESTS ADICIONALES
        ---------------------------------
    */
    

    @Test
    public void testMapColoresInvalidos() {
        System.out.println("testMapColoresInvalidos");
        int[][] map = {{1,2,3},{0,2},{0,1,3},{0,2}};
        int nColors = 2;
        BacktrackingImpl instance = new BacktrackingImpl();
        boolean expResult = false;
        boolean result = instance.mapColor(map, nColors);
        assertEquals(expResult, result);
        /*System.out.println("testMapColoresInvalidos - iteratiu");
        result = instance.iteratiu(map, nColors);
        assertEquals(expResult, result);*/
    }

    @Test
    public void testMapaRegionVacia() {
        System.out.println("testMapaRegionVacia");
        int[][] map = {{}};
        int nColors = 1;
        BacktrackingImpl instance = new BacktrackingImpl();
        boolean expResult = true;
        boolean result = instance.mapColor(map, nColors);
        assertEquals(expResult, result);
        /*System.out.println("testMapaRegionVacia - iteratiu");
        result = instance.iteratiu(map, nColors);
        assertEquals(expResult, result);*/
    }

    @Test
    public void testMapCeroColores() {
        System.out.println("testMapCeroColores");
        int[][] map = {{1,2},{0,2},{0,1}};
        int nColors = 0;
        BacktrackingImpl instance = new BacktrackingImpl();
        boolean expResult = false;
        boolean result = instance.mapColor(map, nColors);
        assertEquals(expResult, result);
        /*System.out.println("testMapCeroColores - iteratiu");
        result = instance.iteratiu(map, nColors);
        assertEquals(expResult, result);*/
        
    }

    @Test
    public void testMuchosColores() {
        System.out.println("testMuchosColores");
        int[][] map = {{1},{0},{3},{2}};
        int nColors = 10;
        BacktrackingImpl instance = new BacktrackingImpl();
        boolean expResult = true;
        boolean result = instance.mapColor(map, nColors);
        assertEquals(expResult, result);
        /*System.out.println("testMuchosColores - iteratiu");
        result = instance.iteratiu(map, nColors);
        assertEquals(expResult, result);*/
    }
}
