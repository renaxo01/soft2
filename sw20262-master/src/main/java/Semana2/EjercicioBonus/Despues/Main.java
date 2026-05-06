/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Semana2.EjercicioBonus.Despues;

/**
 *
 * @author ADM
 */
public class Main {
    public static void main(String[] args) {
        Cliente r1 = new Regular();
        Cliente v1 = new Vip();
        Cliente p1 = new Premium();
        
        System.out.println(r1.CalcularDescuento(100));
        System.out.println(v1.CalcularDescuento(100));
        System.out.println(p1.CalcularDescuento(100));
    }
    
}
