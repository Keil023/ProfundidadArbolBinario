package profundidadArbolBinario;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class NodoAB {

    private int dato;            // Valor almacenado en el nodo
    private NodoAB izquierdo;    // Referencia al subárbol izquierdo
    private NodoAB derecho;      // Referencia al subárbol derecho

    public NodoAB(int dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }
}
