/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ciclicas_djs;

import java.util.Scanner;

/**
 *
 * @author Pomuch22
 */
public class EDAD_DJS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        for(int n=1;n<=30;n++){
         System.out.print("Teclee el año actual:");
         
         int fec_act = scanner.nextInt();
         
         System.out.print("Teclee su fecha de nacimiento");
         
         int fec_nac = scanner.nextInt();
         
         int edad = fec_act - fec_nac;
         
         System.out.println("Tu edad es:"+edad);
    }
     scanner.close();
    }
   
}
