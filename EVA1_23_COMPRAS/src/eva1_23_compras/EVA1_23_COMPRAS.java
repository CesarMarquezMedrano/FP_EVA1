/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_23_compras;

import java.util.Scanner;

/**
 *
 * @author cmarq
 */
public class EVA1_23_COMPRAS {
final static String ACCESO = "si";
    public static void main(String[] args) {
        // TODO code application logic here
        String credito, efectivo;
        Scanner captu = new Scanner (System.in);
        System.out.println("Cuenta con credito? si/no");
        credito = captu.nextLine();
        System.out.println("Cuenta con efectivo? si/no");
        efectivo = captu.nextLine();
        if (efectivo.equalsIgnoreCase(ACCESO) || (credito.equalsIgnoreCase(ACCESO))){
        System.out.println("Puede comprar");
        }else{
        System.out.println("No puede comprar");}
           
        
        
        
    }
    
}
