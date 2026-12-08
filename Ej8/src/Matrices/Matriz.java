package Matrices;

/**
 * "Matriz" representa una matriz numérica con un número de filas y columnas.
 * Puede almacenar elementos numéricos y realizar multiplicaciones de matrices.
 *
 * @author Antoni y Jiasheng
 */
public class Matriz {

    Number[] m;  //Number es la clase padre del resto de clases de números
    int filas;
    int columnas;
    private int multiplicacions=0; //Solo es relevante en la matriz resultado de la multiplicación

    /**
     * Constructor de la clase Matriz que crea una nueva matriz con el 
     * número de filas y columnas dado por parámetro.
     *
     * @param filas    El número de filas de la matriz.
     * @param columnas El número de columnas de la matriz.
     */
    public Matriz(int filas, int columnas){
        this.filas = filas;
        this.columnas = columnas;
        m= new Double[filas*columnas];
    }

    /**
     * Establece los elementos de la matriz a partir de un array de Numbers.
     *
     * @param m Array de Numbers que representa la matriz.
     * @throws MatrizIncorrecta Si el tamaño del array dado no coincide con el 
     * requerido
     */
    public void setMatriz(Number[] m) throws MatrizIncorrecta {
        if (m.length!=this.m.length){
            throw new MatrizIncorrecta();
        }
        this.m = m;
    }   

    /**
     * Obtiene el array de Numbers que representa la matriz.
     *
     * @return El array de Numbers que representa la matriz.
     */
    public Number[] getM() {
        return m;
    }

    /**
     * Obtiene el número de filas de la matriz.
     *
     * @return El número de filas de la matriz.
     */
    public int getFilas() {
        return filas;
    }

    /**
     * Obtiene el número de columnas de la matriz.
     *
     * @return El número de columnas de la matriz.
     */
    public int getColumnas() {
        return columnas;
    }
    
    /**
     * Establece el número de multiplicaciones realizadas en la matriz 
     * (solo relevante en la matriz resultado de una multiplicación).
     *
     * @param mult El número de multiplicaciones.
     */
    public void setMultiplicacions(int mult){
        multiplicacions = mult;
    }
    
    /**
     * Obtiene el número de multiplicaciones realizadas en la matriz 
     * (solo relevante en la matriz resultado de una multiplicación).
     *
     * @return El número de multiplicaciones.
     */
    public int getMultiplicacions(){
        return multiplicacions;
    }
    
    /**
     * Establece el elemento en la fila y columna especificadas 
     * con el Number especificado.
     *
     * @param fil La fila en la que se va a poner
     * @param col La columna en la que se va a poner.
     * @param num El valor numérico a poner.
     */
    public void setElemento(int fil, int col, Number num) {
        int index = ((fil - 1) * columnas) + (col - 1);
        m[index] = num;
    }

    /**
     * Obtiene el elemento en la fila y columna especificadas.
     *
     * @param fila La fila de la que se quiere obtener el elemento
     * @param col  La columna de la que se quiere obtener el elemento
     * @return Elemento en esa fila y columna
     */
    public Number getElemento(int fila, int col) {
        int index = ((fila - 1) * columnas) + (col - 1);
        return m[index];

    }

    /**
     * Clase interna que representa una excepción personalizada 
     * para matrices incorrectas.
     */
    public static class MatrizIncorrecta extends Exception {
        /**
         * Constructor de la excepción MatrizIncorrecta con un mensaje 
         * por defecto.
         */
        public MatrizIncorrecta() {
            super("MATRIZ INCORRECTA.");
        }
        /**
         * Constructor de la excepción MatrizIncorrecta 
         * que permite un mensaje personalizado.
         *
         * @param mensaje El mensaje de error personalizado.
         */
        public MatrizIncorrecta(String mensaje) {
            super(mensaje);
        }

    }
    
