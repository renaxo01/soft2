/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Semana4.EjercicioBonus.Despues;

/**
 *
 * @author ADM
 */
public class AdapterPdf implements Servicio{
    private ServicioPDF pdf;

    public AdapterPdf() {
        this.pdf = new ServicioPDF(); 
    }

    @Override
    public void CrearDocumento(String nombre) {
        pdf.generarPDF(nombre);
    }
    
    
}
