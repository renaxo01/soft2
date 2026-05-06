/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Semana2.EjercicioBonus.Despues;

/**
 *
 * @author ADM
 */
public class Vip implements Cliente {

    @Override
    public double CalcularDescuento(double monto) {
        return monto * 0.10;
    }
    
}
