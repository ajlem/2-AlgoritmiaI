package MatricesTest;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import Matrices.Matriz;
import org.junit.Ignore;

/**
 * Pruebas matrices
 * 
 * @author Jiasheng y Antoni
 */
public class MatrizTest {

    public MatrizTest() {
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

    
    @Test
    public void testMultiplicacion0() throws Exception {
        System.out.println("multiplicacion 0");

        Matriz primera = new Matriz(2, 1);
        Matriz segunda = new Matriz(1, 2);

        Number[] m1 = {5,8};
        Number[] m2 = {3,1};

        primera.setMatriz(m1);
        segunda.setMatriz(m2);
        System.out.println(primera);
        System.out.println(segunda);

        Number[] expResult = {15.0, 5.0, 24.0, 8.0};
        //System.out.println(expResult);
        Matriz result = primera.multiplicar(segunda);
        System.out.println(result);
        System.out.println("NUM MULTIPLICACIONES DE CELDAS: "+result.getMultiplicacions());
        Assert.assertArrayEquals(expResult, result.getM());
    }
    
    @Test
    public void testMultiplicacion1() throws Exception {
        System.out.println("multiplicacion 1");

        Matriz primera = new Matriz(2, 2);
        Matriz segunda = new Matriz(2, 2);

        Number[] m1 = {1, 2, 3, 4};
        Number[] m2 = {1, 0, 0, 1};

        primera.setMatriz(m1);
        segunda.setMatriz(m2);
        System.out.println(primera);
        System.out.println(segunda);

        Number[] expResult = {1.0, 2.0, 3.0, 4.0};
        //System.out.println(expResult);
        Matriz result = Matriz.multiplicar(primera, segunda);
        System.out.println(result);
        System.out.println("NUM MULTIPLICACIONES DE CELDAS: "+result.getMultiplicacions());
        Assert.assertArrayEquals(expResult, result.getM());
    }
    
    @Test
    public void testMultiplicacion2() throws Exception {
        System.out.println("multiplicacion 2");

        Matriz primera = new Matriz(6, 9);
        Matriz segunda = new Matriz(9, 2);

        Number[] m1 = {
            4, 0, 0, 4, 7, 3, 5, 0, 9, 
            4, 4, 2, 5, 9, 7, 9, 0, 6, 
            0, 5, 6, 6, 0, 9, 9, 1, 4, 
            0, 0, 1, 1, 0, 0, 9, 2, 3, 
            1, 7, 8, 8, 2, 4, 9, 0, 9, 
            5, 7, 5, 5, 9, 4, 3, 7, 0
        };
        
        Number[] m2 = {
            8, 3, 
            9, 9, 
            4, 7, 
            7, 8, 
            4, 5, 
            3, 7, 
            8, 0, 
            1, 7, 
            7, 5
        };

        primera.setMatriz(m1);
        segunda.setMatriz(m2);
        System.out.println(primera);
        System.out.println(segunda);

        Number[] expResult = {200.0, 145.0, 282.0, 226.0, 239.0, 225.0, 106.0, 44.0, 314.0, 269.0, 237.0, 275.0};
        //System.out.println(expResult);
        Matriz result = Matriz.multiplicar(primera, segunda);
        System.out.println(result);
        System.out.println("NUM MULTIPLICACIONES DE CELDAS: "+result.getMultiplicacions());
        Assert.assertArrayEquals(expResult, result.getM());
    }
    
    @Test
    public void testMultiplicacion3() throws Exception {
        System.out.println("multiplicacion 3");

        Matriz primera = new Matriz(2, 2);
        Matriz segunda = new Matriz(2, 2);

        Number[] m1 = {1.5, 2.3, 3.7, 4.1};
        Number[] m2 = {1.8, 0.1, 0.25, 7.77};

        primera.setMatriz(m1);
        segunda.setMatriz(m2);
        System.out.println(primera);
        System.out.println(segunda);

        System.out.println("Esta es solo de ejemplo, no tiene assertEquals debido a que el uso de decimales puede conllevar errores minúsculos.");
        Matriz result = primera.multiplicar(segunda);
        System.out.println(result);
        System.out.println("NUM MULTIPLICACIONES DE CELDAS: "+result.getMultiplicacions());
    }
    
    @Test
    @Ignore //Comentar/Quitar para ver el error.
    public void testMultiplicacion4() throws Exception {
        System.out.println("multiplicacion 4");

        Matriz primera = new Matriz(5, 7);
        Matriz segunda = new Matriz(3, 1);

        System.out.println("Esta deberá soltar error por tamaños incompatibles.");
        Matriz result = primera.multiplicar(segunda);
        System.out.println(result);
    }

}
