public class ArbolBMas {

    // Atributos.
    private final int orden;
    private NodoArbolBMas raiz;

    // Constructor.
    public ArbolBMas(int orden) {
        this.orden = orden;
        this.raiz  = new NodoArbolBMas(true);
    }

    //  Insertar
    public void insertar(int llave, String valor) {
        // Si la raíz está llena, se divide antes de descender.
        if (raiz.getLlaves().size() == orden - 1) {
            NodoArbolBMas viejaRaiz = raiz;
            NodoArbolBMas nuevaRaiz = new NodoArbolBMas(false);
            NodoArbolBMas nuevoHijo = viejaRaiz.dividir(orden);
            int clavePromovida      = viejaRaiz.getUltimaClavePromovida();

            nuevaRaiz.getHijos().add(viejaRaiz);
            nuevaRaiz.getLlaves().add(clavePromovida);
            nuevaRaiz.getHijos().add(nuevoHijo);
            raiz = nuevaRaiz;
        }
        insertarNoLleno(raiz, llave, valor);
    }

    // Desciende hasta la hoja correcta dividiendo hijos llenos en el camino.
    private void insertarNoLleno(NodoArbolBMas nodo, int llave, String valor) {
        if (nodo.esHoja()) {
            nodo.insertarClave(llave, valor);
        } else {
            // Encontrar el índice del hijo adecuado
            int i = 0;
            while (i < nodo.getLlaves().size() && llave >= nodo.getLlaves().get(i)) i++;

            NodoArbolBMas hijo = nodo.getHijos().get(i);

            // Si el hijo está lleno, se divide antes de descender
            if (hijo.getLlaves().size() == orden - 1) {
                NodoArbolBMas nuevoHijo = hijo.dividir(orden);
                int clavePromovida     = hijo.getUltimaClavePromovida();

                nodo.getLlaves().add(i, clavePromovida);
                nodo.getHijos().add(i + 1, nuevoHijo);

                // Decidir hacia cuál de los dos hijos descender
                if (llave >= clavePromovida) i++;
            }
            insertarNoLleno(nodo.getHijos().get(i), llave, valor);
        }
    }


    //  BUSCAR  – devuelve el valor asociado a la llave, o null si no existe.
    public String buscar(int llave) {
        return buscarNodo(raiz, llave);
    }

    private String buscarNodo(NodoArbolBMas nodo, int llave) {
        if (nodo.esHoja()) {
            for (int i = 0; i < nodo.getLlaves().size(); i++) {
                if (nodo.getLlaves().get(i) == llave) return nodo.getDatos().get(i);
            }
            return null;
        }
        // Nodo interno: encontrar el hijo correcto.
        int i = 0;
        while (i < nodo.getLlaves().size() && llave >= nodo.getLlaves().get(i)) i++;
        return buscarNodo(nodo.getHijos().get(i), llave);
    }


    //  ELIMINAR  – eliminación sencilla (solo en la hoja, sin fusión de nodos)
    public boolean eliminar(int llave) {
        return eliminarNodo(raiz, llave);
    }

    private boolean eliminarNodo(NodoArbolBMas nodo, int llave) {
        if (nodo.esHoja()) {
            for (int i = 0; i < nodo.getLlaves().size(); i++) {
                if (nodo.getLlaves().get(i) == llave) {
                    nodo.getLlaves().remove(i);
                    nodo.getDatos().remove(i);
                    return true;
                }
            }
            return false; // Llave no encontrada.
        }
        // Nodo interno: descender al hijo correcto.
        int i = 0;
        while (i < nodo.getLlaves().size() && llave >= nodo.getLlaves().get(i)) i++;
        return eliminarNodo(nodo.getHijos().get(i), llave);
    }

    //  RECORRER  – imprime los siguientes n elementos a partir de una llave
    public void recorrer(int llave, int n) {
        NodoArbolBMas hoja = encontrarHoja(raiz, llave);

        // Posición de inicio dentro de la hoja.
        int i = 0;
        while (i < hoja.getLlaves().size() && hoja.getLlaves().get(i) < llave) i++;

        System.out.println("\n  Recorrido de " + n + " elemento(s) desde la llave " + llave + ":");
        int count = 0;
        boolean encontrado = false;

        while (hoja != null && count < n) {
            while (i < hoja.getLlaves().size() && count < n) {
                System.out.printf("    [%d] -> \"%s\"%n",
                        hoja.getLlaves().get(i), hoja.getDatos().get(i));
                i++;
                count++;
                encontrado = true;
            }
            hoja = hoja.getEnlace();
            i = 0;
        }

        if (!encontrado) System.out.println("  No se hallaron elementos a partir de esa llave.");
    }

    // Desciende hasta la hoja donde debería estar la llave dada.
    private NodoArbolBMas encontrarHoja(NodoArbolBMas nodo, int llave) {
        if (nodo.esHoja()) return nodo;
        int i = 0;
        while (i < nodo.getLlaves().size() && llave >= nodo.getLlaves().get(i)) i++;
        return encontrarHoja(nodo.getHijos().get(i), llave);
    }


    //  IMPRIMIR ÁRBOL
    public void imprimirArbol() {
        System.out.println();
        imprimirNodo(raiz, "", true);
    }

    private void imprimirNodo(NodoArbolBMas nodo, String ind, boolean esUltimo) {
        System.out.println(ind + "+- "
                + (nodo.esHoja() ? "HOJA    " : "INTERNO ")
                + nodo.getLlaves()
                + (nodo.esHoja() ? " datos=" + nodo.getDatos() : ""));
        ind += esUltimo ? "   " : "|  ";
        for (int i = 0; i < nodo.getHijos().size(); i++) {
            imprimirNodo(nodo.getHijos().get(i), ind, i == nodo.getHijos().size() - 1);
        }
    }
}