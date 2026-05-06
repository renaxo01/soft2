/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Semana4.EjercicioBonus.Despues;

/**
 *
 * @author ADM
 */
public class Main {
    
    public static void main(String[] args) {
         FacadeServicio f1 = new FacadeServicio();
         
         f1.GenerarReporeExcel("YA valio");
         f1.GenerarReporePdf("Ya valio mas");
    }
    
    
    
}
