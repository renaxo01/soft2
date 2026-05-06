/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Semana4.EjercicioBonus.Despues;

/**
 *
 * @author ADM
 */
public class AdapterExcel implements Servicio{
    private ServicioExcel excel;

    public AdapterExcel() {
        this.excel = new ServicioExcel(); 
    }

    @Override
    public void CrearDocumento(String nombre) {
        excel.crearExcel(nombre);
    }
    
}
