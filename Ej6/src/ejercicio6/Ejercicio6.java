package ejercicio6;

/**
 * La clase Ejercicio6 muestra brevemente el uso de la clase Conjunto y sus métodos.
 * Para tests más rigurosos, consultar los tests implementados con JUnit
 * @author Jiasheng Liu y Antoni Jaume
 */
public class Ejercicio6 {

    /**
     * Método principal que realiza pruebas utilizando la clase Conjunto.
     * @param args the command line arguments
     * Si sale posicion = -1 entonces implica que no se encuentra el elemento en el conjunto. 
     */
    public static void main(String[] args) {
        Conjunto<Integer> conjunto = new Conjunto<>();
        conjunto.crearConjuntoAleatorio(Integer.class,7);

        System.out.println(conjunto.toString());
        System.out.println("indice retornado = " + conjunto.cercaDicotomica(9));
        Conjunto<String> conjunto2 = new Conjunto<>();
        conjunto2.crearConjuntoAleatorio(String.class,5);
        conjunto2.add("gg");
        conjunto2.sortElems();
        System.out.println(conjunto2.toString());
        
        System.out.println("indice return = " + conjunto2.cercaDicotomica("gg"));
        
        System.out.println("\n ~~ Para pruebas más rigurosas, consultar la clase de tests ConjuntoTest.java ~~ ");
    }

}
