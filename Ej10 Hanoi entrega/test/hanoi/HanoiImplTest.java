/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package hanoi;

import java.util.Stack;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Ignore;

/**
 *
 * @author antoni
 * @author Jiasheng y Antoni
 */
public class HanoiImplTest {

    private Stack<Integer> a;
    private Stack<Integer> b;
    private Stack<Integer> c;
    private Stack<Integer> copyAInit;
    private int h;

    @Before
    public void setUp() {
        a = new Stack();
        b = new Stack();
        c = new Stack();
        h = 5;
        for (int i = h; i > 0; i--) {
            a.push(i);
        }
        copyAInit = (Stack<Integer>) a.clone();
    }

    /**
     * Test of recursiuHanoi method, of class HanoiImpl.
     * Pensau que passi aquest test, no vol dir que el Hanoi funcioni bé,
     * ja que bastaria que el mètode fes swap(a,c). 
     * Afegiu nous tests
     */
    @Test
    public void testRecursiuHanoi() {
        System.out.println("recursiuHanoi");
        assertEquals(true, a.equals(copyAInit));
        assertEquals(true, b.isEmpty());
        assertEquals(true, c.isEmpty());
        Hanoi pHanoi = new HanoiImpl();
        pHanoi.recursiuHanoi(h, a, b, c);
        assertEquals(true, a.isEmpty());
        assertEquals(true, b.isEmpty());
        assertEquals(true, c.equals(copyAInit));
    }

    /**
     * Test of iteratiuHanoi method, of class HanoiImpl.
     * Pensau que passi aquest test, no vol dir que el Hanoi funcioni bé,
     * ja que bastaria que el mètode fes swap(a,c). 
     * Afegiu nous tests
     */
    @Ignore
    @Test
    public void testIteratiuHanoi() {
        System.out.println("iteratiuHanoi");
        assertEquals(true, a.equals(copyAInit));
        assertEquals(true, b.isEmpty());
        assertEquals(true, c.isEmpty());
        Hanoi pHanoi = new HanoiImpl();
        pHanoi.iteratiuHanoi(h, a, b, c);
        assertEquals(true, a.isEmpty());
        assertEquals(true, b.isEmpty());
        assertEquals(true, c.equals(copyAInit));
    }
    
    
    
    @Test
    public void testAdicional1(){
        System.out.println("test adicional 1");
        Stack a, b, c;
        a = new Stack();
        b = new Stack();
        c = new Stack();
        int h = 3;
        for (int i = h; i > 0 ; i--) {
            a.push(i);
        }
        HanoiImpl hanoi = new HanoiImpl();
        hanoi.recursiuHanoi(h, a, b, c);
        System.out.println("Ejecución terminada");
        System.out.println("a es empty? "+a.empty());
        System.out.println("a es empty? "+b.empty());
        for(int i=0;i<h;i++){
            System.out.println("elemento de c:");
            int r=(int)c.pop();
            System.out.println(r);
        }
    }
    
    @Test
    public void testAdicional2() {
        System.out.println("test amb 0 discs");
        HanoiImpl hanoi = new HanoiImpl();
        Stack<Integer> origen = new Stack<>();
        Stack<Integer> auxiliar = new Stack<>();
        Stack<Integer> destino = new Stack<>();

        hanoi.recursiuHanoi(0, origen, auxiliar, destino);

        assertTrue(origen.isEmpty());
        assertTrue(auxiliar.isEmpty());
        assertTrue(destino.isEmpty());
    }

    @Test
    public void testAdicional3() {
        System.out.println("test amb 1 disc");
        HanoiImpl hanoi = new HanoiImpl();
        Stack<Integer> origen = new Stack<>();
        Stack<Integer> auxiliar = new Stack<>();
        Stack<Integer> destino = new Stack<>();

        origen.push(1);

        hanoi.recursiuHanoi(1, origen, auxiliar, destino);

        assertTrue(origen.isEmpty());
        assertTrue(auxiliar.isEmpty());

        assertFalse(destino.isEmpty());
        assertEquals(Integer.valueOf(1), destino.pop());
    }

    @Test
    public void testAdicional4() {
        System.out.println("test amb 3 discs");
        HanoiImpl hanoi = new HanoiImpl();
        Stack<Integer> origen = new Stack<>();
        Stack<Integer> auxiliar = new Stack<>();
        Stack<Integer> destino = new Stack<>();

        int numberOfDiscs = 3;

        for (int i = numberOfDiscs; i > 0; i--) {
            origen.push(i);
        }

        hanoi.recursiuHanoi(numberOfDiscs, origen, auxiliar, destino);

        assertTrue(origen.isEmpty());
        assertTrue(auxiliar.isEmpty());

        for (int i = 1; i <= numberOfDiscs; i++) {
            assertFalse(destino.isEmpty());
            assertEquals(Integer.valueOf(i), destino.pop());
        }
    }
    
    

}
