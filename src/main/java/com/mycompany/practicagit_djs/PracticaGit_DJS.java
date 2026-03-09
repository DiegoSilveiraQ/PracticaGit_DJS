/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practicagit_djs;

import java.util.Scanner;

/**
 *
 * @author Pomuch22
 */
public class PracticaGit_DJS {

    public static void main(String[] args) {
        Scanner cin = new Scanner (System.in);
        System.out.println("---Sistema de Gestion---");
       System.out.println("Bienvenido, Usuario Estudiante.");
       
       int n1, n2,suma;
       
       System.out.println("introduce el primer numero: ");
       n1 = cin.nextInt ();
       
       System.out.println("introducir segundo numero: ");
       n2 = cin.nextInt ();
       
       suma = n1 + n2 ;
       
       System.out.println("El resultado es: " + suma);
       
       
       
    }
}
