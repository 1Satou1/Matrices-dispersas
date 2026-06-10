
package matricesdispersas;

/**
 *
 * @author megaapocalipsis
 */
public class Nodo {
    
    Nodo LigaColumna;
    Nodo LigaFila;
    Nodo Liga;
    int Dato;
    int Fila;
    int Columna;

    public Nodo getLigaColumna() {
        return LigaColumna;
    }

    public void setLigaColumna(Nodo LigaColumna) {
        this.LigaColumna = LigaColumna;
    }

    public Nodo getLigaFila() {
        return LigaFila;
    }

    public void setLigaFila(Nodo LigaFila) {
        this.LigaFila = LigaFila;
    }

    public Nodo getLiga() {
        return Liga;
    }

    public void setLiga(Nodo Liga) {
        this.Liga = Liga;
    }

    public int getDato() {
        return Dato;
    }

    public void setDato(int Dato) {
        this.Dato = Dato;
    }

    public int getFila() {
        return Fila;
    }

    public void setFila(int Fila) {
        this.Fila = Fila;
    }

    public int getColumna() {
        return Columna;
    }

    public void setColumna(int Columna) {
        this.Columna = Columna;
    }

    public Nodo() {
        this.LigaColumna = null;
        this.LigaFila = null;
        this.Liga = null;
        this.Dato = 0;
        this.Fila = 0;
        this.Columna = 0;
    }
    
    
}
