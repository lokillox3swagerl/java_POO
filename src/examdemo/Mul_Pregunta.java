package examdemo;

import java.util.Scanner;
import java.util.ArrayList;

public class Mul_Pregunta extends Pregunta{
   Scanner scanner = new Scanner(System.in);
   ArrayList<String> respuestas;
   ArrayList<String> respuestaCorrecta;
    public Mul_Pregunta() {
        // Llama al constructor de la clase padre que no requiere valores
        super();
        respuestas = new ArrayList<>();
        respuestaCorrecta = new ArrayList<>();
    }
   public Mul_Pregunta (String texto, int peso){
    super(texto,peso);
    respuestas = new ArrayList<>();
    respuestaCorrecta = new ArrayList<>();
   }
   public void agregarRespuestas(String respuesta){
    respuestas.add(respuesta);
   }
   public void respuestaCorrecta(String correcta){
        respuestaCorrecta.add(correcta);
   }
   public Mul_Pregunta inicializarPreguntas(int i){
        switch(i){
            case 1:
        Mul_Pregunta pregunta1 = new Mul_Pregunta("\n¿De que color es el agua?\n",2);
        pregunta1.agregarRespuestas("a) Color blanco");
        pregunta1.agregarRespuestas("b) incoloro");
        pregunta1.agregarRespuestas("c) azul");
        pregunta1.respuestaCorrecta("b");
        //System.out.println(pregunta1.respuestaCorrecta.get(0));
        return pregunta1;
            case 2:
        Mul_Pregunta pregunta2 = new Mul_Pregunta("¿Que ruido hacen las girafas?",3);
        pregunta2.agregarRespuestas("a) Maullan");
        pregunta2.agregarRespuestas("b) No emiten ruidos");
        pregunta2.agregarRespuestas("c) Gruñen");
        pregunta2.respuestaCorrecta("b");
        return pregunta2;
            case 3:
        Mul_Pregunta pregunta3 = new Mul_Pregunta("¿De que compañia pertenece la marca 'kapo'?",4);
        pregunta3.agregarRespuestas("a) Coca-Cola");
        pregunta3.agregarRespuestas("b) P&G");
        pregunta3.agregarRespuestas("c) Andina"); 
        pregunta3.respuestaCorrecta("a");
        return pregunta3;
        }
        return null;
   }
    public void buscar(usuario usuario){
        System.out.println("\nPreguntas de seleccion multiples!\n");
        for (int i = 1; i <4; i++){
            Mul_Pregunta aux =inicializarPreguntas(i);
            switch (i) {
                case 1:
                    System.out.println(aux.texto);
                    for (String j : aux.respuestas) {
                        System.out.println(j);
                    }
                    String textoIngresado = scanner.nextLine();
                    if (textoIngresado.equalsIgnoreCase(aux.respuestaCorrecta.get(0))){    
                        int p = aux.getPeso();                
                        usuario.cambiarPuntaje(p);
                        System.out.println("respuesta correcta!\n");    
                    }else{
                        System.out.println("\nIncorrecto... La respuesta correcta era = " + aux.respuestas.get(1));

                    }
                    break;
                case 2:
                    System.out.println(aux.texto);
                    for (String j : aux.respuestas) {
                        System.out.println(j);
                    }
                    textoIngresado = scanner.nextLine();
                    if (textoIngresado.equalsIgnoreCase(aux.respuestaCorrecta.get(0))){    
                        int p = aux.getPeso();                
                        usuario.cambiarPuntaje(p);
                        System.out.println("respuesta correcta!");    
                    }else{
                        System.out.println("Incorrecto... La respuesta correcta era = " + aux.respuestas.get(1));

                    }
                    break;
                case 3:
                    System.out.println(aux.texto);
                    for (String j : aux.respuestas) {
                        System.out.println(j);
                    }
                    textoIngresado = scanner.nextLine();
                    if (textoIngresado.equalsIgnoreCase(aux.respuestaCorrecta.get(0))){    
                        int p = aux.getPeso();                
                        usuario.cambiarPuntaje(p);
                        System.out.println("respuesta correcta!");    
                    }else{
                        System.out.println("Incorrecto... La respuesta correcta era = " + aux.respuestas.get(0));

                    }
                    break;
                default:
                System.out.println("er0rr");
                    break;
            }
        }    
    }    
}
