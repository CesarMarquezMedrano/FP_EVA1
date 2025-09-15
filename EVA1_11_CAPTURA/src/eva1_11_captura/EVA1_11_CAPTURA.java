/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_11_captura;

import java.util.Scanner;

/**
 *
 * @author cmarq
 */
public class EVA1_11_CAPTURA {

    public static void main(String[] args) {
        // TODO code application logic here
        //CALCULO DE VELOCIDAD:
        //SOLICITAR DISTANCIA EN (M) Y TIEMPO EN (S)
        //CALCULA LA VELOCIDAD (M/S)
        //DECLARAR VARYABLE Y SCANNER
        Scanner input = new Scanner (System.in);
        double distancia, velocidad, tiempo, VELOCIDAD;
        
        //SOLICITAR DATOS
        System.out.println("Captura la distancia (en metros):");
        distancia = input.nextDouble();
        System.out.println("Captura el tiempo (en segundos):");
        tiempo = input.nextDouble();
        //REALIZAR CALCULOS
        velocidad = distancia/tiempo;
        //MOSTRAR RESULTADO
        System.out.println("La velocidad en (M/S)es:");
        System.out.println(velocidad);
        VELOCIDAD = velocidad*3.6;
        System.out.println ("La velocidad en (K/H) es:");
        System.out.println(VELOCIDAD);
        
       
        
    }
    
}
