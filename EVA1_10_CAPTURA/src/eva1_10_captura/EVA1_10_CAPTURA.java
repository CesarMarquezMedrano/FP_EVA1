/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_10_captura;

import java.util.Scanner;

/**
 *
 * @author cmarq
 */
public class EVA1_10_CAPTURA {

    public static void main(String[] args) {
 //SOLICITAR LA TEMPERATURA EN FARENHEIT
Scanner input = new Scanner(System.in);
double F,C;
//CAPTURA
System.out.println("temperatura en grados centigrados");
F=input.nextDouble();
 //DARLE LA TEMPERATURA EN GRADOS CENTIGTRADOS
 C=(5*(F-32)/9);
 System.out.println ("La temperatura es:");
 System.out.println (C);
        
    }
    
}
