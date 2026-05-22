package profundidadArbolBinario;

public class ArbolBinario {

    private NodoAB raiz;   // Nodo raíz del árbol

    public ArbolBinario() {
        this.raiz = null;
    }

        //  Metodo Insertar=

     // Inserta un nuevo dato en el árbol manteniendo el orden de árbol binario de búsqueda (menores a la izquierda,
     //mayores a la derecha).@param dato valor entero a insertar
    public void insertar(int dato) {
        this.raiz = insertarRecursivo(this.raiz, dato);
    }

    private NodoAB insertarRecursivo(NodoAB nodo, int dato) {
        // Caso base: si la posición está vacía, creamos el nodo aquí.
        if (nodo == null) {
            return new NodoAB(dato);
        }

        // Caso recursivo: comparamos para decidir el lado.
        if (dato < nodo.getDato()) {
            nodo.setIzquierdo(insertarRecursivo(nodo.getIzquierdo(), dato));
        } else if (dato > nodo.getDato()) {
            nodo.setDerecho(insertarRecursivo(nodo.getDerecho(), dato));
        }
        // Si dato == nodo.getDato(), no insertamos duplicados.

        return nodo;
    }

    // ===== Metodo altura =====
    public int altura() {
        return alturaRecursiva(this.raiz);
    }


    private int alturaRecursiva(NodoAB nodo) {
        // Caso base: un nodo nulo no aporta altura.
        if (nodo == null) {
            return 0;
        }

        // Calculamos la altura de cada subárbol.
        int alturaIzquierda = alturaRecursiva(nodo.getIzquierdo());
        int alturaDerecha   = alturaRecursiva(nodo.getDerecho());

        // Tomamos la mayor de las dos y sumamos 1 (el nodo actual).
        return 1 + Math.max(alturaIzquierda, alturaDerecha);
    }

    // metodo auxiliar para mostrar el arbol

    public void imprimir() {
        imprimirRecursivo(this.raiz, 0);
    }

    private void imprimirRecursivo(NodoAB nodo, int nivel) {
        if (nodo == null) return;

        // Imprimimos primero el subárbol derecho (aparecerá arriba).
        imprimirRecursivo(nodo.getDerecho(), nivel + 1);

        // Indentación según el nivel.
        for (int i = 0; i < nivel; i++) {
            System.out.print("    ");
        }
        System.out.println(nodo.getDato());

        // Luego el subárbol izquierdo (aparecerá abajo).
        imprimirRecursivo(nodo.getIzquierdo(), nivel + 1);
    }

    // ===== GETTER DE LA RAÍZ =====
    public NodoAB getRaiz() {
        return raiz;
    }
}