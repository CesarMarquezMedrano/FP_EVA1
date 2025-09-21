/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_19_acceso;

import java.util.Scanner;



/**
 *
 * @author cmarq
 */
public class EVA1_19_ACCESO {
final static String ACCESO_USU = "CESAR";
    final static String ACCESO_CONTRA = "1234";
    public static void main(String[] args) {
        // TODO code application logic here
        String usuario, contra;
        Scanner captu = new Scanner (System.in);
        System.out.println("****CONTROL DE ACCESO****");
        System.out.println("Restaurante La Cucaracha crocante");
        System.out.println("Usuario: ");
        usuario = captu.nextLine();
        System.out.println("Contrasena: ");
        contra = captu.nextLine();
        if(usuario.equals(ACCESO_USU)){
            if(contra.equals(ACCESO_CONTRA)){
                System.out.println("ACCESO CONCEDIDO!!");
            }else{
            System.out.println("ACCESO DENEGADO");
                    }
        }else{
        System.out.println("INCORRECTO");}
        
                
    }
    
}
 
    

