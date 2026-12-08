package tree;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author antoni
 * @author Jiasheng y Antoni
 */
public class BinaryTreeReferenceTest {
    private BinaryTree<Integer> tree;

    @Before
    public void setUp() throws Exception {
        tree = new BinaryTreeReference();
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(10);
        tree.insert(80);
    }

    /**
     * Test of isEmpty method, of class BinaryTreeReference.
     */
    @Test
    public void testIsEmpty() {
        System.out.println("isEmpty");
        BinaryTree<Integer> instance = new BinaryTreeReference();
        assertEquals(true, instance.isEmpty());
        assertEquals(false, tree.isEmpty());
    }

    /**
     * Test of insert method, of class BinaryTreeReference.
     */
    @Test
    public void testInsertContains() {
        System.out.println("insertContains");
        assertEquals(false,tree.contains(25));
        tree.insert(25);
        assertEquals(true,tree.contains(25));
    }

    /**
     * Test of longestBranch and Insert method, of class BinaryTreeReference.
     */
    @Test
    public void testLongestBranchInsert() {
        System.out.println("longestBranchInsert");
        assertEquals(3, tree.longestBranch());
        tree.insert(25);
        assertEquals(3, tree.longestBranch());
        tree.insert(5);
        assertEquals(4, tree.longestBranch());
        tree.insert(81);
        tree.insert(82);
        tree.insert(83);
        assertEquals(5, tree.longestBranch());
    }

    /**
     * Test of getMother method, of class BinaryTreeReference.
     */
    @Test
    public void testGetMother() {
        System.out.println("getMother");
        assertEquals(null, tree.getMother(50));
        int i = tree.getMother(30);
        assertEquals(50, i);
        i = tree.getMother(70);
        assertEquals(50,i); 
        i = tree.getMother(10);
        assertEquals(20, i);
        assertEquals(null, tree.getMother(15));
        assertEquals(null, tree.getMother(tree.getRoot()));
    }

    /**
     * Test of getRoot method, of class BinaryTreeReference.
     */
    @Test
    public void testGetRoot() {
        System.out.println("getRoot");
        int i = tree.getRoot();
        assertEquals(50, i);
    }
    
/* -----------------------------------------------------
                         TESTS
                      ADICIONALES
   ----------------------------------------------------- */
    
    @Test
    public void testIsEmpty2() {
        System.out.println("testIsEmpty2");
        BinaryTreeReference<Integer> tree = new BinaryTreeReference<>();
        assertTrue(tree.isEmpty());

        tree.insert(5);
        assertFalse(tree.isEmpty());
    }

    @Test
    public void testInsertAndContains() {
        System.out.println("testInsertAndContains");
        BinaryTreeReference<String> tree = new BinaryTreeReference<>();
        assertFalse(tree.contains("apple"));

        tree.insert("paraula1");
        tree.insert("paraula2");
        tree.insert("paraula3");

        assertTrue(tree.contains("paraula1"));
        assertTrue(tree.contains("paraula2"));
        assertTrue(tree.contains("paraula3"));
        assertFalse(tree.contains("paraula no existent"));
    }

    @Test
    public void testLongestBranch() {
        System.out.println("testLongestBranch");
        BinaryTreeReference<Integer> tree = new BinaryTreeReference<>();
        assertEquals(0, tree.longestBranch()); //Elemento nulo debería dar 0

        tree.insert(5);
        assertEquals(0, tree.longestBranch()); //Solo raíz debería dar 0
        tree.insert(3);
        tree.insert(7);
        tree.insert(2);
        tree.insert(4);
        tree.insert(6);
        tree.insert(8);

        assertEquals(2, tree.longestBranch());
    }

    @Test
    public void testGetMother2() {
        System.out.println("testGetMother2");
        BinaryTreeReference<Integer> tree = new BinaryTreeReference<>();
        assertNull(tree.getMother(5));

        tree.insert(5);
        tree.insert(3);
        tree.insert(7);
        tree.insert(2);
        tree.insert(4);
        tree.insert(6);
        tree.insert(8);

        assertNull(tree.getMother(1));
        int a = tree.getMother(3);
        int b = tree.getMother(7);
        int c = tree.getMother(2);
        int d = tree.getMother(4);
        int e = tree.getMother(6);
        int f = tree.getMother(8);
        
        assertEquals(5, a);
        assertEquals(5, b);
        assertEquals(3, c);
        assertEquals(3, d);
        assertEquals(7, e);
        assertEquals(7, f);
    }

    @Test
    public void testGetRoot2() {
        System.out.println("testGetRoot2");
        BinaryTreeReference<Character> tree = new BinaryTreeReference<>();
        assertNull(tree.getRoot());

        tree.insert('B');
        assertEquals(Character.valueOf('B'), tree.getRoot());

        tree.insert('A');
        assertEquals(Character.valueOf('B'), tree.getRoot());
    }
    
    @Test
    public void testLongestBranch10() {
        //NOTA:
        //De acuerdo con los tests del profesor, consideraremos que el nodo root
        //no cuenta para el cómputo total de "rama más larga"
        System.out.println("testLongestBranch10");
        
        // Árbol hacia la derecha
        BinaryTreeReference<Integer> tree = new BinaryTreeReference<>();
        for (int i = 1; i <= 11; i++) {
            tree.insert(i);
        }
        assertEquals(10, tree.longestBranch());

        // Árbol hacia la izquierda
        BinaryTreeReference<Integer> tree2 = new BinaryTreeReference<>();
        for (int i = 11; i > 0; i--) {
            tree2.insert(i);
        }
        assertEquals(10, tree2.longestBranch());
    }
}
