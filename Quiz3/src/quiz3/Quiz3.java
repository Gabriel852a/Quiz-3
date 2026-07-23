/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quiz3;

import javax.swing.JOptionPane;

/**
 *
 * @author Laboratorio
 */
public class Quiz3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String[] productos = {
            "Arroz", "Azucar", "Leche"
        };
        Tienda tienda = new Tienda(productos);
        tienda.Aleatorio();
        JOptionPane.showMessageDialog(null, tienda.resultados());
        JOptionPane.showMessageDialog(null, tienda.result());
        
        //no se que pasó, estaba funcionando todo y agregué lo último y dejo de servir, no tuve tiempo para corregir.
    }
    
}
