/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Semana4.Ejercicio1.Despues;

/**
 *
 * @author ADM
 */
public class Main {
    public static void main(String[] args) {
        
        Pago py1 = new PagoPaypal();
        py1.realizarPago(100, "USD");
        
        PagoStripe pg1 = new PagoStripe();
        
        Pago a = new AdapterStripe(pg1);
        
        a.realizarPago(300, "EUR");
    }
}
