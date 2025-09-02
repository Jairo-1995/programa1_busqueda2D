/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa1_busqueda2d.java;

/**
 *
 * @author Jairo Mamallacta
 */
public class Programa1_busqueda2DJava {

    public static void main(String[] args) {
        int [][] matriz ={
            {2, 6, 9},
            {3, 5, 8},
            {0, 4, 1},
                };
    int valorbuscado = 4;
    int [] posicion = buscarvalor( matriz, valorbuscado);
    if (posicion [0] != -1){
     System.out.println("el valor " +valorbuscado+ " se encontro en la posicion ["+ posicion [0]+ "," + posicion [1]+ "]");
    } else{
      System.out.println("el valor "+  valorbuscado + " no se encontro en la matriz.");
    }
    }   

    private static int[] buscarvalor(int[][] matriz, int valor) {
     for ( int i= 0 ; i< matriz.length; i++){
      for (int j=0; j<matriz[i].length; j++) {
         if (matriz[i][j] == valor){
             return new int []{i,j};
         }
      }
         }
             return new int []{-1, -1};
      
      }
    
}

