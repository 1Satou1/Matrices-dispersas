package matricesdispersas;

import java.util.Scanner;

/**
 *
 * @author Megaapocalisi
 */
public class Tripletas {

    static Scanner lea = new Scanner(System.in);
    int[][] Tripleta;

    public Tripletas(int N, int F, int C) {
        this.Tripleta = new int[N + 1][3];
        this.Tripleta[0][0] = F;
        this.Tripleta[0][1] = C;
        this.Tripleta[0][2] = N;

    }

    public int[][] getTripleta() {
        return Tripleta;
    }

    public void setTripleta(int[][] Matriz) {
        this.Tripleta = Matriz;
    }

    public int getTripleta(int i, int j) {
        return Tripleta[i][j];
    }

    public void setTripleta(int i, int j, int d) {
        this.Tripleta[i][j] = d;
    }

    public void CrearTripleta(int[][] MN) {

        int i = 0;
        int j = 0;
        int k = 1;

        while (i < MN.length) {
            j = 0;
            while (j < MN[0].length) {

                if (MN[i][j] != 0) {

                    this.Tripleta[k][0] = i;
                    this.Tripleta[k][1] = j;
                    this.Tripleta[k][2] = MN[i][j];
                    k++;
                }
                j++;

            }
            i++;
        }

    }

    public void IngresarDato() {
        int k = 1;
        int p = 1;
        int Fila = 0;
        int Columna = 0;
        int Dato = 0;
        int Bandera = 0;
        int Y = 0;
        int MN[][];
        MN = new int[this.Tripleta[0][2] + 2][3];
        MN[0][0] = this.Tripleta[0][0];
        MN[0][1] = this.Tripleta[0][1];
        MN[0][2] = this.Tripleta[0][2];

        System.out.println("Fila en la cual guardar: ");
        Fila = lea.nextInt();
        System.out.println("Columna en la cual guardar");
        Columna = lea.nextInt();
        System.out.println("Numero a guardar");
        Dato = lea.nextInt();

        if (Fila < this.Tripleta[0][0] && Columna < this.Tripleta[0][1] && Fila >= 0 && Columna >= 0) {

            while (k <= this.Tripleta[0][2] && Bandera == 0) {
                if (k < this.Tripleta[0][2]) {

                    if (this.Tripleta[k][0] == Fila && this.Tripleta[k][1] == Columna) {
                        if (this.Tripleta[k][2] + Dato != 0) {
                            MN[p][0] = this.Tripleta[k][0];
                            MN[p][1] = this.Tripleta[k][1];
                            MN[p][2] = this.Tripleta[k][2] + Dato;
                            p++;
                            Bandera = 1;
                        } else {

                            Bandera = 1;
                            Y = 1;
                            k++;
                        }
                    } else if (this.Tripleta[k][0] == Fila && this.Tripleta[k][1] > Columna) {

                        MN[p][0] = Fila;
                        MN[p][1] = Columna;
                        MN[p][2] = Dato;
                        p++;
                        MN[p][0] = this.Tripleta[k][0];
                        MN[p][1] = this.Tripleta[k][1];
                        MN[p][2] = this.Tripleta[k][2];
                        p++;
                        Bandera = 1;
                        MN[0][2] = this.Tripleta[0][2] + 1;
                        k++;
                    } else if (this.Tripleta[k][0] < Fila && this.Tripleta[k + 1][0] > Fila) {

                        MN[p][0] = this.Tripleta[k][0];
                        MN[p][1] = this.Tripleta[k][1];
                        MN[p][2] = this.Tripleta[k][2];
                        p++;
                        MN[p][0] = Fila;
                        MN[p][1] = Columna;
                        MN[p][2] = Dato;
                        p++;
                        Bandera = 1;
                        MN[0][2] = this.Tripleta[0][2] + 1;
                        k++;
                    } else if (this.Tripleta[k + 1][0] > Fila && this.Tripleta[k][0] == Fila && this.Tripleta[k][1] < Columna) {
                        MN[p][0] = this.Tripleta[k][0];
                        MN[p][1] = this.Tripleta[k][1];
                        MN[p][2] = this.Tripleta[k][2];
                        p++;
                        MN[p][0] = Fila;
                        MN[p][1] = Columna;
                        MN[p][2] = Dato;
                        p++;
                        Bandera = 1;
                        MN[0][2] = this.Tripleta[0][2] + 1;
                        k++;
                    } else {
                        MN[p][0] = this.Tripleta[k][0];
                        MN[p][1] = this.Tripleta[k][1];
                        MN[p][2] = this.Tripleta[k][2];
                        p++;
                        k++;

                    }

                } else {

                    if (this.Tripleta[k][0] == Fila && this.Tripleta[k][1] == Columna) {
                        MN[p][0] = this.Tripleta[k][0];
                        MN[p][1] = this.Tripleta[k][1];
                        MN[p][2] = this.Tripleta[k][2] + Dato;
                        Bandera = 1;
                        Y = 1;
                        k++;
                    }

                    if (Y == 0 && Bandera != 1) {
                        MN[p][0] = this.Tripleta[k][0];
                        MN[p][1] = this.Tripleta[k][1];
                        MN[p][2] = this.Tripleta[k][2];
                        p++;
                        k++;
                        MN[p][0] = Fila;
                        MN[p][1] = Columna;
                        MN[p][2] = Dato;
                        MN[0][2] = this.Tripleta[0][2] + 1;
                        k++;
                    } else if (Bandera == 0) {

                        MN[p][0] = this.Tripleta[k][0];
                        MN[p][1] = this.Tripleta[k][1];
                        MN[p][2] = this.Tripleta[k][2];
                        p++;
                        Y = 0;
                        k++;
                    }

                }

            }

            while (k <= this.Tripleta[0][2]) {
                MN[p][0] = this.Tripleta[k][0];
                MN[p][1] = this.Tripleta[k][1];
                MN[p][2] = this.Tripleta[k][2];
                p++;
                k++;

            }

            this.Tripleta = MN;
            this.Reajustar();
        } else {

            System.out.println("Tu mama");

        }
    }

