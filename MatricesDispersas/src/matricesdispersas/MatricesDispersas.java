 package matricesdispersas;

import java.util.Scanner;

/**
 *
 * @author Megaapocalisi
 */
public class MatricesDispersas {

    static Scanner lea = new Scanner(System.in);

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int i = 0;
        int j = 0;
        int Matriz[][];

        while (i == 0) {

            System.out.println("Que desea crear?: ");
            System.out.println("Tripleta<1>");
            System.out.println("Forma 1 <2>");
            System.out.println("Forma 2 <3>");
            System.out.println("Salir <4>");
            int l = lea.nextInt();
            j = 0;

            switch (l) {

                case 1:

                    Matriz = CrearMatriz();
                    Tripletas tripletaBase = new Tripletas(NumeroDeDatos(Matriz), Matriz.length, Matriz[0].length);
                    tripletaBase.CrearTripleta(Matriz);

                    while (j == 0) {

                        System.out.println("Que desea hacer con la tripleta?: ");
                        System.out.println("Ingresar dato<1>");
                        System.out.println("Eliminar dato<2>");
                        System.out.println("Sumar Filas o columnas <3>");
                        System.out.println("Sumar tripletas <4>");
                        System.out.println("Multiplicar tripletas <5>");
                        System.out.println("Mostrar Tripleta <6>");
                        System.out.println("Sumar Forma 2 + Tripleta = Forma 1 <7>");
                        System.out.println("Salir<8>");
                        int opc = lea.nextInt();

                        switch (opc) {

                            case 1:

                                tripletaBase.IngresarDato();

                                break;

                            case 2:

                                tripletaBase.EliminarDato();

                                break;

                            case 3:

                                tripletaBase.SumarFilasColumnas();

                                break;

                            case 4:

                                int MatrizSuma[][];
                                MatrizSuma = CrearMatrizSParaSuma(Matriz.length, Matriz[0].length);
                                Tripletas tripletaSuma = new Tripletas(NumeroDeDatos(MatrizSuma), MatrizSuma.length, MatrizSuma[0].length);
                                tripletaBase.CrearTripleta(MatrizSuma);

                                tripletaBase.SumaTripletas(tripletaSuma);
                                break;

                            case 5:

                                int MatrizMultiplicar[][];
                                MatrizMultiplicar = CrearMatrizParaMultiplicar(Matriz[0].length, Random());
                                Tripletas tripletaMultiplicar = new Tripletas(NumeroDeDatos(MatrizMultiplicar), MatrizMultiplicar.length, MatrizMultiplicar[0].length);
                                tripletaMultiplicar.CrearTripleta(MatrizMultiplicar);

                                tripletaBase.MultiplicarEstaMonda(tripletaMultiplicar);
                                break;

                            case 6:

                                tripletaBase.MostrarTripleta();

                                break;

                            case 7:

                                int MatrizSumaForma2[][];
                                MatrizSumaForma2 = CrearMatrizSParaSuma(Matriz.length, Matriz[0].length);
                                Forma2 Forma2Suma = new Forma2();
                                Forma2Suma.crearForma2(MatrizSumaForma2);

                                tripletaBase.SumarForma2ConTripletas(Forma2Suma);

                                break;
                                
                                case 8:

                                j = 1;

                                break;

                            default:

                                System.out.println("Opcion invalida. ");

                                break;

                        }
                    }
                    break;
                case 2:
                    Matriz = CrearMatriz();
                    Forma1 forma1Base = new Forma1();
                    forma1Base.crearForma1(Matriz);

                    while (j == 0) {

                        System.out.println("Que desea hacer con el forma 1?: ");
                        System.out.println("Ingresar dato<1>");
                        System.out.println("Eliminar dato<2>");
                        System.out.println("Sumar Filas o columnas <3>");
                        System.out.println("Sumar forma 1 <4>");
                        System.out.println("Multiplicar forma 1 <5>");
                        System.out.println("Mostrar forma 1 <6>");
                        System.out.println("Salir<7>");
                        int opc = lea.nextInt();

                        switch (opc) {

                            case 1:

                                forma1Base.ingresarDato();

                                break;

                            case 2:

                                forma1Base.eliminarDato();

                                break;

                            case 3:

                                forma1Base.sumaFilaColumna();

                                break;

                            case 4:

                                int MatrizSuma[][];
                                MatrizSuma = CrearMatrizSParaSuma(Matriz.length, Matriz[0].length);
                                Forma1 forma1Suma = new Forma1();
                                forma1Suma.crearForma1(MatrizSuma);

                                forma1Base.sumaForma1(forma1Suma);
                                break;

                            case 5:

                                int MatrizMultiplicar[][];
                                MatrizMultiplicar = CrearMatrizParaMultiplicar(forma1Base.punta.getColumna(), Random());
                                Forma1 forma1Multiplicar = new Forma1();
                                forma1Multiplicar.crearForma1(MatrizMultiplicar);

                                forma1Base.multiplicarForma1(forma1Multiplicar);
                                break;

                            case 6:

                                forma1Base.mostrarForma1();

                                break;

                            case 7:

                                j = 1;

                                break;

                            default:

                                System.out.println("Opcion invalida. ");

                                break;

                        }
                    }
                    break;
                case 3:
                    Matriz = CrearMatriz();
                    Forma2 forma2Base = new Forma2();
                    forma2Base.crearForma2(Matriz);

                    while (j == 0) {

                        System.out.println("Que desea hacer con el forma 2?: ");
                        System.out.println("Ingresar dato<1>");
                        System.out.println("Eliminar dato<2>");
                        System.out.println("Sumar Filas o columnas <3>");
                        System.out.println("Sumar forma 1 <4>");
                        System.out.println("Multiplicar forma 1 <5>");
                        System.out.println("Mostrar forma 2 <6>");
                        System.out.println("Salir<7>");
                        int opc = lea.nextInt();

                        switch (opc) {

                            case 1:

                                forma2Base.ingresarDato();

                                break;

                            case 2:

                                forma2Base.eliminarDato();

                                break;

                            case 3:

                                forma2Base.sumarFilasColumnas();

                                break;

                            case 4:

                                int MatrizSuma[][];
                                MatrizSuma = CrearMatrizSParaSuma(Matriz.length, Matriz[0].length);
                                Forma2 forma2Suma = new Forma2();
                                forma2Suma.crearForma2(MatrizSuma);
                                forma2Base.sumarForma2(forma2Suma);
                                break;

                            case 5:

                                int MatrizMultiplicar[][];
                                MatrizMultiplicar = CrearMatrizParaMultiplicar(Matriz[0].length, Random());
                                Forma2 forma2Multiplicar = new Forma2();
                                forma2Multiplicar.crearForma2(MatrizMultiplicar);

                                forma2Base.multiplicarForma2(forma2Multiplicar);
                                break;

                            case 6:

                                forma2Base.mostrarForma2();

                                break;

                            case 7:

                                j = 1;

                                break;

                            default:

                                System.out.println("Opcion invalida. ");

                                break;

                        }
                    }
                    break;
                case 4:
                    i = 1;
                    break;
                default:
                    System.out.println("Opcion incorrecta papito");
                    break;

            }
        }

    }

    static int Random() {

        int filas = (int) (Math.random() * 10 + 1);

        return filas;
    }

    static int[][] CrearMatrizParaMultiplicar(int Filas, int Columnas) {

        int MR[][];

        int i = 0;
        int j = 0;
        int Random;

        MR = new int[Filas][Columnas];

        while (i < MR.length) {
            j = 0;

            while (j < MR[0].length) {
                Random = (int) (Math.random() * 5);
                if (Random == 0 || Random == 1 || Random == 2) {
                    MR[i][j] = 0;

                } else {
                    Random = (int) (Math.random() * 200 - 100);
                    if (Random != 0) {

                        MR[i][j] = Random;

                    } else {
                        Random = (int) (Math.random() * 100 + 1);
                        MR[i][j] = Random;

                    }

                }
                j++;

            }
            i++;
        }

        return MR;
    }

    static int[][] CrearMatrizSParaSuma(int Filas, int Columnas) {

        int MR[][];

        int i = 0;
        int j = 0;
        int Random;

        MR = new int[Filas][Columnas];

        while (i < MR.length) {
            j = 0;

            while (j < MR[0].length) {
                Random = (int) (Math.random() * 5);
                if (Random == 0 || Random == 1 || Random == 2) {
                    MR[i][j] = 0;

                } else {
                    Random = (int) (Math.random() * 200 - 100);
                    if (Random != 0) {

                        MR[i][j] = Random;

                    } else {
                        Random = (int) (Math.random() * 100 + 1);
                        MR[i][j] = Random;

                    }

                }
                j++;

            }
            i++;
        }

        return MR;
    }

    static int[][] CrearMatriz() {

        int MR[][];

        int i = 0;
        int j = 0;
        int Random;

        MR = new int[Random()][Random()];

        while (i < MR.length) {
            j = 0;

            while (j < MR[0].length) {
                Random = (int) (Math.random() * 5);
                if (Random == 0 || Random == 1 || Random == 2) {
                    MR[i][j] = 0;

                } else {
                    Random = (int) (Math.random() * 200 - 100);
                    if (Random != 0) {

                        MR[i][j] = Random;

                    } else {
                        Random = (int) (Math.random() * 100 + 1);
                        MR[i][j] = Random;

                    }

                }
                j++;

            }
            i++;
        }

        return MR;
    }

    static int NumeroDeDatos(int[][] MR) {
        int i = 0;
        int j = 0;
        int Cont = 0;

        while (i < MR.length) {
            j = 0;

            while (j < MR[0].length) {
                if (MR[i][j] != 0) {

                    Cont++;

                }
                j++;

            }
            i++;
        }

        return Cont;
    }

}
