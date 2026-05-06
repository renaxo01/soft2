/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Semana4.Ejercicio1.Despues;

/**
 *
 * @author ADM
 */
public class AdapterStripe implements Pago{
    
    private PagoStripe stripe;

    public AdapterStripe(PagoStripe stripe) {
        this.stripe = stripe;
    }

    @Override
    public void realizarPago(double monto, String moneda) {
        if (!moneda.equalsIgnoreCase("USD")) {
            monto= ConvertirUSD(monto, moneda);
        }
        stripe.pay(monto);
    }
    
    public double ConvertirUSD(double monto, String moneda){
        if (moneda.equalsIgnoreCase("EUR")) {
            return monto*1.10;
        }
        return monto;
    }
}
