/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_26_operaciones;

/**
 *
 * @author cmarq
 */
public class EVA1_26_OPERACIONES {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //DIVISIONES
    int val1 = 1, val2 = 3;
    int resu;
    resu = val1 / val2;
    System.out.println ("7 / 3 = ");
    System.out.println (resu);
    
    double Val1 = 1, Val2 = 3;
    double Resu;
    Resu = Val1 / Val2;
    System.out.println ("7.0 / 3.0 =");
    System.out.println (Resu);
    //CALCULAR EL RESIDUO
    //RESIDUO = MODULO = %
    int num1 = 2024, num2 = 4;
    int resi;
    resi = num1 % num2;//calculo del residuo
    System.out.println("Residuo de 2024 % 4 = ");
    System.out.println(resi);
    if (resi == 0){//division exacta entre 0
    System.out.println("Puede que sea bisiesto");
    }
    }
    
}
