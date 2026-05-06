/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Semana4.Ejercicio1.Despues;

/**
 *
 * @author ADM
 */
public class PagoPaypal implements Pago{

    @Override
    public void realizarPago(double monto, String moneda) {
        System.out.println("Pago realizado con PayPal: $" + monto + " " + moneda);
    }
    
}
