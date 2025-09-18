/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_16_numero.mayor;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class EVA1_16_NUMEROMAYOR {

 
    public static void main(String[] args) {
        int num1, num2;
        Scanner captu = new Scanner(System.in);
        System.out.println("captura el numero 1:");
        num1 = captu.nextInt();
        System.out.println("captura el numero2:");
        num2 = captu.nextInt();
        if(num1 > num2){
          System.out.println("el numero mayor es:");
           System.out.println(num1);}{
        else
           
            System.out.println("el numero mayor es:");
             System.out.println(num2);
              System.out.println("los numeros son iguales");
        }
    }
    
}
