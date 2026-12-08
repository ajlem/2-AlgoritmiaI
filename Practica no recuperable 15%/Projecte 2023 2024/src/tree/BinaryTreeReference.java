package tree;

/**
 *
 * @author antoni
 * @author Jiasheng y Antoni
 */
public class BinaryTreeReference<E extends Comparable<E>> implements BinaryTree<E> {
    private Node<E> root; //Nodo raíz

    /**
     * Classe interna Node
     */
    private class Node<E> {
        E elem;
        Node<E> izq;
        Node<E> dcha;

        public Node(E elem) {
            this.elem = elem;
            this.izq = null;
            this.dcha = null;
        }
    }

    /**
     * Indica si l'arbre és buit
     * @return el booleà indica si l'arbre és buit o no
     */
    @Override
    public boolean isEmpty() {
        return root == null; //Está vacío si null
    }

    /**
     * Inserta l'element e dins l'arbre. Si l'element ja és dins l'arbre 
     * no fa res. Per decidir on insertar, comença per l'arrel. Si l'element és
     * més petit mira el subarbre esquerre, si és més gran el subarbre dret. 
     * Així recursivament fins arribar a la fulla on ha d'insertar.
     * 
     * COMPLEXITAT: O(n), on n representa la longitud de la branca on s'inserta,
     * ja que s'ha d'insertar al final de dita branca.
     * 
     * @param e Element a insertar
     */
    @Override
    public void insert(E e) {
        root = insertRecursiu(root, e);
    }

    //Mètode auxiliar per insert() ==> format RECURSIU
    private Node<E> insertRecursiu(Node<E> root, E e) {
        if (root == null) {
            // Crea un nuevo nodo con el elemento e y lo devuelve como el nuevo nodo root
            root = new Node<>(e);
            return root;
        }

        if (e.compareTo(root.elem) < 0) {
            // Si el elemento es menor que el nodo actual, se inserta en el subárbol izquierdo
            root.izq = insertRecursiu(root.izq, e);
        } else if (e.compareTo(root.elem) > 0) {
            // Si el elemento es mayor que el nodo actual, se inserta en el subárbol derecho
            root.dcha = insertRecursiu(root.dcha, e);
        }

        return root;
    }

    /**
     * Indica si l'element e forma part de l'arbre
     * 
     * COMPLEXITAT: O(n), on n representa la longitud de la branca on es torba,
     * ja que en el pitjor cas hem de mirar tota la branca fins trobar-ho.
     * 
     * @param e element que comprova si forma part de l'arbre
     * @return true si e forma part de l'arbre, false en cas contrari
     */
    @Override
    public boolean contains(E e) {
        return containsRecursiu(root, e);
    }

    //Mètode auxiliar per contains() ==> format RECURSIU
    private boolean containsRecursiu(Node<E> root, E e) {
        if (root == null) {
            // Si se alcanza un nodo null, e no está en el árbol
            return false;
        }

        if (e.equals(root.elem)) {
            // Si e es igual al dato en el nodo actual, existe ergo contiene
            return true;
        }

        if (e.compareTo(root.elem) < 0) {
            // Si  e es menor que el nodo actual, busca en el subárbol izquierdo
            return containsRecursiu(root.izq, e);
        } else {
            // Si e es mayor, busca en el subárbol derecho
            return containsRecursiu(root.dcha, e);
        }
    }

    /**
     * Indica la longitud de la branca més llarga de l'arbre
     * 
     * COMPLEXITAT: O(n), on n representa la longitud de la branca més llarga,
     * ja que hem d'iterar tantes vegades com elements té la branca mes llarga.
     * 
     * 
     * @return la longitud de la branca més llarga de l'arbre.
     */
    @Override
    public int longestBranch() {
        int rec = longestBranchRecursiu(root) - 1;
        if(rec<0){return 0;} else {return rec;}
    }

    //Mètode auxiliar per longestBranch() ==> format RECURSIU
    private int longestBranchRecursiu(Node<E> root) {
        if (root == null) {
            return 0; //Nodo null, longitud 0
        }

        // Calculamos longitudes respectivamente de las ramas izquierda y derecha 
        // y devolvemos la máxima
        int izqLength = longestBranchRecursiu(root.izq);
        int dchaLenght = longestBranchRecursiu(root.dcha);

        return 1 + Math.max(izqLength, dchaLenght);
    }

    /**
     * Donar un element e, es retorna el pare/mare d'aquest element. L'element e
     * ha d'estar dins l'arbre. Si l'element és l'arrel o no està dins l'arbre
     * ha de retornar null.
     * 
     * COMPLEXITAT: O(n), on n representa la distància de la fulla fins al node
     * "mare".
     * 
     * @param e element del qual es vol obtenir el pare/mare
     * @return retorna el pare/mare de l'element e en l'arbre. 
     */
    @Override
    public E getMother(E e) {
        return getMotherRecursiu(root, e, null);
    }
    
    //Mètode auxiliar per getMotherRecursiu() ==> format RECURSIU
    private E getMotherRecursiu(Node<E> root, E e, Node<E> parent) {
        if (root == null) {
            // Si se alcanza un nodo nulo, no hay nodo madre y retornamos null
            return null;
        }

        if (root.elem.equals(e)) {
            // Si se encuentra e, devolvemos, si existe, el elem del nodo madre
            if (parent != null) {return parent.elem;} else {return null;}
        }

        if (e.compareTo(root.elem) < 0) {
            // Si e < que el nodo actual, buscamos en subárbol izq
            return getMotherRecursiu(root.izq, e, root);
        } else {
            // Si e > que el nodo actual, buscamos en subárbol dcho
            return getMotherRecursiu(root.dcha, e, root);
        }
    }

    /**
     * Retorna l'element que està a l'arrel de l'arbre. Si és un arbre buit ha 
     * retornar null
     * 
     * COMPLEXITAT: O(1) ja que només comprova si és null o no
     * 
     * @return element que està a l'arrel de l'arbre. Si és un arbre buit ha 
     * retornar null
     */
    @Override
    public E getRoot() {
        if (root != null) {return root.elem; } else { return null;}
    }
}
