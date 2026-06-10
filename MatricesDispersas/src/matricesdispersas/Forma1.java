package matricesdispersas;

import java.util.Scanner;

/**
 *
 * @author Megaapocalisi
 */
public class Forma1 {

    static Scanner lea = new Scanner(System.in);

    Nodo punta;

    public Forma1() {
        this.punta = null;
    }

    public Nodo getPunta() {
        return punta;
    }

    public void setPunta(Nodo punta) {
        this.punta = punta;
    }

    public void crearForma1(int[][] MN) {

        Nodo Cabezon = new Nodo();
        punta = Cabezon;
        Nodo p = punta;
        Nodo q = p;
        int mayor = 0;
        int i = 0;
        int recorreF = 0;
        int recorreC = 0;

        punta.setColumna(MN[0].length);
        punta.setFila(MN.length);

        //buscador valor mayor
        if (MN.length > MN[0].length) {

            mayor = MN.length;

        } else {
            mayor = MN[0].length;
        }

        //creador de nodos cabeza
        for (i = 0; mayor > i; i++) {

            Nodo Cabeza = new Nodo();
            Cabeza.setFila(i);
            Cabeza.setColumna(i);
            p.setLiga(Cabeza);
            p = p.getLiga();
            p.setLigaFila(p);

        }
        p.setLiga(punta);
        p = punta.getLiga();
        q = p;

        //creador nodos filas
        while (recorreF < MN.length) {

            recorreC = 0;

            while (recorreC < MN[0].length) {

                if (MN[recorreF][recorreC] != 0) {

                    Nodo x = new Nodo();
                    x.setFila(recorreF);
                    x.setColumna(recorreC);
                    x.setDato(MN[recorreF][recorreC]);
                    q.setLigaFila(x);
                    q = x;
                    q.setLigaFila(p);

                }
                recorreC++;
            }

            q.setLigaFila(p);
            p = p.getLiga();
            q = p;
            recorreF++;

        }

        this.ligarColumnas();
//        this.mostrarForma1();

    }

    public void ligarColumnas() {

        Nodo p = punta.getLiga();
        Nodo q = p.getLigaFila();
        Nodo RC = p;
        Nodo A = RC;

        while (RC != punta) {

            p = punta.getLiga();
            A = RC;

            while (p != punta) {

                q = p.getLigaFila();

                while (q != p) {

                    if (q.getColumna() == RC.getColumna()) {

                        A.setLigaColumna(q);
                        A = q;

                    }

                    q = q.getLigaFila();

                }

                p = p.getLiga();

            }

            A.setLigaColumna(RC);
            RC = RC.getLiga();

        }

    }

    public void mostrarForma1() {

        Nodo p = punta.getLiga();
        Nodo q = p.getLigaFila();
        String Todo = "";

        System.out.print("|" + punta.getFila() + "|");
        System.out.print("|" + punta.getColumna() + "|");
        System.out.print("|" + punta.getDato() + "|");
        System.out.println("");
        System.out.print("\t");

        System.out.println("");
        while (p != punta) {
            System.out.print("|" + p.getFila() + "|");
            System.out.print("|" + p.getColumna() + "|");
            System.out.print("|" + p.getDato() + "|");

            q = p.getLigaFila();
            while (q != p) {
                System.out.print(" --> ");
                System.out.print("|" + q.getFila() + "|");
                System.out.print("|" + q.getColumna() + "|");
                System.out.print("|" + q.getDato() + "|");

                q = q.getLigaFila();
            }

            System.out.println("");
            System.out.println("");
            p = p.getLiga();

        }

    }

