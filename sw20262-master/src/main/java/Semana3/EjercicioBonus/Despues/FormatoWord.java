/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Semana3.EjercicioBonus.Despues;

/**
 *
 * @author ADM
 */
public class FormatoWord extends Formato{

    @Override
    public Documento CrearDocumento(String nombre) {
        return new word(nombre);
    }
    
}
