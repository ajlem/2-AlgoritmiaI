package ejercicio7;

/**
 * Clase main que contiene algunas pruebas con la clase LlistaReferencia.
 * 
 * @author Jiasheng y Antoni
 */
public class Ejercicio7 {

    /**
     * Clase main. Hacemos algunas pruebas con LlistaReferencia.
     *
     * @param args Argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        // Algunas pruebas con la LlistaReferencia
        LlistaReferencia<Integer> lista = new LlistaReferencia<>();

        lista.add(1);
        lista.add(2);
        lista.add(3);

        System.out.println("¿La lista contiene el elemento 2? " + lista.contains(2)+ "   [[resultado esperado: TRUE]]");

        lista.remove(2);

        System.out.println("¿La lista está vacía? " + lista.isEmpty() + "   [[resultado esperado: FALSE]]");

        lista.clear();

        System.out.println("¿La lista está vacía tras borrar todos los elementos? " + lista.isEmpty() + "   [[resultado esperado: TRUE]]");
    }
    
}
