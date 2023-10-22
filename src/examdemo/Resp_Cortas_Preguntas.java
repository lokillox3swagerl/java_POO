package examdemo;

import java.util.ArrayList;
import java.util.Scanner;


public class Resp_Cortas_Preguntas extends Pregunta{
    Scanner scanner = new Scanner(System.in);
    ArrayList<String> respuestas;
    ArrayList<String> respuestaCorrecta;
    public Resp_Cortas_Preguntas(){
        super();
        respuestas = new ArrayList<>();
    }
    public Resp_Cortas_Preguntas(String texto, int peso){
        super(texto, peso);
        respuestas = new ArrayList<>();
        respuestaCorrecta = new ArrayList<>();
    }
    public void agregarRespuestas(String respuesta){
        respuestas.add(respuesta);
    }
    public void respuestaCorrecta(String correcta){
        respuestaCorrecta.add(correcta);
   }
    public Resp_Cortas_Preguntas inicializarPreguntas(int i){
        switch(i){
            case 1:
                Resp_Cortas_Preguntas pregunta1 = new Resp_Cortas_Preguntas("¿Cuántos días tiene febrero en un año bisiesto?", 1);
                pregunta1.respuestas.add("29");
                pregunta1.respuestaCorrecta("29");
                return pregunta1;
            case 2:
                Resp_Cortas_Preguntas pregunta2 = new Resp_Cortas_Preguntas("¿Cuál es la capital de Francia?", 2);
                pregunta2.respuestas.add("Paris");
                pregunta2.respuestaCorrecta("Paris");
                return pregunta2;
            case 3:
                Resp_Cortas_Preguntas pregunta3 = new Resp_Cortas_Preguntas("¿Cuál es el símbolo químico del oxígeno?", 3);
                pregunta3.respuestas.add("O");
                pregunta3.respuestaCorrecta("O");
                return pregunta3;
            default:
                System.out.println("Error");
                break;
        }
        return null;
    }

    public void buscar(usuario usuario){

        System.out.println("\nPreguntas de respuesta corta!\n");
        for (int i = 1; i <4; i++){
            Resp_Cortas_Preguntas aux = inicializarPreguntas(i);
            switch (i) {
                case 1:
                    System.out.println(aux.texto);
                    String textoIngresado = scanner.nextLine();
                    if (textoIngresado.equalsIgnoreCase(aux.respuestaCorrecta.get(0))){    
                        int p = aux.getPeso();                
                        usuario.cambiarPuntaje(p);
                        System.out.println("\nrespuesta correcta!\n");    
                    }else{
                        System.out.println("\nIncorrecto... La respuesta correcta era = " + aux.respuestas.get(0));
                    }
                    break;
                case 2:
                    System.out.println(aux.texto);
                    textoIngresado = scanner.nextLine();
                    if (textoIngresado.equalsIgnoreCase(aux.respuestaCorrecta.get(0))){    
                        int p = aux.getPeso();                
                        usuario.cambiarPuntaje(p);
                        System.out.println("\nrespuesta correcta!\n");    
                    }else{
                        System.out.println("\nIncorrecto... La respuesta correcta era = " + aux.respuestas.get(0));
                    }
                    break;
                case 3:
                    System.out.println(aux.texto);
                    textoIngresado = scanner.nextLine();
                    if (textoIngresado.equalsIgnoreCase(aux.respuestaCorrecta.get(0))){    
                        int p = aux.getPeso();                
                        usuario.cambiarPuntaje(p);
                        System.out.println("\nrespuesta correcta!\n");    
                    }else{
                        System.out.println("\nIncorrecto... La respuesta correcta era = " + aux.respuestas.get(0));

                    }
                    break;
                default:
                System.out.println("er0rr");
                    break;
            }
        } 
    }
    
}