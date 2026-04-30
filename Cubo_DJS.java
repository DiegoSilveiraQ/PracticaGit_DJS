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
public class Cubo_DJS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
                
        for(int n=1; n<=10;n++){
        System.out.print("teclee u numero: ");
        
        int num=scanner.nextInt();
        int cubo = num * num * num;
        int cuarta = cubo*num;
        
        System.out.println("El cubo del numero es:"+cubo);
        
        System.out.println("La cuarta del numero es:"+cuarta);
        }
        scanner.close();
       
    }
    
}