    /**
    * Realiza la multiplicación de la matriz actual (this) con otra matriz (m2).
    * El método crea una nueva matriz como resultado y realiza la multiplicación
    * de matrices. Lanza una excepción MatrizIncorrecta si las dimensiones de 
    * las matrices no son adecuadas para la multiplicación.
    * 
    * Independientemente de qué tipo sean las matrices de origen, devuelve una
    * matriz que usa tipo Double.
    * 
    * COMPLEJIDAD: O(filas primera * columnas segunda * columnas primera) debido 
    * al bucle de  filas y columnas. Coincide con el número de 
    * multiplicaciones calculadas.
    *
    * @param m2 La matriz con la que se va a multiplicar la matriz actual.
    * @return La matriz resultante de la multiplicación.
    * @throws MatrizIncorrecta Si las dimensiones de ambas matrices no son 
    * permitidas.
    */
    public Matriz multiplicar(Matriz m2) throws MatrizIncorrecta {
        if (this.columnas != m2.filas) {
            throw new MatrizIncorrecta("Dadas las dimensiones de ambas matrices, no se pueden multiplicar.");
        }

        Matriz result = new Matriz(this.filas, m2.columnas);

        for (int i = 1; i <= this.filas; i++) {
            for (int j = 1; j <= m2.columnas; j++) {
                Number suma = 0.0;

                for (int k = 1; k <= this.columnas; k++) {
                    Number a = this.getElemento(i, k).doubleValue();
                    Number b = m2.getElemento(k, j).doubleValue();
                    suma = suma.doubleValue() + a.doubleValue() * b.doubleValue();
                    result.multiplicacions++; //Sumador
                }

                result.setElemento(i, j, suma);
            }
        }

        return result;
    }
    
    /**
    * Realiza la multiplicación de la matrizA con otra matriz matrizB
    * El método crea una nueva matriz como resultado y realiza la multiplicación
    * de matrices. Lanza una excepción MatrizIncorrecta si las dimensiones de 
    * las matrices no son adecuadas para la multiplicación.
    * 
    * Independientemente de qué tipo sean las matrices de origen, devuelve una
    * matriz que usa tipo Double
    * 
    * COMPLEJIDAD: O(filas primera * columnas segunda * columnas primera) debido 
    * al bucle de  filas y columnas. Coincide con el número de 
    * multiplicaciones calculadas.
    *
    * @param matrizA La matriz primera.
    * @param matrizB La matriz segunda
    * @return La matriz resultante de la multiplicación.
    * @throws MatrizIncorrecta Si las dimensiones de ambas matrices no son 
    * compatibles.
    */
    public static Matriz multiplicar(Matriz matrizA, Matriz matrizB) throws MatrizIncorrecta {
        if (matrizA.columnas != matrizB.filas) {
            throw new MatrizIncorrecta("Dadas las dimensiones de ambas matrices, no se pueden multiplicar.");
        }

        Matriz result = new Matriz(matrizA.filas, matrizB.columnas);

        for (int i = 1; i <= matrizA.filas; i++) {
            for (int j = 1; j <= matrizB.columnas; j++) {
                Number suma = 0.0;

                for (int k = 1; k <= matrizA.columnas; k++) {
                    Number a = matrizA.getElemento(i, k).doubleValue();
                    Number b = matrizB.getElemento(k, j).doubleValue();
                    suma = suma.doubleValue() + a.doubleValue() * b.doubleValue();
                    result.multiplicacions++; //Sumador
                }

                result.setElemento(i, j, suma);
            }
        }

        return result;
    }
    
    /**
    * Devuelve la matriz en forma de String formateado, demanera que cada 
    * elemento de la matriz se separa por tabulaciones y se utilizan disitntas 
    * líneas para separar filas.
    *
    * @return Matriz representada en formato String
    */
    @Override
    public String toString() {
        String result = "";
        String tab = "\t";
        String intro = "\n";
        
        //Construimos el String de la matriz
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                result+= m[(i * columnas) + j].toString()+tab;
            }
            result+=intro;
        }
        
        return result;
    }
    
}
