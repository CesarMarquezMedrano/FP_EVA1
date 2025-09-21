/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_25_bisiesto;

import java.util.Scanner;
public class EVA1_25_BISIESTO {

    public static void main(String[] args) {
        // TODO code application logic here
    Scanner captu = new Scanner(System.in);
    int anio, resi4, resi100, resi400;
    System.out.println("Ingrese el anio: ");
    anio = captu.nextInt();
    resi4 = anio % 4;
    resi100 = anio % 100;
    resi400 = anio % 400;
    if (resi4 == 0){
       if (resi100 == 0){
          if (resi400 == 0){
              System.out.println("El año " + anio + " es bisiesto");
          }else{
          System.out.println("El año " + anio + " no es bisiesto");
       }
       }else{
       System.out.println("El año " + anio + " es bisiesto");
                  }
    }else{
   System.out.println("El año " + anio + " no es bisiesto");
    }}
       
       
       }
       
    
        
    
        
   
    
    
    
    
    
    
    

   
    
    