    public void ingresarDato() {

        Nodo p = punta.getLiga();
        Nodo q = null;
        Nodo r = null;
        Nodo aq = null;
        int Fila = 0;
        int Columna = 0;
        int Dato = 0;
        int Bandera = 0;

        System.out.println("Fila en la cual guardar: ");
        Fila = lea.nextInt();
        System.out.println("Columna en la cual guardar");
        Columna = lea.nextInt();
        System.out.println("Numero a guardar");
        Dato = lea.nextInt();

        if (Fila < this.punta.getFila() && Columna < this.punta.getColumna() && Fila >= 0 && Columna >= 0) {

            while (p.getFila() != Fila) {

                p = p.getLiga();

            }

            q = p.getLigaFila();
            aq = p;

            if (p.getLigaFila() == p) {

                Nodo x = new Nodo();
                x.setFila(Fila);
                x.setColumna(Columna);
                x.setDato(Dato);
                p.setLigaFila(x);
                x.setLigaFila(p);

            } else {

                while (q != p) {

                    r = q.getLigaFila();

                    if (q.getColumna() > Columna) {

                        Nodo x = new Nodo();
                        x.setFila(Fila);
                        x.setColumna(Columna);
                        x.setDato(Dato);
                        x.setLigaFila(q);
                        aq.setLigaFila(x);
                        Bandera = 1;

                    } else if (Columna > q.getColumna()) {

                        Nodo x = new Nodo();
                        x.setFila(Fila);
                        x.setColumna(Columna);
                        x.setDato(Dato);
                        q.setLigaFila(x);
                        x.setLigaFila(r);
                        Bandera = 1;

                    } else if (r == p) {

                        Nodo x = new Nodo();
                        x.setFila(Fila);
                        x.setColumna(Columna);
                        x.setDato(Dato);
                        q.setLigaFila(x);
                        x.setLigaFila(r);
                        Bandera = 1;

                    } else if (q.getColumna() == Columna) {

                        q.setDato(q.getDato() + Dato);
                        Bandera = 1;

                    }

                    if (Bandera == 1) {

                        q = p;

                    } else {

                        q = q.getLigaFila();
                        aq = aq.getLigaFila();

                    }

                }

            }

        } else {

            System.out.println("Tu mama lo va a poner por afuera");

        }

        this.reajustar();
        this.ligarColumnas();
        this.mostrarForma1();

    }

    public void ingresarDatoOrdenado(int Fila, int Columna, int Dato) {

        Nodo p = punta.getLiga();
        Nodo q = null;
        Nodo r = null;
        Nodo aq = null;
        int Bandera = 0;

        if (Fila < this.punta.getFila() && Columna < this.punta.getColumna() && Fila >= 0 && Columna >= 0) {

            while (p.getFila() != Fila) {

                p = p.getLiga();

            }

            q = p.getLigaFila();
            aq = p;

            if (p.getLigaFila() == p) {

                Nodo x = new Nodo();
                x.setFila(Fila);
                x.setColumna(Columna);
                x.setDato(Dato);
                p.setLigaFila(x);
                x.setLigaFila(p);

            } else {
                r = q.getLigaFila();
                while (q != p) {

                    if (q.getColumna() > Columna) {

                        Nodo x = new Nodo();
                        x.setFila(Fila);
                        x.setColumna(Columna);
                        x.setDato(Dato);
                        x.setLigaFila(q);
                        aq.setLigaFila(x);
                        Bandera = 1;

//                    } else if (Columna > q.getColumna()) {
//
//                        Nodo x = new Nodo();
//                        x.setFila(Fila);
//                        x.setColumna(Columna);
//                        x.setDato(Dato);
//                        q.setLigaFila(x);
//                        x.setLigaFila(r);
//                        Bandera = 1;

                    } else if (r == p) {

                        Nodo x = new Nodo();
                        x.setFila(Fila);
                        x.setColumna(Columna);
                        x.setDato(Dato);
                        q.setLigaFila(x);
                        x.setLigaFila(r);
                        Bandera = 1;

                    } else if (q.getColumna() == Columna) {

                        q.setDato(q.getDato() + Dato);
                        Bandera = 1;

                    }

                    if (Bandera == 1) {

                        q = p;

                    } else {

                        q = q.getLigaFila();
                        aq = aq.getLigaFila();
                        r = q.getLigaFila();
                    }

                }

            }

        } else {

            System.out.println("Tu mama lo va a poner por afuera");

        }
        this.ligarColumnas();

    }

    public void reajustar() {

        Nodo p = punta.getLiga();
        Nodo q = p.getLigaFila();
        Nodo r = p;

        while (p != punta) {

            q = p.getLigaFila();
            r = p;

            while (q != p) {

                if (q.getDato() == 0) {

                    r.setLigaFila(q.getLigaFila());
                    q = null;
                    q = r.getLigaFila();

                }

                q = q.getLigaFila();
                r = r.getLigaFila();

            }

            p = p.getLiga();

        }

    }

