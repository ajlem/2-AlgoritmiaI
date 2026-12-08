/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package backtracking;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Exemple molt senzill de test.
 * + TESTS ADICIONALES
 *
 * @author antoni
 * @author Jiasheng Liu y Antoni Jaume
 */
public class MotxillaImplTest {

    private ElementMotxilla<String> a[];
    private Motxilla m;
    
    /* TESTS ADDICIONALS */
    private ElementMotxilla<String> b[];
    private ElementMotxilla<Integer> c[];
    private ElementMotxilla<Boolean> d[];
    private ElementMotxilla<Character> e[];

    @Before
    public void setUp() {
        a = new ElementMotxilla[5];
        a[0] = new ElementMotxilla("A", 1.0, 2.0, 3.0);
        a[1] = new ElementMotxilla("B", 3.0, 1.0, 7.0);
        a[2] = new ElementMotxilla("C", 2.0, 1.0, 5.0);
        a[3] = new ElementMotxilla("D", 2.0, 1.0, 6.0);
        a[4] = new ElementMotxilla("E", 1.0, 2.0, 5.0);
        m = new MotxillaImpl();
        
        /* TESTS ADDICIONALS */
        b = new ElementMotxilla[4];
        b[0] = new ElementMotxilla("F", 2.0, 3.0, 8.0);
        b[1] = new ElementMotxilla("G", 1.0, 2.0, 5.0);
        b[2] = new ElementMotxilla("H", 3.0, 2.0, 9.0);
        b[3] = new ElementMotxilla("I", 2.0, 1.0, 4.0);
        
        c = new ElementMotxilla[3];
        c[0] = new ElementMotxilla(111, 1.0, 1.0, 2.0);
        c[1] = new ElementMotxilla(222, 2.0, 2.0, 4.0);
        c[2] = new ElementMotxilla(333, 3.0, 3.0, 6.0);
        
        d = new ElementMotxilla[2];
        d[0] = new ElementMotxilla(true, 10.0, 21.0, 10.5);
        d[1] = new ElementMotxilla(false, 20.0, 13.0, 4.5);
        
        e = new ElementMotxilla[4];
        e[0] = new ElementMotxilla('A', 2.2, 2.7, 7.7);
        e[1] = new ElementMotxilla('b', 1.1, 3.2, 5.5);
        e[2] = new ElementMotxilla('C', 3.3, 3.3, 8.8);
        e[3] = new ElementMotxilla('d', 2.5, 1.5, 1.5);
    }

    /**
     * Test of recursiu method, of class MotxillaImpl.
     */
    @Test
    public void testRecursiu() {
        System.out.println("recursiu");
        test(m.recursiu(a, 3.0, 5.0));
        
        /* TESTS ADDICIONALS */
        System.out.println("test2");
        test2(m.recursiu(b, 5.0, 7.0));
        System.out.println("test3");
        test3(m.recursiu(c, 4.0, 6.0));
        System.out.println("test4");
        test4(m.recursiu(d, 1.0, 2.0));
        System.out.println("test5");
        test5(m.recursiu(e, 6.6, 7.7));
    }

    /**
     * Test of iteratiu method, of class MotxillaImpl.
     */
    @Test
    public void testIteratiu() {
        System.out.println("iteratiu");
        test(m.iteratiu(a, 3.0, 5.0));
        
        /* TESTS ADDICIONALS */
        System.out.println("test2");
        test2(m.iteratiu(b, 5.0, 7.0));
        System.out.println("test3");
        test3(m.iteratiu(c, 4.0, 6.0));
        System.out.println("test4");
        test4(m.iteratiu(d, 1.0, 2.0));
        System.out.println("test5");
        test5(m.iteratiu(e, 6.6, 7.7));
    }

    private void test(ElementMotxilla[] result) {
        assertEquals(3.0, ElementMotxilla.w1(result), 0.0);
        assertEquals(3.0, ElementMotxilla.w2(result), 0.0);
        assertEquals(11.0, ElementMotxilla.profit(result), 0.0);
        assertEquals(2, result.length);
        assertEquals("D", result[0].getElement());
        assertEquals("E", result[1].getElement());
    }
    
    /* -------------------
        TESTS ADDICIONALS
       -------------------
    */
    
    // Per crear els tests, abans hem verificat els profits amb calculadores online
    // com https://augustineaykara.github.io/Knapsack-Calculator/ o https://jacopo.cc/BB/
    
    /**
     * Test con dos elementos en la mochila.
     *
     * @param result La mochila resultado del algoritmo
     */
    private void test2(ElementMotxilla[] result) {
        assertEquals(5.0, ElementMotxilla.w1(result), 0.0);
        assertEquals(5.0, ElementMotxilla.w2(result), 0.0);
        assertEquals(17.0, ElementMotxilla.profit(result), 0.0);
        assertEquals(2, result.length);
        assertEquals("F", result[0].getElement());
        assertEquals("H", result[1].getElement());
    }
    
    /**
     * Prueba con 3 elementos en la mochila
     *
     * @param result La mochila resultado del algoritmo
     */
    private void test3(ElementMotxilla[] result) {
        assertEquals(4.0, ElementMotxilla.w1(result), 0.0);
        assertEquals(4.0, ElementMotxilla.w2(result), 0.0);
        assertEquals(8.0, ElementMotxilla.profit(result), 0.0);
        assertEquals(2, result.length);
        assertEquals(111, result[0].getElement());
        assertEquals(333, result[1].getElement());
    }
    
    /**
     * Test para un caso imposible, donde no se puede colocar ningún elemento 
     * en la mochila.
     *
     * @param result La mochila resultado del algoritmo
     */
    private void test4(ElementMotxilla[] result) { //Test cas impossible
        assertEquals(0, result.length);
    }
    
    /**
     * Test usando decimales ne los pesos (son doubles ... debería funcionar...)
     *
     * @param result La mochila resultado del algoritmo
     */
    private void test5(ElementMotxilla[] result) { //Test amb decimals
        assertEquals(5.5, ElementMotxilla.w1(result), 0.0);
        assertEquals(6.0, ElementMotxilla.w2(result), 0.0);
        assertEquals(16.5, ElementMotxilla.profit(result), 0.0);
        assertEquals(2, result.length);
        assertEquals('A', result[0].getElement());
        assertEquals('C', result[1].getElement());
    }
    
}
