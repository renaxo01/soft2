/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Semana3.EjercicioBonus.Despues;

/**
 *
 * @author ADM
 */
public class word implements Documento {
    
    private String nombre;

    public word(String nombre) {
        this.nombre = nombre;
    }


    @Override
    public void Mostrar() {
        System.out.println("Generando word: "+ this.nombre);
    }
    
}