    public void eliminarDato() {

        Nodo p = punta.getLiga();
        Nodo q = p.getLigaFila();

        System.out.println("En que fila quiere eliminar");
        int Filas = lea.nextInt();
        System.out.println("En que columna quiere eliminar");
        int Columnas = lea.nextInt();

        if (Filas < this.punta.getFila() && Columnas < this.punta.getColumna() && Filas >= 0 && Columnas >= 0) {
            while (p != punta) {

                q = p.getLigaFila();

                while (q != p) {

                    if (Columnas == q.getColumna() && Filas == q.getFila()) {

                        q.setDato(0);

                    }
                    q = q.getLigaFila();
                }

                p = p.getLiga();

            }

            this.reajustar();
            this.ligarColumnas();
            this.mostrarForma1();

        } else {

            System.out.println("De verdad no entiendo porque lo intenta poner por fuera");

        }
    }

    public void sumaFilaColumna() {

        Nodo p = punta.getLiga();
        Nodo q = p.getLigaFila();
        int suma = 0;

        int opc;
        System.out.println(""" 
                           ------|Menu de suma|------
                           - Suma de filas. <1>
                           - Suma de columnas. <2>
                           - Suma de filas y columnas. <3>
                           """);
        opc = lea.nextInt();

        switch (opc) {

            case 1:
                while (p != punta) {

                    suma = 0;
                    q = p.getLigaFila();

                    while (q != p) {

                        suma += q.getDato();
                        q = q.getLigaFila();
                    }

                    System.out.println("");
                    System.out.println(suma);
                    p = p.getLiga();

                }
                break;
            case 2:

                while (p != punta) {

                    suma = 0;
                    q = p.getLigaColumna();

                    while (q != p) {

                        suma += q.getDato();
                        q = q.getLigaColumna();
                    }

                    System.out.println("");
                    System.out.println(suma);
                    p = p.getLiga();

                }

                break;
            case 3:

                System.out.println("Valores de la suma de las filas");
                System.out.println("");

                while (p != punta) {

                    suma = 0;
                    q = p.getLigaFila();

                    while (q != p) {

                        suma += q.getDato();
                        q = q.getLigaFila();
                    }

                    System.out.print(suma + "\t");
                    p = p.getLiga();

                }

                p = punta.getLiga();

                System.out.println("");
                System.out.println("Valores de la suma de las columnas");
                System.out.println("");

                while (p != punta) {

                    suma = 0;
                    q = p.getLigaColumna();

                    while (q != p) {

                        suma += q.getDato();
                        q = q.getLigaColumna();
                    }

                    System.out.print(suma + "\t");
                    p = p.getLiga();

                }

                break;
            default:
                break;

        }

    }

