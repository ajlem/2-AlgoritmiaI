package Busqueda;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.Ignore;

/**
 * Pruebas búsqueda
 * 
 * @author Jiasheng y Antoni
 */
public class BusquedaIT {
    private Integer[] conjunto;
    private Integer[] valoresBuscar;
    private final String[] cFrase = new String[]{
        "\nUsando el valor n=", // n
        " en la función ", // nombre_función
        " los resultados han sido:\nResultado búsqueda: ", // [0]
        "\nNúmero consultas: " //[1]
    };
    
    public BusquedaIT() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
        int n = 1000000; // 10^6
        conjunto = generarConjuntOrdenat(n);
        valoresBuscar = new Integer[]{0,100000,10000000};
    }
    
    @After
    public void tearDown() {
    }
    
    // Funció per generar el conjunt ordenat
    private Integer[] generarConjuntOrdenat(int n) {
        Integer[] conjunt = new Integer[n];
        for (int i = 0; i < n; i++) {
            conjunt[i] = i;
        }
        return conjunt;
    }

    /**
     * Test of cercaLineal method, of class Busqueda.
     */
    @Test
    public void testCercaLineal() {
        String nombreFuncion = "cercaLineal()";
        System.out.println("\n--- "+nombreFuncion+" ---");
        for(int i=0;i<3;i++){
            int[] res = Busqueda.cercaLineal(conjunto, valoresBuscar[i]);
            System.out.println(cFrase[0]+valoresBuscar[i]
                                +cFrase[1]+nombreFuncion
                                +cFrase[2]+res[0]
                                +cFrase[3]+res[1]+"\n"
            );
        }
        System.out.println("-----------------------");
    }

    /**
     * Test of cercaDicotomica method, of class Busqueda.
     */
    @Test
    public void testCercaDicotomica() {
        String nombreFuncion = "cercaDicotomica()";
        System.out.println("\n--- "+nombreFuncion+" ---");
        for(int i=0;i<3;i++){
            int[] res = Busqueda.cercaDicotomica(conjunto, valoresBuscar[i]);
            System.out.println(cFrase[0]+valoresBuscar[i]
                                +cFrase[1]+nombreFuncion
                                +cFrase[2]+res[0]
                                +cFrase[3]+res[1]+"\n"
            );
        }
        System.out.println("-----------------------");
    }

    /**
     * Test of rCercaDicotomica method, of class Busqueda.
     */
    @Test
    public void testRCercaDicotomica() {
        String nombreFuncion = "rCercaDicotomica()";
        System.out.println("\n--- "+nombreFuncion+" ---");
        for(int i=0;i<3;i++){
            int[] res = Busqueda.rCercaDicotomica(conjunto, valoresBuscar[i]);
            System.out.println(cFrase[0]+valoresBuscar[i]
                                +cFrase[1]+nombreFuncion
                                +cFrase[2]+res[0]
                                +cFrase[3]+res[1]+"\n"
            );
        }
        System.out.println("-----------------------");
    }
    
    
    /* -------------------------- */
    /**
     * Test of rCercaLineal method, of class Busqueda.
     */
    @Test
    @Ignore //Comentar esta línea para probar el stack overflow
    public void testRCercaLineal() {
        String nombreFuncion = "rCercaLineal()";
        System.out.println("\n--- "+nombreFuncion+" ---");
        for(int i=0;i<3;i++){
            int[] res = Busqueda.rCercaLineal(conjunto, valoresBuscar[i]);
            System.out.println(cFrase[0]+valoresBuscar[i]
                                +cFrase[1]+nombreFuncion
                                +cFrase[2]+res[0]
                                +cFrase[3]+res[1]+"\n"
            );
            
            //Si se hace con el otro método que colapsa más tarde
            /*int busq = Busqueda.rCercaLineal(conjunto, valoresBuscar[i]);
            int[] res = new int[]{busq,Busqueda.getContadorCL()};
            System.out.println(cFrase[0]+valoresBuscar[i]
                                +cFrase[1]+nombreFuncion
                                +cFrase[2]+res[0]
                                +cFrase[3]+res[1]+"\n"
            );*/
        }
        System.out.println("-----------------------");
    }
    
}