    public void MostrarTripleta() {

        int k = 0;

        while (k <= this.Tripleta[0][2]) {

            System.out.print(this.Tripleta[k][0] + "\t");
            System.out.print(this.Tripleta[k][1] + "\t");
            System.out.print(this.Tripleta[k][2] + "\t");
            System.out.println("");
            k++;
        }

    }

    public void Reajustar() {

        int k = 1;
        int cont = 0;

        while (k <= this.Tripleta[0][2] && this.Tripleta[k][2] != 0) {

            cont++;
            k++;

        }
        if (cont < this.Tripleta[0][2]) {

            int TA[][];

            TA = new int[cont + 1][3];
            k = 1;
            TA[0][0] = this.Tripleta[0][0];
            TA[0][1] = this.Tripleta[0][1];
            TA[0][2] = cont;

            while (k <= cont) {

                TA[k][0] = this.Tripleta[k][0];
                TA[k][1] = this.Tripleta[k][1];
                TA[k][2] = this.Tripleta[k][2];
                k++;

            }

            this.Tripleta = TA;
        }

    }

    public void EliminarDato() {

        int k = 1;

        System.out.println("Fila que quiere eliminar");
        int Fila = lea.nextInt();
        System.out.println("Columna que quiere eliminar");
        int Columna = lea.nextInt();

        if (Fila < this.Tripleta[0][0] && Columna < this.Tripleta[0][1] && Fila >= 0 && Columna >= 0) {

            while (k <= this.Tripleta[0][2]) {

                if (this.Tripleta[k][0] == Fila && this.Tripleta[k][1] == Columna) {

                    while (k < this.Tripleta[0][2]) {

                        this.Tripleta[k][0] = this.Tripleta[k + 1][0];
                        this.Tripleta[k][1] = this.Tripleta[k + 1][1];
                        this.Tripleta[k][2] = this.Tripleta[k + 1][2];
                        k++;

                    }
                    this.Tripleta[k][2] = 0;
                }
                k++;
            }

            this.Reajustar();

        } else {
            System.out.println("su mama");
        }

    }

