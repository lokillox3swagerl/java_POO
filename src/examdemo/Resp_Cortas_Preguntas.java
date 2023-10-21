/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examdemo;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * 
 * @author rgera
 */
public class Resp_Cortas_Preguntas extends Pregunta{
    Scanner scanner = new Scanner(System.in);
    ArrayList<String> resp;

    public Resp_Cortas_Preguntas(){
        super();
        resp = new ArrayList<>();
    }
    public Resp_Cortas_Preguntas(String texto, int peso){
        super(texto, peso);
        resp = new ArrayList<>();
    }
    public void agregarRespuestas(String respuesta){
        resp.add(respuesta);
       }

    public void buscar(usuario usuario){
        Resp_Cortas_Preguntas pregunta1 = new Resp_Cortas_Preguntas("¿Cuántos días tiene febrero en un año bisiesto?", 1);
        pregunta1.resp.add("29");
        Resp_Cortas_Preguntas pregunta2 = new Resp_Cortas_Preguntas("¿Cuál es la capital de Francia?", 2);
        pregunta2.resp.add("Paris");
        Resp_Cortas_Preguntas pregunta3 = new Resp_Cortas_Preguntas("¿Cuál es el símbolo químico del oxígeno?", 3);
        pregunta3.resp.add("O");

        System.out.println("\nPreguntas de respuesta corta!\n");
        for (int i = 1; i <4; i++){
            switch (i) {
                case 1:
                    System.out.println(pregunta1.texto);
                    String textoIngresado = scanner.nextLine();
                    if (textoIngresado.equalsIgnoreCase("29")){    
                        int p = pregunta1.getPeso();                
                        usuario.cambiarPuntaje(p);
                        System.out.println("respuesta correcta!");    
                    }else{
                        System.out.println("Incorrecto... La respuesta correcta era = " + pregunta1.resp.get(0));
                    }
                    break;
                case 2:
                    System.out.println(pregunta2.texto);
                    textoIngresado = scanner.nextLine();
                    if (textoIngresado.equalsIgnoreCase("Paris")){    
                        int p = pregunta2.getPeso();                
                        usuario.cambiarPuntaje(p);
                        System.out.println("respuesta correcta!");    
                    }else{
                        System.out.println("Incorrecto... La respuesta correcta era = " + pregunta2.resp.get(0));
                    }
                    break;
                case 3:
                    System.out.println(pregunta3.texto);
                    textoIngresado = scanner.nextLine();
                    if (textoIngresado.equalsIgnoreCase("O")){    
                        int p = pregunta3.getPeso();                
                        usuario.cambiarPuntaje(p);
                        System.out.println("respuesta correcta!");    
                    }else{
                        System.out.println("Incorrecto... La respuesta correcta era = " + pregunta3.resp.get(0));

                    }
                    break;
                default:
                System.out.println("er0rr");
                    break;
            }
        } 
    }
    
}