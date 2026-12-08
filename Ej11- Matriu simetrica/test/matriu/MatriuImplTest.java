/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package matriu;

import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

/**
 *
 * @author antoni
 * @author Jiasheng y Antoni
 */
public class MatriuImplTest {
    private MatriuImpl<Integer> m1;
    private MatriuImpl<Integer> m2;
    private MatriuImpl<Integer> m3;

    @Before
    public void setUp() throws Exception {
        Integer matriu1[] = {0,1,2,1,1,2,2,2,3};
        Integer matriu2[] = {0,1,2,3,1,2,2,2,3};
        Integer matriu3[] = {0,1,2,1,1,2};
        m1 = new MatriuImpl<>(matriu1,3,3);
        m2 = new MatriuImpl<>(matriu2,3,3);
        m3 = new MatriuImpl<>(matriu3,2,3);
    }

    
    /**
     * Test of isSymmetricalRecursiu method, of class MatriuImpl.
     */
    @Test
    public void testIsSymmetricalRecursiu() {
        System.out.println("isSymmetricalRecursiu");
        assertEquals(true, m1.isSymmetricalRecursiu());
        assertEquals(false, m2.isSymmetricalRecursiu());
        assertEquals(false, m3.isSymmetricalRecursiu());
    }

    /**
     * Test of isSymmetricalIteratiu method, of class MatriuImpl.
     */
    @Test
    public void testIsSymmetricalIteratiu() {
        System.out.println("isSymmetricalIteratiu");
        assertEquals(true, m1.isSymmetricalIteratiu());
        assertEquals(false, m2.isSymmetricalIteratiu());
        assertEquals(false, m3.isSymmetricalIteratiu());
    }
    
    
    
    /* -------------------------------------
     *          TESTS ADICIONALES
     * -------------------------------------
    */
    
    @Test
    public void testSimetrico10() {
        System.out.println("testSimetrico10");
        Integer matriuInt[] = 
        {0, 2, 3, 1, 4, 0, 5, 4, 2, 2,
         2, 6, 6, 4, 0, 1, 0, 4, 1, 4,
         3, 6, 4, 7, 7, 2, 3, 3, 4, 6,
         1, 4, 7, 9, 5, 4, 4, 3, 0, 0,
         4, 0, 7, 5, 5, 2, 1, 4, 9, 1,
         0, 1, 2, 4, 2, 0, 0, 3, 1, 8,
         5, 0, 3, 4, 1, 0, 2, 4, 8, 3,
         4, 4, 3, 3, 4, 3, 4, 1, 1, 3,
         2, 1, 4, 0, 9, 1, 8, 1, 1, 0,
         2, 4, 6, 0, 1, 8, 3, 3, 0, 2
        };
        MatriuImpl<Integer> matriu = new MatriuImpl<>(matriuInt,10, 10);

        //System.out.println(matriu);
        assertEquals(true, matriu.isSymmetricalIteratiu());
    }
    
    @Test
    public void testAsimetrico10() {
        System.out.println("testAsimetrico10");
        //hemos cambiado un par de valores respecto a testSimetrico10
        //para hacerla asimétrica
        Integer matriuInt[] = 
        {0, 2222222, 3, 1, 4, 0, 5, 4, 2, 2,
         2, 6, 6, 4, 0, 1, 0, 4, 1, 4,
         3, 6, 4, 7, 7, 2, 3, 3, 4, 6,
         1, 4, 7, 9999999, 5, 4, 4, 3333333, 0, 0,
         4, 0, 7, 5, 5, 2, 1, 4, 9, 1,
         0, 1, 2, 4, 2, 0, 0, 3, 1, 8,
         5, 0, 3, 4, 1, 0, 2, 4, 8, 3,
         4, 4, 3, 3, 4, 3, 4, 1, 1, 3,
         2, 1, 4, 0, 9, 111111, 8, 1, 1, 0,
         2, 4, 6666666, 0, 1, 8, 3, 3, 0, 2
        };
        MatriuImpl<Integer> matriu = new MatriuImpl<>(matriuInt,10, 10);

        //System.out.println(matriu);
        assertEquals(false, matriu.isSymmetricalIteratiu());
    }

    @Test
    public void testAsimetricoYGet() {
        System.out.println("testAsimetricoYGet");
        MatriuImpl<Integer> matriu = new MatriuImpl<>(2, 3);
        matriu.set(1, 0, 0);
        matriu.set(2, 0, 1);
        matriu.set(3, 0, 2);
        matriu.set(4, 1, 0);
        matriu.set(5, 1, 1);
        matriu.set(6, 1, 2);

        //System.out.println(matriu);
        assertEquals(Integer.valueOf(1), matriu.get(0, 0));
        assertEquals(Integer.valueOf(2), matriu.get(0, 1));
        assertEquals(Integer.valueOf(3), matriu.get(0, 2));
        assertEquals(Integer.valueOf(4), matriu.get(1, 0));
        assertEquals(Integer.valueOf(5), matriu.get(1, 1));
        assertEquals(Integer.valueOf(6), matriu.get(1, 2));
        assertEquals(false, matriu.isSymmetricalIteratiu());
    }
}
