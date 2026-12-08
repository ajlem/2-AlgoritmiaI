package peak;

import java.awt.Point;

/**
 * Implementació Peak
 * 
 * @author Jiasheng y Antoni
 */
public class PeakImpl implements Peak {

    /**
    * Cerca el Peak en un array mitjançant una cerca binària/dicotòmica.
    * 
    * COMPLEXITAT: O(log n) ja que en cada iteració ens desfeim de la meitat 
    * d'elements de l'anterior iteració
    * 
    * PRECONDICIÓ: Q ≡ a != null ^ a.length >= 1 ^ a està ordenat
    * 
    * POSTCONDICIÓ: R ≡ a[esquerra] és el Peak
    * 
    *
    * @param a un array d'enters en el qual es realitzarà la cerca del Peak
    * @return un objecte Point que conté posició i valor del Peak. 
    *         La coordenada x conté el valor del Peak, i la coordenada y conté 
    *         la posició (índex) del Peak dins de l'array.
    *
    */
    @Override
    public Point peak(int[] a) { //Cerca binària/dicotòmica
        int esquerra = 0;
        int dreta = a.length - 1;

        while (esquerra < dreta) {
            int mitat = esquerra + (dreta - esquerra) / 2;

            if (a[mitat] < a[mitat + 1]) {
                // El peak es situa a la dreta
                esquerra = mitat + 1;
            } else {
                // Peak està o bé a l'esquerra o casualment a la meitat
                dreta = mitat;
            }
        }

        // En acabar, tant dreta com esquerra apunten al peak, aixi que per fer
        // el return podem emprar tant dreta com esquerra indistintament
        return new Point(a[esquerra],esquerra);
    }

    
}
