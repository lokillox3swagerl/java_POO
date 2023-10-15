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
    String texto;
    
    public Pregunta() {
        this.peso = 0;
        this.texto = " "; 
    }
    public Pregunta(String texto,int peso) {
        this.texto = texto;
        this.peso = peso;
    }
    public int getPeso() {
        return peso;
    }
    public void setPeso(int valor){
        this.peso = valor;       
    }
    public String getText(){
        return texto;
    }

    public abstract void buscar(usuario usuario);
}
