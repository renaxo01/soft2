/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Semana3.EjercicioBonus.Despues;

/**
 *
 * @author ADM
 */
public class Main {
    public static void main(String[] args) {
        Formato pdf1 = new FormatoPdf();
        Formato word1 = new FormatoWord();
        
        
        word1.CrearDocumento("Word_tesis");
        pdf1.CrearDocumento("PDF_tesis");
        
    }
    
}
