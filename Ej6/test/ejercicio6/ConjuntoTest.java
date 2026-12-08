package ejercicio6;

import ejercicio6.Conjunto;
import java.util.ArrayList;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Clase de pruebas para la clase Conjunto.
 * @author Jiasheng Liu y Antoni Jaume
 */
public class ConjuntoTest {
    /**
     * Constructor vacío
     */
    public ConjuntoTest() { }

    @BeforeClass
    public static void setUpClass() throws Exception {
        // Antes de ejecutar todas las pruebas en la clase
    }   

    @AfterClass
    public static void tearDownClass() throws Exception {
        // Después de ejecutar todas las pruebas en la clase
    }

    @Before
    public void setUp() throws Exception {
        // Antes de cada prueba
    }

    @After
    public void tearDown() throws Exception {
        // Después de cada prueba
    }

    /**
     * Test básico para obtener la posición de un elemento en el conjunto.
     * También verifica si el método funciona correctamente al no encontrar el elemento.
     */
    @Test
    public void testObtenerPosicion() {
        System.out.println("--- testObtenerPosicion() ---");
        Conjunto conjunto = new Conjunto<Integer>(); 
        //Así que con el arr meto los valores que quiero al conjunto. 

        System.out.println("Obtener si existe y en qué posición está");
        ArrayList<Integer> arr = new ArrayList<>();

        //Valores que quiero probar: 
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);

        //Configurar el conjunto 
        conjunto.setElementos(arr);

        assertEquals(-1, conjunto.cercaDicotomica(6)); //Debe devolver -1 porque no se encuentra el elemento
        assertEquals(1, conjunto.cercaDicotomica(2)); //Debe devolver 1 porque el '2' se encuentra en posición 1. 
        System.out.println("--------------------------");
    }
    
    /**
     * Comprobar si funciona con una clase que implementa compareTo().
     * En este caso, la clase PersonaComparable
     */
    @Test
    public void testPersonaComparable() {
        System.out.println("--- testPersonaComparable() ---");
        // PersonaComparable implementa Comparable, y se compara por edad
        PersonaComparable pers1 = new PersonaComparable("niño",10);
        PersonaComparable pers2 = new PersonaComparable("estudiante",20);
        PersonaComparable pers3 = new PersonaComparable("profesor",40);
        
        Conjunto conjunto = new Conjunto<PersonaComparable>();
        
        //Añadimos elementos de manera *NO* ordenada
        conjunto.add(pers2);
        conjunto.add(pers3);
        conjunto.add(pers1);
        conjunto.sortElems(); //Ordenamos
        
        System.out.println("Probamos si los elementos <PersonaComparable> están ordenados");
        //Si ha funcionado, entonces los elementos estarán ordenados ascendendientemente
        assertEquals(0, conjunto.cercaDicotomica(pers1));
        assertEquals(1, conjunto.cercaDicotomica(pers2));
        assertEquals(2, conjunto.cercaDicotomica(pers3));
        System.out.println("--------------------------");
    }
    
    /**
     * Testear si cumple la pre-condition que no es nulo (al menos un elemeneto)
     * y que esté ordenado.
     */
    @Test
    public void testPrecondition() {
        System.out.println("--- testPrecondition() ---");
        Conjunto conjunto = new Conjunto<Integer>();
        System.out.println("1. Testear si NO contiene null");
        assertFalse(conjunto.getElementos() == null);

        System.out.println("2. Testear si está ordenado");
        //Valores que quiero probar: 
        conjunto.add(1);
        conjunto.add(7);
        conjunto.add(3);
        conjunto.add(6);
        conjunto.add(5);
        conjunto.sortElems(); //Si se comenta esta línea, no estará ordenado y por tanto dará Assert Error

        boolean ordenado = true;
        for (int i = 0; i < conjunto.tam() - 1; i++) {
            ordenado = (conjunto.getElem(i).compareTo(conjunto.getElem(i + 1)) <= 0); //Ordena es false si arr.get(i+1) es mayor o igual que arr.get(i);
            if(ordenado==false){break;}
        }
        assertTrue(ordenado == true); //El boolean ordenado debe dar falso para que la assertation estable. 
        System.out.println("--------------------------");
    }

    /**
     * Testear si cumple la post-condition que:
     * 1. Devolver -1 si no se encuentra el elemento
     * 2. Si existe, devolver su posición numérica
     * 3. El elemento de entrada no se modifica
     */
    @Test
    public void testPostcondition() {
        System.out.println("--- testPostcondition() ---");
        System.out.println("1. Devolver -1 si no se encuentra el elemento");
        Conjunto conjunto = new Conjunto<Integer>();
        conjunto.add(2);
        conjunto.add(4);
        conjunto.add(6);
        conjunto.add(8);
        conjunto.add(10);
        conjunto.sortElems(); //No haría falta porque lo hemos creado ya ordenado
        Conjunto conjunto_original1 = conjunto; //Referencia
        Conjunto conjunto_original2 = new Conjunto<Integer>(); //Copia elementos
        conjunto_original2.setElementos(conjunto.getElementos());
        
        assertEquals(-1, conjunto.cercaDicotomica(5)); //Debe devolver -1 porque no se encuentra el elemento
        
        System.out.println("2. Si existe, devolver su posición numérica");
        Conjunto conjunto2 = new Conjunto<>();
        assertEquals(4, conjunto.cercaDicotomica(10)); //Debe devolver 4, la posición dele elemento
        
        System.out.println("3. El elemento de entrada no se modifica");
        assertEquals(conjunto_original1, conjunto); //Coinciden por referencia?
        assertEquals(conjunto_original1.getElementos(), conjunto.getElementos()); //Coinciden sus ArrayList?
        System.out.println("--------------------------");
    }

}