    public void SumarFilasColumnas() {

        int SumaFilas[], SumaColumnas[];
        SumaFilas = new int[this.Tripleta[0][0]];
        SumaColumnas = new int[this.Tripleta[0][1]];
        int k = 1;
        int i = 0;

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

                while (k <= this.Tripleta[0][2]) {

                    SumaFilas[this.Tripleta[k][0]] += this.Tripleta[k][2];
                    k++;

                }
                while (i < SumaFilas.length) {

                    System.out.print(SumaFilas[i] + "\t");
                    i++;
                }

                break;

            case 2:

                while (k <= this.Tripleta[0][2]) {

                    SumaColumnas[this.Tripleta[k][1]] += this.Tripleta[k][2];
                    k++;

                }

                while (i < SumaColumnas.length) {

                    System.out.print(SumaColumnas[i] + "\t");
                    i++;
                }

                break;

            case 3:

                while (k <= this.Tripleta[0][2]) {

                    SumaFilas[this.Tripleta[k][0]] += this.Tripleta[k][2];
                    SumaColumnas[this.Tripleta[k][1]] += this.Tripleta[k][2];
                    k++;

                }

                while (i < SumaFilas.length) {

                    System.out.print(SumaFilas[i] + "\t");
                    i++;
                }
                System.out.println("");
                i = 0;
                while (i < SumaColumnas.length) {

                    System.out.print(SumaColumnas[i] + "\t");
                    i++;
                }
                System.out.println("");
                break;

            default:

                System.out.println("puso opcion incorrecta");

                break;
        }

    }

    public void SumaTripletas(Tripletas T1) {

        //hacer comprobacion de que filas sean sumables
        Tripletas TR = new Tripletas(this.Tripleta[0][2] + T1.Tripleta[0][2] + 1, this.Tripleta[0][0], this.Tripleta[0][1]);
        int k = 1;
        int i = 1;
        int j = 1;
        int Suma = 0;
        int BanderaI = 0;
        int BanderaJ = 0;

        while (j <= T1.Tripleta[0][2] || i <= this.Tripleta[0][2]) {

            Suma = 0;

            if (BanderaI == 0 && BanderaJ == 0) {

                if (this.Tripleta[i][0] == T1.Tripleta[j][0]) {

                    if (this.Tripleta[i][1] == T1.Tripleta[j][1]) {

                        Suma = this.Tripleta[i][2] + T1.Tripleta[j][2];

                        if (Suma != 0) {

                            TR.Tripleta[k][0] = this.Tripleta[i][0];
                            TR.Tripleta[k][1] = this.Tripleta[i][1];
                            TR.Tripleta[k][2] = Suma;
                            k++;
                            i++;
                            j++;

                        }

                    } else {

                        if (this.Tripleta[i][1] < T1.Tripleta[j][1]) {

                            TR.Tripleta[k][0] = this.Tripleta[i][0];
                            TR.Tripleta[k][1] = this.Tripleta[i][1];
                            TR.Tripleta[k][2] = this.Tripleta[i][2];
                            k++;
                            i++;

                        } else {

                            TR.Tripleta[k][0] = T1.Tripleta[j][0];
                            TR.Tripleta[k][1] = T1.Tripleta[j][1];
                            TR.Tripleta[k][2] = T1.Tripleta[j][2];
                            k++;
                            j++;

                        }

                    }

                } else if (this.Tripleta[i][0] < T1.Tripleta[j][0]) {

                    TR.Tripleta[k][0] = this.Tripleta[i][0];
                    TR.Tripleta[k][1] = this.Tripleta[i][1];
                    TR.Tripleta[k][2] = this.Tripleta[i][2];
                    k++;
                    i++;

                } else {

                    TR.Tripleta[k][0] = T1.Tripleta[j][0];
                    TR.Tripleta[k][1] = T1.Tripleta[j][1];
                    TR.Tripleta[k][2] = T1.Tripleta[j][2];
                    k++;
                    j++;

                }

                if (i > this.Tripleta[0][2]) {

                    BanderaI = 1;

                }

                if (j > T1.Tripleta[0][2]) {

                    BanderaJ = 1;

                }

            } else if (BanderaI == 1 && BanderaJ == 0) {

                while (j <= T1.Tripleta[0][2]) {

                    TR.Tripleta[k][0] = T1.Tripleta[j][0];
                    TR.Tripleta[k][1] = T1.Tripleta[j][1];
                    TR.Tripleta[k][2] = T1.Tripleta[j][2];
                    k++;
                    j++;

                }

            } else {

                while (i <= this.Tripleta[0][2]) {

                    TR.Tripleta[k][0] = this.Tripleta[i][0];
                    TR.Tripleta[k][1] = this.Tripleta[i][1];
                    TR.Tripleta[k][2] = this.Tripleta[i][2];
                    k++;
                    i++;
                }

            }

        }

        TR.Reajustar();
        System.out.println("");
        TR.MostrarTripleta();

    }

    public void MultiplicarEstaMonda(Tripletas T1) {

        int Suma = 0;
        int Recorrer = 1;
        Tripletas TR = new Tripletas(this.Tripleta[0][0] * T1.Tripleta[0][1] + 2, this.Tripleta[0][0], T1.Tripleta[0][1]);

        this.MostrarTripleta();
        System.out.println("");
        System.out.println("");
        T1.MostrarTripleta();
        System.out.println("");

        for (int Filas = 0; Filas < this.Tripleta[0][0]; Filas++) {

            for (int Columnas = 0; Columnas < T1.Tripleta[0][1]; Columnas++) {
                Suma = 0;
                for (int k = 1; k <= this.Tripleta[0][2]; k++) {

                    for (int j = 1; j <= T1.Tripleta[0][2]; j++) {

                        if (this.Tripleta[k][0] == Filas && this.Tripleta[k][1] == T1.Tripleta[j][0] && Columnas == T1.Tripleta[j][1]) {

                            Suma += this.Tripleta[k][2] * T1.Tripleta[j][2];

                        }

                    }

                }
                if (Suma != 0) {

                    TR.Tripleta[Recorrer][0] = Filas;
                    TR.Tripleta[Recorrer][1] = Columnas;
                    TR.Tripleta[Recorrer][2] = Suma;
                    Recorrer++;

                }

            }
        }
        TR.Reajustar();

        System.out.println("");

        TR.MostrarTripleta();

    }

    public void SumarForma2ConTripletas(Forma2 F2) {

        Forma1 FR = new Forma1();
        Nodo Cabezon = new Nodo();
        FR.punta = Cabezon;
        Nodo p = F2.punta.getLigaFila();
        int k = 1;
        Nodo Pr = FR.punta;
        Nodo Qr = Pr.getLigaFila();
        int Suma = 0;
        int mayor = 0;
        int i = 0;
        System.out.println("");
        this.MostrarTripleta();
        System.out.println("");
        F2.mostrarForma2();

        FR.punta.setColumna(this.Tripleta[0][1]);
        FR.punta.setFila(this.Tripleta[0][0]);

        if (FR.punta.Fila > FR.punta.Columna) {

            mayor = FR.punta.Fila;

        } else {
            mayor = FR.punta.Columna;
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

        while (p != F2.punta || k <= this.Tripleta[0][2]) {

            Suma = 0;

            if (p != F2.punta && k <= this.Tripleta[0][2]) {

                if (p.getColumna() == this.Tripleta[k][1] && p.getFila() == this.Tripleta[k][0]) {

                    Suma = p.getDato() + this.Tripleta[k][2];

                    if (Suma != 0) {

                        FR.ingresarDatoOrdenado(p.getFila(), p.getColumna(), Suma);

                    }
                    p = p.getLigaFila();
                    k++;
                } else {
                    if (p.getFila() == this.Tripleta[k][0]) {
                        if (p.getColumna() < this.Tripleta[k][1]) {

                            FR.ingresarDatoOrdenado(p.getFila(), p.getColumna(), p.getDato());
                            p = p.getLigaFila();
                        } else {

                            FR.ingresarDatoOrdenado(this.Tripleta[k][0], this.Tripleta[k][1], this.Tripleta[k][2]);
                            k++;
                        }
                    } else if (p.getFila() < this.Tripleta[k][0]) {

                        FR.ingresarDatoOrdenado(p.getFila(), p.getColumna(), p.getDato());
                        p = p.getLigaFila();

                    } else {
                        FR.ingresarDatoOrdenado(this.Tripleta[k][0], this.Tripleta[k][1], this.Tripleta[k][2]);
                        k++;

                    }
                }

            } else if (p == F2.punta && k <= this.Tripleta[0][2]) {

                while (k <= this.Tripleta[0][2]) {

                    FR.ingresarDatoOrdenado(this.Tripleta[k][0], this.Tripleta[k][1], this.Tripleta[k][2]);
                    k++;
                }

            } else {

                while (p != F2.punta) {
                    FR.ingresarDatoOrdenado(p.getFila(), p.getColumna(), p.getDato());
                    p = p.getLigaFila();

                }

            }

        }

        FR.ligarColumnas();
        FR.mostrarForma1();

    }

}
