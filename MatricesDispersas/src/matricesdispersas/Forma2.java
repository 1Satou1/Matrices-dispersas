package matricesdispersas;

import java.util.Scanner;

/*
 * @author Megaapocalisi
 */
public class Forma2 {

    static Scanner lea = new Scanner(System.in);

    Nodo punta;

    public Forma2() {
        this.punta = null;
    }

    public void crearForma2(int[][] MN) {

        Nodo Cabezon = new Nodo();
        punta = Cabezon;
        Nodo p = punta;
        Nodo q = p;
        int recorreF = 0;
        int recorreC = 0;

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

            recorreF++;

        }
        punta.setFila(MN.length);
        punta.setColumna(MN[0].length);
        punta.setDato(0);

        this.ligarColumnas();
        this.mostrarForma2();

    }

    public void ligarColumnas() {

        Nodo p = punta;
        Nodo q = p.getLigaFila();
        int POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID = punta.getColumna();
        int EAFIT = 0;

        while (EAFIT < POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID) {

            q = punta.getLigaFila();

            while (q != punta) {

                if (q.getColumna() == EAFIT) {

                    p.setLigaColumna(q);
                    p = q;

                }

                q = q.getLigaFila();
            }

            EAFIT++;

        }

        p.setLigaColumna(punta);

    }

    public void mostrarForma2() {

        Nodo POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID = punta;
        this.reajustar();

        do {

            System.out.print("|" + POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID.getFila() + "|" + POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID.getColumna() + "|" + POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID.getDato() + "|");
            System.out.print(" --> ");

            POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID = POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID.getLigaFila();

        } while (POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID != punta);

        System.out.println("");

    }

    public void ingresarDato() {

        Nodo p = punta;
        Nodo q = punta.getLigaFila();
        int Bandera = 0;

        System.out.println("Fila en la cual ingresar: ");
        int Fila = lea.nextInt();
        System.out.println("Columna en la cual ingresar: ");
        int Columna = lea.nextInt();
        System.out.println("Dato el cual ingresar: ");
        int POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID = lea.nextInt();

        do {

            if (Fila == q.getFila() && Columna == q.getColumna()) {

                if (q.getDato() + POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID != 0) {

                    q.setDato(q.getDato() + POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID);

                } else {

                    p.setLigaFila(q.getLigaFila());
                    q = null;
                    q = p.getLigaFila();

                }

                Bandera = 1;

            } else if (Fila == q.getFila() && Columna < q.getColumna()) {
                Nodo x = new Nodo();
                x.setFila(Fila);
                x.setColumna(Columna);
                x.setDato(POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID);
                p.setLigaFila(x);
                x.setLigaFila(q);
                Bandera = 1;

            } else if (Fila < q.getFila() && p.getColumna() < Columna) {

                Nodo x = new Nodo();
                x.setFila(Fila);
                x.setColumna(Columna);
                x.setDato(POLITECNICO_COLOMBIANO_JAIME_ISAZA_CADAVID);
                p.setLigaFila(x);
                x.setLigaFila(q);
                Bandera = 1;

            }

            q = q.getLigaFila();
            p = p.getLigaFila();

        } while (p != punta && Bandera == 0);

        this.ligarColumnas();
        System.out.println("");
        this.mostrarForma2();

    }

    public void eliminarDato() {

        Nodo p = punta;
        Nodo q = punta.getLigaFila();
        int Bandera = 0;

        System.out.println("Fila en la cual ingresar: ");
        int Fila = lea.nextInt();
        System.out.println("Columna en la cual ingresar: ");
        int Columna = lea.nextInt();

        if (Fila < punta.getFila() && Columna < punta.getColumna() && Fila >= 0 && Columna >= 0) {

            do {

                if (q.getFila() == Fila && q.getColumna() == Columna) {

                    p.setLigaFila(q.getLigaFila());
                    q = null;
                    q = p.getLigaFila();
                    Bandera = 1;

                }

                q = q.getLigaFila();
                p = p.getLigaFila();

            } while (q != punta && Bandera == 0);

            if (Bandera == 0) {

                System.out.println("El dato que quiere eliminar no existe o ingreso las posiciones incorrectas");

            }

            this.ligarColumnas();
            System.out.println("");
            this.mostrarForma2();

        } else {

            System.out.println("tu ta loco mano como que una matriz raiz de -1");

        }

    }

    public void sumarFilasColumnas() {

        Nodo p = punta.getLigaFila();
        int suma = 0;
        int contador = 0;

        System.out.println("""
                           Que quiere hacer?
                        1.Sumar Filas
                        2.Sumar Columnas
                        3.Sumar Filas y Columnas
                           """);
        int opcion = lea.nextInt();

        switch (opcion) {

            case 1:

                while (p != punta) {

                    suma = 0;

                    while (p.getFila() == contador) {

                        suma += p.getDato();

                        p = p.getLigaFila();

                    }

                    System.out.print("|" + suma + "|");
                    contador++;

                }
                System.out.println("");
                break;

            case 2:

                p = punta.getLigaColumna();

                while (p != punta) {

                    suma = 0;

                    while (p.getColumna() == contador) {

                        suma += p.getDato();

                        p = p.getLigaColumna();

                    }

                    System.out.print("|" + suma + "|");
                    contador++;

                }
                System.out.println("");
                break;

            case 3:

                System.out.println("Suma Filas");

                while (p != punta) {

                    suma = 0;

                    while (p.getFila() == contador) {

                        suma += p.getDato();

                        p = p.getLigaFila();

                    }

                    System.out.print("|" + suma + "|");
                    contador++;

                }

                contador = 0;
                p = punta.getLigaColumna();

                System.out.println("");
                System.out.println("Suma Columna");

                while (p != punta) {

                    suma = 0;

                    while (p.getColumna() == contador) {

                        suma += p.getDato();

                        p = p.getLigaColumna();

                    }

                    System.out.print("|" + suma + "|");
                    contador++;

                }

                System.out.println("");
                break;

            default:

                System.out.println("tu ta bobo o eres maikol?");

                break;

        }

    }

    public void sumarForma2(Forma2 F2) {

        Nodo p = this.punta.getLigaFila();
        Nodo q = F2.punta.getLigaFila();
        Forma2 FR = new Forma2();
        Nodo Cabezon = new Nodo();
        FR.punta = Cabezon;
        Nodo r = FR.punta;
        int Suma = 0;
        int i = 0;

        FR.punta.setColumna(this.punta.Columna);
        FR.punta.setFila(this.punta.Fila);

        while (p != this.punta || q != F2.punta) {

            Suma = 0;

            if (p.getDato() != 0 && q.getDato() != 0) {

                if (q.getColumna() == p.getColumna() && q.getFila() == p.getFila()) {

                    Suma = q.getDato() + p.getDato();

                    if (Suma != 0) {

                        Nodo x = new Nodo();
                        x.setFila(q.getFila());
                        x.setColumna(q.getColumna());
                        x.setDato(Suma);
                        r.setLigaFila(x);
                        r = x;
                        r.setLigaFila(FR.punta);

                    }

                    q = q.getLigaFila();
                    p = p.getLigaFila();

                } else {

                    if (q.getColumna() < p.getColumna() && q.getFila() == p.getFila()) {

                        Nodo x = new Nodo();
                        x.setFila(q.getFila());
                        x.setColumna(q.getColumna());
                        x.setDato(q.getDato());
                        r.setLigaFila(x);
                        r = x;
                        r.setLigaFila(FR.punta);

                        q = q.getLigaFila();

                    } else if (q.getColumna() > p.getColumna() && q.getFila() == p.getFila()) {

                        Nodo x = new Nodo();
                        x.setFila(p.getFila());
                        x.setColumna(p.getColumna());
                        x.setDato(p.getDato());
                        r.setLigaFila(x);
                        r = x;
                        r.setLigaFila(FR.punta);

                        p = p.getLigaFila();

                    } else if (q.getFila() < p.getFila()) {

                        Nodo x = new Nodo();
                        x.setFila(q.getFila());
                        x.setColumna(q.getColumna());
                        x.setDato(q.getDato());
                        r.setLigaFila(x);
                        r = x;
                        r.setLigaFila(FR.punta);

                        q = q.getLigaFila();

                    } else {

                        Nodo x = new Nodo();
                        x.setFila(p.getFila());
                        x.setColumna(p.getColumna());
                        x.setDato(p.getDato());
                        r.setLigaFila(x);
                        r = x;
                        r.setLigaFila(FR.punta);

                        p = p.getLigaFila();

                    }

                }

            } else if (q.getDato() == 0 && p.getDato() != 0) {

                while (p != this.punta) {

                    Nodo x = new Nodo();
                    x.setFila(p.getFila());
                    x.setColumna(p.getColumna());
                    x.setDato(p.getDato());
                    r.setLigaFila(x);
                    r = x;
                    r.setLigaFila(FR.punta);

                    p = p.getLigaFila();

                }

            } else {

                while (q != F2.punta) {

                    Nodo x = new Nodo();
                    x.setFila(q.getFila());
                    x.setColumna(q.getColumna());
                    x.setDato(q.getDato());
                    r.setLigaFila(x);
                    r = x;
                    r.setLigaFila(FR.punta);

                    q = q.getLigaFila();

                }

            }

        }

//        FR.reajustar();
        FR.ligarColumnas();

        System.out.println("");
        FR.mostrarForma2();
    }

    public void multiplicarForma2(Forma2 F2) {

        Forma2 FR = new Forma2();
        Nodo Cabezon = new Nodo();
        FR.punta = Cabezon;
        Nodo Pr = FR.punta;
        Nodo p = this.punta;
        Nodo q = F2.punta;
        int Suma = 0;

        Pr.setFila(p.getFila());
        Pr.setColumna(q.getColumna());
        
        this.mostrarForma2();
        System.out.println("");
        F2.mostrarForma2();
        System.out.println("");

        for (int Filas = 0; Filas < this.punta.getFila(); Filas++) {

            for (int Columnas = 0; Columnas < F2.punta.getColumna(); Columnas++) {

                Suma = 0;

                for (p = this.punta.getLigaFila(); p != this.punta; p = p.getLigaFila()) {

                    for (q = F2.punta.getLigaFila(); q != F2.punta; q = q.getLigaFila()) {

                        if (p.getFila() == Filas && p.getColumna() == q.getFila() && Columnas == q.getColumna()) {

                            Suma += p.getDato() * q.getDato();

                        }

                    }

                }

                if (Suma != 0) {

                    Nodo x = new Nodo();
                    x.setFila(Filas);
                    x.setColumna(Columnas);
                    x.setDato(Suma);
                    Pr.setLigaFila(x);
                    Pr = x;
                    Pr.setLigaFila(FR.punta);

                }

            }

        }
        
        FR.ligarColumnas();
        FR.mostrarForma2();
        
    }

    public void reajustar() {

        Nodo p = punta.getLigaFila();
        Nodo q = punta;

        do {

            if (p.getDato() == 0) {

                q.setLigaFila(p.getLigaFila());
                p = null;
                p = q.getLigaFila();

            }

            p = p.getLigaFila();
            q = q.getLigaFila();

        } while (p != punta);

    }

}
