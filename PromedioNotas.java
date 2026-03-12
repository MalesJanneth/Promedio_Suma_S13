/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.promedionotas;

/**
 *
 * @author TALIA MALES
 */
public class PromedioNotas {

    public static double PromedioNotas (double a, double b) {
        return (a+b)/2;   
    }
    public static void main (String[]args){
        System.out.println("Promedio: "+PromedioNotas(9.5,10));
    }
}
