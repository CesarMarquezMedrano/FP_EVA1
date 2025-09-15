/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_15_descuento;

import java.util.Scanner;

/**
 *
 * @author cmarq
 */
public class EVA1_15_DESCUENTO {

    public static void main(String[] args) {
        Scanner captu = new Scanner (System.in);
        double Venta;
        double montoaPagar;
        System.out.println("INGRESE EL MONTO DE LA VENTA:");
        Venta = captu.nextDouble();
        if (Venta > 1000){
        montoaPagar = Venta*0.85;
        System.out.println("El monto a pagar es:");
        System.out.println(montoaPagar);
        }
        
        
        
                
    
    }
        
        
        
        
       
    
    
}
