package profundidadArbolBinario;

public class Main {

    public static void main(String[] args) {

        // 1) Creamos el árbol vacío
        ArbolBinario arbol = new ArbolBinario();

        System.out.println("Altura de un árbol vacío: " + arbol.altura());
        // Resultado esperado: 0

        // 2) Insertamos varios valores
        int[] valores = {75, 50, 60, 45, 65, 23, 80};
        for (int v : valores) {
            arbol.insertar(v);
        }

        // 3) Mostramos el árbol en consola
        System.out.println("\nÁrbol generado (girado 90° a la izquierda):");
        arbol.imprimir();

        // 4) Calculamos la altura
        System.out.println("\nAltura máxima del árbol: " + arbol.altura());
        // Resultado esperado: 4
    }
}