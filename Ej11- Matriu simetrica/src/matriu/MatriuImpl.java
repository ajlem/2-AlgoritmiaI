package matriu;

/**
 *
 * @author antoni
 * @author Jiasheng y Antoni
 * @param <E>
 */
public class MatriuImpl<E extends Comparable<E>> implements Matriu<E> {

    private E matriu[];
    private int rows;
    private int cols;
    
    /**
     * Es crea una matriu representada en un array per files
     *
     * @param cols
     * @param rows
     */
    public MatriuImpl(int rows, int cols) { 
        this.matriu = (E[]) new Comparable[cols * rows];
        this.cols = cols;
        this.rows = rows;
    }

    /**
     * Es crea una matriu representada en un array per files
     *
     * @param matriu
     * @param cols
     * @param rows
     */
    public MatriuImpl(E[] matriu, int rows, int cols) {
        this.matriu = (E[]) new Comparable[cols * rows];
        System.arraycopy(matriu, 0, this.matriu, 0, matriu.length);
        this.cols = cols;
        this.rows = rows;
    }

    @Override
    public void set(E e, int row, int col) {
        matriu[row*cols+col] = e;
    }

    @Override
    public E get(int row, int col) {
        return matriu[row*cols+col];
    }

    /**
     * Algoritme recursiu per comprovar si la matriu es simètrica
     * 
     * Complexitat: O(rows*cols) o O(n^2) on 'n' és indistintament rows/cols***
     * ***Explicació: Si la matriu no es simètrica ja que rows!=cols, no itera més
     * En el cas en que sí que té que iterar, ho farà rows*cols vegades, però com
     * en el cas simètric són valors iguals, podem simplificar com rows=cols=n
     * i per tant O(rows*cols)=O(n*n)=O(n^2)
     * 
     * **Relació amb arbre binari: un arbre binari típic té complexitat O(n) on
     * n és el nombre de nodes (fulles), ja que recorr com a màxim un nombre n
     * de fulles. Aquí, en certa manera també miram com a màxim el total de elements.
     * Però, com hi ha un toital de rows*cols elements, i les matrius simètriques 
     * necessariament són rows=cols=n acabam obtenint O(n^2)
     * 
     * PRECONDICIÓ: matriu!=null ∧ rows>=0 ∧ cols>=0 ∧ size(matriu)=rows*cols
     * POSTCONDICIÓ: result=true (*si la matriu és simètrica)
     * 
     * ANÀLISI DE CASOS:
     * - Cas 1: Comprovam si la matriu té el mateix nombre de files i columnes.
     *  Si no coincideixen, no pot ser simètrica.
     * - Cas 2: Fi de la matriu (i==rows). Si hem arribat al final de la matriu
     * recursivament sense haver trobat discrepàncies, és simètrica
     * - Cas 3: No hem arribat al final de la matriu, però no podem assegurar
     * que sigui true ni false. Continuam executant cridades recursives.
     * 
     * @return true si simètric, false si no
     */
    @Override
    public boolean isSymmetricalRecursiu() {
        // Cas 1: Comprovam si la matriu té el mateix nombre de files i columnes.
        if (rows != cols) {
            return false; // No pot ser simètrica
        }

        // Iniciam la crida recursiva
        return isSymmetricalRecursiu(0, 0);
    }

    private boolean isSymmetricalRecursiu(int i, int j) {
        // Cas 2: Fi de la matriu (i==rows). Si hem arribat al final de la matriu
        // recursivament sense haver trobat discrepàncies, és simètrica y compleix 
        // la postcondició
        if (i == rows) {
            return true; // És simètrica
        }

        // Cas 3: No hem arribat al final de la matriu, però no podem assegurar
        // que sigui true ni false. Continuam executant cridades recursives.
        if (!matriu[i * cols + j].equals(matriu[j * cols + i])) {
            return false; // La matriz NO es simétrica
        }

        // Comprovam si encara podem avançar a la següent columna
        if (j + 1 < cols) {
            // Continuam amb la mateixa fila, següent columna
            return isSymmetricalRecursiu(i, j + 1);
        } else {
            // Hem arribat al final de la fila, anam a la següent fila amb la primera columna
            return isSymmetricalRecursiu(i + 1, 0);
        }
    }

    /**
     * Algorisme iteratiu per comprovar si la matriu es simètrica
     * 
     * Complexitat: mateixa que la versió recursiva
     * Precondició i postcondició: mateixes que la versió recursive
     * 
     * @return true si simètric, false si no
     */
    @Override
    public boolean isSymmetricalIteratiu() {
        if (rows != cols) {
            return false; // Las matrices no cuadradas no son simétricas
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (!matriu[i * cols + j].equals(matriu[j * cols + i])) {
                    return false; // Verificar a lo largo de la diagonal principal
                }
            }
        }

        return true; // Todos los elementos correspondientes son iguales
    }
    
    @Override
    public String toString() { //toString() adicional para poder visualizar más facilmente las matrices
        String matrix = "";
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix += get(i, j) + " ";
            }
            matrix+="\n";
        }
        return matrix;
    }
}
