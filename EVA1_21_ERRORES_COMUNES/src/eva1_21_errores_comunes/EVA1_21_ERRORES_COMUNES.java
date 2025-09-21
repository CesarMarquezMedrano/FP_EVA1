/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_21_errores_comunes;

/**
 *
 * @author cmarq
 */
public class EVA1_21_ERRORES_COMUNES {

    public static void main(String[] args) {
        // TODO code application logic here
        int num1= 1, num2 = 2;
       if (num1 > num2);
       System.out.println("ups, fuera del if");
       
       if(num1 > num2)
           if(num1 > num2)
               System.out.println("Num1 es mayor");
           else 
               System.out.println("Num2 es mayor");
       
       if (num1 > num2){
        System.out.println("Num1 es mayor");
        }else{
        System.out.println("Num2 es mayor");
        }
    }
    
}
