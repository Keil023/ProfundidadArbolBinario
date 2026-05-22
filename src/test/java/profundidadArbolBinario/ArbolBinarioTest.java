package profundidadArbolBinario;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ArbolBinarioTest {

    private ArbolBinario arbolBinario;

    @Before
    public void inicializar() {
        arbolBinario = new ArbolBinario();
    }


    @Test
    public void testAltura() {
        // Arbol vacio tiene altura 0
        assertEquals("Altura de ArbolBinario vacio deberia ser 0", 0,
                arbolBinario.altura());

        // Arbol con 1 nodo tiene altura 1
        arbolBinario.insertar(9);
        assertEquals("Altura con raiz deberia ser 1", 1,
                arbolBinario.altura());

        // Insertar hijos aumenta la altura
        arbolBinario.insertar(10);
        arbolBinario.insertar(8);
        assertEquals("Altura deberia ser 2", 2,
                arbolBinario.altura());

        // Aumento mas de un lado para incrementar la altura
        arbolBinario.insertar(6);
        arbolBinario.insertar(7); // Profundidad maxima aqui (altura 4)
        assertEquals("Altura maxima deberia ser 4", 4,
                arbolBinario.altura());
    }


    @Test
    public void testInsertar() {
        // Al insertar, la raiz ya no es null
        arbolBinario.insertar(50);
        assertNotNull("La raiz no deberia ser null despues de insertar",
                arbolBinario.getRaiz());

        // El primer valor insertado se vuelve la raiz
        assertEquals("La raiz deberia ser 50", 50,
                arbolBinario.getRaiz().getDato());

        // Insertar valor menor va a la izquierda
        arbolBinario.insertar(30);
        assertEquals("El 30 deberia estar a la izquierda de la raiz", 30,
                arbolBinario.getRaiz().getIzquierdo().getDato());

        // Insertar valor mayor va a la derecha
        arbolBinario.insertar(70);
        assertEquals("El 70 deberia estar a la derecha de la raiz", 70,
                arbolBinario.getRaiz().getDerecho().getDato());
    }


    @Test
    public void testArbolVacio() {
        // Cuando se crea el arbol, la raiz es null
        assertNull("La raiz deberia ser null en un arbol vacio",
                arbolBinario.getRaiz());

        // La altura de un arbol vacio es 0
        assertEquals("Altura de arbol vacio deberia ser 0", 0,
                arbolBinario.altura());
    }
}