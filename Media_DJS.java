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
public class Media_DJS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner =  new Scanner (System.in);
        
                double sum=0;
                
                double baja=9999;
                
        for(int c=1; c<=7;c++){
        System.out.print("Ingresa la calificacion del alumno:");
        double calif = scanner.nextDouble();
        sum = sum + calif;
                
        if(calif<baja){
           baja = calif;
    }
                
    }
    double media = sum / 7;
    System.out.println("La calificacion media es"+media);
    System.out.println("La califiacion mas baja es"+baja);
    
    scanner.close();
}
}
