/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examdemo;

/**
 *
 * @author rgera
 */
public abstract class Pregunta {
    int peso;
    
    public Pregunta() {
        this.peso = 0; 
    }
    public int getPeso() {
        return peso;
    }
    public void setPeso(int valor){
        this.peso = valor;       
    }    
}//sis
