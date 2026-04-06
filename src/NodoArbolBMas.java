import java.util.ArrayList;
import java.util.List;

public class NodoArbolBMas {

    // Atributos.
    private boolean esHoja;
    private List<Integer> llaves;
    private List<NodoArbolBMas> hijos;   // Siempre vacía en hojas.
    private List<String> datos;          // Solo en hojas; null en nodos internos.
    private NodoArbolBMas enlace;        // Solo en hojas; apunta a la hoja siguiente.
    private int ultimaClavePromovida;    // Clave que sube al padre tras dividir().

    // Constructor.
    public NodoArbolBMas(boolean esHoja) {
        this.esHoja = esHoja;
        this.llaves  = new ArrayList<>();
        this.hijos   = new ArrayList<>();
        this.datos   = esHoja ? new ArrayList<>() : null;
        this.enlace  = null;
    }

    // Inserción ordenada de una clave (y su dato asociado) en este nodo hoja
    public void insertarClave(int llave, String dato) {
        int i = 0;
        while (i < llaves.size() && llave > llaves.get(i)) i++;
        llaves.add(i, llave);
        if (esHoja) datos.add(i, dato);
    }

    // Divide este nodo y devuelve el nuevo nodo derecho
    // La clave promovida queda guardada en 'ultimaClavePromovida' para que
    // ArbolBMas la recupere con getUltimaClavePromovida()
    public NodoArbolBMas dividir(int orden) {
        NodoArbolBMas nuevoNodo = new NodoArbolBMas(this.esHoja);
        int mitad = orden / 2;

        if (this.esHoja) {
            // La clave media se copia al padre pero permanece en el nodo derecho.
            ultimaClavePromovida = this.llaves.get(mitad);

            nuevoNodo.llaves = new ArrayList<>(this.llaves.subList(mitad, this.llaves.size()));
            nuevoNodo.datos  = new ArrayList<>(this.datos.subList(mitad, this.datos.size()));
            this.llaves = new ArrayList<>(this.llaves.subList(0, mitad));
            this.datos  = new ArrayList<>(this.datos.subList(0, mitad));

            // Actualizar el enlace de la lista enlazada de hojas.
            nuevoNodo.enlace = this.enlace;
            this.enlace = nuevoNodo;

        } else {
            // En nodos internos la clave media sube y se elimina de ambos hijos.
            ultimaClavePromovida = this.llaves.get(mitad);

            nuevoNodo.llaves = new ArrayList<>(this.llaves.subList(mitad + 1, this.llaves.size()));
            nuevoNodo.hijos  = new ArrayList<>(this.hijos.subList(mitad + 1, this.hijos.size()));
            this.llaves = new ArrayList<>(this.llaves.subList(0, mitad));
            this.hijos  = new ArrayList<>(this.hijos.subList(0, mitad + 1));
        }

        return nuevoNodo;
    }


    //Getters
    public boolean esHoja()                       { return esHoja; }
    public List<Integer> getLlaves()              { return llaves; }
    public List<NodoArbolBMas> getHijos()         { return hijos; }
    public List<String> getDatos()                { return datos; }
    public NodoArbolBMas getEnlace()              { return enlace; }
    public int getUltimaClavePromovida()          { return ultimaClavePromovida; }

    //Setters
    public void setLlaves(List<Integer> llaves)   { this.llaves = llaves; }
    public void setHijos(List<NodoArbolBMas> h)   { this.hijos  = h; }
    public void setDatos(List<String> datos)      { this.datos  = datos; }
    public void setEnlace(NodoArbolBMas enlace)   { this.enlace = enlace; }
}