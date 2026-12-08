package ejercicio7;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Clase de pruebas JUnit para la clase LlistaReferencia2.
 * 
 * @author Jiasheng y Antoni
 */
public class LlistaReferencia2IT {
    
    /**
     * Constructor de la clase de pruebas.
     */
    public LlistaReferencia2IT() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test de todos los métodos, usándolos en su conjunto
     */
    @Test
    public void testMultiple() {
        System.out.println("Test múltiple de todos los métodos, intercalando");
        String str = "patata";
        String str2 = "patata2";
        String str3 = str;
        LlistaReferencia2 instance = new LlistaReferencia2();
        
        instance.add(str); instance.add(str2); instance.add(str3);
        assertTrue(instance.contains(str));
        assertTrue(instance.contains(str2));
        assertFalse(instance.isEmpty());
        
        instance.remove(str);
        assertTrue(instance.contains(str));
        
        instance.remove(str);
        assertFalse(instance.contains(str));
        
        instance.remove(str2);
        assertFalse(instance.contains(str2));
        assertTrue(instance.isEmpty());
        
        instance.add(str2);instance.add(str2);instance.add(str2);instance.add(str2);instance.add(str2);
        assertFalse(instance.isEmpty());
        instance.clear();
        assertTrue(instance.isEmpty());
        
    }
    
/*                                *
 * ------------------------------ *
 * TESTS básicos para cada método *
 * ------------------------------ *
 *                                * /
    
    /**
     * Test of add method, of class LlistaReferencia2.
     */
    @Test
    public void testAdd() {
        System.out.println("add");
        Object e = null;
        LlistaReferencia2 instance = new LlistaReferencia2();
        assertTrue(instance.isEmpty());
        instance.add(e);
        assertFalse(instance.isEmpty());
    }

    /**
     * Test of clear method, of class LlistaReferencia2.
     */
    @Test
    public void testClear() {
        System.out.println("clear");
        Object e = null;
        LlistaReferencia2 instance = new LlistaReferencia2();
        instance.add(e);
        assertFalse(instance.isEmpty());
        instance.clear();
        assertTrue(instance.isEmpty());
    }

    /**
     * Test of contains method, of class LlistaReferencia2.
     */
    @Test
    public void testContains() {
        System.out.println("contains");
        Integer abcd = 1234;
        Integer abcd2 = abcd;
        LlistaReferencia2<Integer> instance = new LlistaReferencia2();
        instance.add(abcd);
        assertTrue(instance.contains(abcd2));
    }

    /**
     * Test of isEmpty method, of class LlistaReferencia2.
     */
    @Test
    public void testIsEmpty() {
        System.out.println("isEmpty");
        LlistaReferencia2 instance = new LlistaReferencia2();
        boolean expResult = true;
        boolean result = instance.isEmpty();
        assertEquals(expResult, result);
    }

    /**
     * Test of remove method, of class LlistaReferencia2.
     */
    @Test
    public void testRemove() {
        System.out.println("remove");
        String str = "patata";
        LlistaReferencia2 instance = new LlistaReferencia2();
        instance.add(str);
        assertTrue(instance.contains(str));
        instance.remove(str);
        assertFalse(instance.contains(str));
    }
    
}
