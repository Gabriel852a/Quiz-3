/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quiz3;

import java.util.Random;

/**
 *
 * @author Laboratorio
 */
public class Tienda {
    private String[] dias;
    private String[] productos;
    private int filas;
    private int columnas;
    private int[][] ventas;
    private Random num;
    

    public Tienda(String[] productos) {
        this.dias = new String[]{
            "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
        };
        this.productos = productos;
        this.filas = 7;
        this.columnas = productos.length;
        this.ventas = new int[filas][columnas];
        this.num = new Random();
    }

    public void Aleatorio() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                ventas[i][j] = num.nextInt(9);
            }
        }
    }

    public int[] total(){
        int[] totales = new int [columnas];
        for (int i = 0; i < columnas; i++) {
            int suma = 0;
            for (int j = 0; j < filas; j++) {
                suma += ventas [j][i];
            }
            totales[i] = suma;
        }
        return totales;
    }
    
    public String resultados(){
        int[] totales = total();
        String resultado = "Ventas de cada día: \n";
        for (int i = 0; i < columnas; i++) {
            resultado += productos[i] + ": " + totales[i];
        }
        return resultado;
    }
    
    public int masVentas(){
        int Mayor = 0;
        int MayorTotal = 1;
        for (int i = 0; i < filas; i++) {
            int suma = sumaFila(i);
            if (suma > MayorTotal){
                MayorTotal = suma;
                Mayor = i;
            }
        }
        return Mayor;
    }
    
    private int sumaFila (int fila){
        int suma = 0;
        for (int i = 0; i < columnas; i++) {
            suma += ventas[fila][i];
        }
        return suma;
    } 
    
    public String result(){
        resultado += "El dia con más ventas fue: " + dias[Mayor] + "Con un total de: " +sumaFila(Mayor);
        return resultado;
            
        }
    }
    
    
    
    
    
    

    
    
    
    public String[] getDias() {
        return dias;
    }

    public void setDias(String[] dias) {
        this.dias = dias;
    }

    public String[] getProductos() {
        return productos;
    }

    public void setProductos(String[] productos) {
        this.productos = productos;
    }

    public int getFilas() {
        return filas;
    }

    public void setFilas(int filas) {
        this.filas = filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public void setColumnas(int columnas) {
        this.columnas = columnas;
    }

    public int[][] getVentas() {
        return ventas;
    }

    public void setVentas(int[][] ventas) {
        this.ventas = ventas;
    }

    @Override
    public String toString() {
        return "Tienda{" + "dias=" + dias + ", productos=" + productos + ", filas=" + filas + ", columnas=" + columnas + ", ventas=" + ventas + '}';
    }

   
    
    
    
}
