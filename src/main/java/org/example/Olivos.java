package org.example;

import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Olivos {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        Random aleatorio = new Random();
        boolean estado = true;
        int resultadokg = 0;
        double resultadoL = 0;
        int hilera=0;
        int num = 0;
        int num2 = 0;
        int pos1 = 0;
        int pos2=0;

        System.out.println("********* BIENVENIDO AL OLIVOMETRO *********");
        System.out.println("Introduce el tamaño del bancal...");
        System.out.println("Ancho:");
        //int ancho = entrada.nextInt();
        System.out.println("Largo:");
        //int largo = entrada.nextInt();

        //String matriz[][] = new String[largo][ancho];
        String matriz[][] = {{"40","17"},{"50","32"}};
        /*entrada.nextLine();

            System.out.println("Introduce (por hileras) los kg por árbol de tu bancal:");
            for (int i = 0; i < matriz.length; i++) {
                String fila[] = entrada.nextLine().split(" ");
                    for (int j = 0; j < matriz[0].length; j++) {
                        int fila_int = Integer.parseInt(fila[j]);
                        if ( fila_int >= 50 &&  fila_int >= 1){
                            matriz[i][j] = fila[j];
                        }else {
                        }
                }

        }*/
        //1
        System.out.println("===============");
        System.out.println("MAPA de tu bancal actual: ");
        for (String i[] : matriz){
            for (String j : i){
                System.out.print(j + " ");
            }
            System.out.println(" ");
        }
        //2 a
        System.out.println(" ============");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                num = Integer.parseInt(matriz[i][j]);
                resultadokg += num;
                resultadoL = num/8;
            }

        }
        System.out.println("Total kg generados: " + resultadokg + " Kg");
        System.out.println("Total de L generados: " + resultadoL + " L");
        //2 b
        System.out.println("Litros por hilera...");
        for (int i = 0; i < matriz.length; i++) {
            hilera = 0;
            for (int j = 0; j < matriz[i].length; j++) {
                num = Integer.parseInt(matriz[i][j]);
                hilera += num;
            }
            System.out.println("- Hilera " + (i+1) + ": " + hilera + " L");
        }
        //2 c y d
        System.out.println("Olivos más productivos (>35Kg): ");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                num = Integer.parseInt(matriz[i][j]);
                if ( num >= 35){
                    System.out.println("-En la posicion ("+i +","+ j + ") con " + matriz[i][j] + "Kg");

                    if (num > num2){
                        num2 = num;
                        pos1=i;
                        pos2=j;
                    }
                }
            }
        }
        System.out.println("Olivo TOP (" + num2 + "Kg generados) en la posicion (" + pos1 +","+pos2+") del bancal..." );
        System.out.println("=============");
        //e
        String matriz2[][] = matriz.clone();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                num = Integer.parseInt(matriz[i][j]);
                if (num<5){
                    matriz2[i][j] = "X";
                }else {
                    matriz2[i][j] = "O";
                }
            }
        }
        System.out.println("MAPA para replantar: ");
        for (String i[] : matriz2){
            for (String j : i){
                System.out.print(j);
            }
            System.out.println(" ");
        }
        //f
        String matriz3[][] = matriz.clone();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz2[i][j].equals("X")){
                    matriz3[i][j] = Integer.toString(aleatorio.nextInt(15,36));
                }
            }
        }
        System.out.println("=============");
        System.out.println("MAPA estimacióc después de replantar: ");
        for (String i[] : matriz3){
            for (String j : i){
                System.out.print(j + " ");
            }
            System.out.println(" ");
        }
    }
}