    public void sumaForma1(Forma1 F1) {

        Forma1 FR = new Forma1();
        Nodo Cabezon = new Nodo();
        FR.punta = Cabezon;
        Nodo p = this.punta.getLiga();
        Nodo r = F1.punta.getLiga();
        Nodo q = p.getLigaFila();
        Nodo z = r.getLigaFila();
        Nodo Pr = FR.punta;
        Nodo Qr = Pr.getLigaFila();
        int Suma = 0;
        int mayor = 0;
        int i = 0;

        FR.punta.setColumna(this.punta.Columna);
        FR.punta.setFila(this.punta.Fila);

        //buscador valor mayor
        if (this.punta.Fila > this.punta.Columna) {

            mayor = this.punta.Fila;

        } else {
            mayor = this.punta.Columna;
        }

        //creador de nodos cabeza
        for (i = 0; mayor > i; i++) {

            Nodo Cabeza = new Nodo();
            Cabeza.setFila(i);
            Cabeza.setColumna(i);
            Pr.setLiga(Cabeza);
            Pr = Pr.getLiga();
            Pr.setLigaFila(Pr);

        }
        Pr.setLiga(FR.punta);

        Pr = FR.punta.getLiga();
        Qr = Pr.getLigaFila();

        while (p != this.punta || r != F1.punta) {

            Suma = 0;
            q = p.getLigaFila();
            z = r.getLigaFila();

            while (q != p || z != r) {

                if (q.getDato() != 0 && z.getDato() != 0) {

                    if (q.getColumna() == z.getColumna()) {

                        Suma = q.getDato() + z.getDato();

                        if (Suma != 0) {

                            Nodo x = new Nodo();
                            x.setFila(q.getFila());
                            x.setColumna(q.getColumna());
                            x.setDato(Suma);
                            Qr.setLigaFila(x);
                            Qr = x;
                            Qr.setLigaFila(Pr);

                            q = q.getLigaFila();
                            z = z.getLigaFila();

                        }

                    } else {

                        if (q.getColumna() < z.getColumna()) {

                            Nodo x = new Nodo();
                            x.setFila(q.getFila());
                            x.setColumna(q.getColumna());
                            x.setDato(q.getDato());
                            Qr.setLigaFila(x);
                            Qr = x;
                            Qr.setLigaFila(Pr);

                            q = q.getLigaFila();

                        } else {

                            Nodo x = new Nodo();
                            x.setFila(z.getFila());
                            x.setColumna(z.getColumna());
                            x.setDato(z.getDato());
                            Qr.setLigaFila(x);
                            Qr = x;
                            Qr.setLigaFila(Pr);

                            z = z.getLigaFila();

                        }

                    }

                } else if (q.getDato() == 0 && z.getDato() != 0) {

                    while (z != r) {

                        Nodo x = new Nodo();
                        x.setFila(z.getFila());
                        x.setColumna(z.getColumna());
                        x.setDato(z.getDato());
                        Qr.setLigaFila(x);
                        Qr = x;
                        Qr.setLigaFila(Pr);

                        z = z.getLigaFila();

                    }

                } else {

                    while (q != p) {

                        Nodo x = new Nodo();
                        x.setFila(q.getFila());
                        x.setColumna(q.getColumna());
                        x.setDato(q.getDato());
                        Qr.setLigaFila(x);
                        Qr = x;
                        Qr.setLigaFila(Pr);

                        q = q.getLigaFila();

                    }

                }

            }

            Pr = Pr.getLiga();
            Qr = Pr.getLigaFila();
            p = p.getLiga();
            r = r.getLiga();

        }

        FR.reajustar();
        FR.ligarColumnas();
        System.out.println("");
        FR.mostrarForma1();
    }

    public void multiplicarForma1(Forma1 F1) {

        Forma1 FR = new Forma1();
        Nodo Cabezon = new Nodo();
        FR.punta = Cabezon;
        Nodo p = this.punta.getLiga();
        Nodo q = F1.punta.getLiga();
        Nodo r = p.getLigaFila();
        Nodo z = q.getLigaColumna();
        Nodo Pr = FR.punta;
        Nodo Qr = Pr.getLigaFila();
        int Suma = 0;
        int mayor = 0;

        this.mostrarForma1();
        System.out.println("");
        F1.mostrarForma1();
        System.out.println("");

        FR.punta.setColumna(F1.punta.Columna);
        FR.punta.setFila(this.punta.Fila);

        //buscador valor mayor
        if (FR.punta.Fila > FR.punta.Columna) {

            mayor = FR.punta.Fila;

        } else {
            mayor = FR.punta.Columna;
        }

        //creador de nodos cabeza
        for (int i = 0; mayor > i; i++) {

            Nodo Cabeza = new Nodo();
            Cabeza.setFila(i);
            Cabeza.setColumna(i);
            Pr.setLiga(Cabeza);
            Pr = Pr.getLiga();
            Pr.setLigaFila(Pr);

        }
        Pr.setLiga(FR.punta);

        Pr = FR.punta.getLiga();
        Qr = Pr.getLigaFila();

        for (p = this.punta.getLiga(); p != this.punta; p = p.getLiga()) {

            for (q = F1.punta.getLiga(); q != F1.punta; q = q.getLiga()) {

                Suma = 0;

                for (r = p.getLigaFila(); r != p; r = r.getLigaFila()) {

                    for (z = q.getLigaColumna(); z != q; z = z.getLigaColumna()) {

                        if (r.getColumna() == z.getFila() && q.getColumna() == z.getColumna()) {

                            Suma += r.getDato() * z.getDato();

                        }

                    }

                }

                if (Suma != 0) {

                    Nodo x = new Nodo();
                    x.setFila(p.getFila());
                    x.setColumna(q.getColumna());
                    x.setDato(Suma);
                    Qr.setLigaFila(x);
                    Qr = x;
                    Qr.setLigaFila(Pr);

                }

            }

            Pr = Pr.getLiga();
            Qr = Pr.getLigaFila();

        }

        FR.reajustar();
        FR.ligarColumnas();
        System.out.println("");
        FR.mostrarForma1();

    }
}
