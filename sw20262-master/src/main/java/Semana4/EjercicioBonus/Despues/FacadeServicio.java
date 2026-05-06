/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Semana4.EjercicioBonus.Despues;

/**
 *
 * @author ADM
 */
public class FacadeServicio {
    private AdapterExcel excel;
    private AdapterPdf pdf;

    public FacadeServicio() {
        this.excel = new AdapterExcel();
        this.pdf = new AdapterPdf();
    }
    
    public void GenerarReporeExcel(String nombre){
        excel.CrearDocumento(nombre);
    }
    
    public void GenerarReporePdf(String nombre){
        pdf.CrearDocumento(nombre);
    }
    
    
}
