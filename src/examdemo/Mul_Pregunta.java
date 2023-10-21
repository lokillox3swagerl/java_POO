
package examdemo;
import java.util.Scanner;
import java.util.ArrayList;

public class Mul_Pregunta extends Pregunta{
   Scanner scanner = new Scanner(System.in);
   ArrayList<String> respuestas;
    public Mul_Pregunta() {
        // Llama al constructor de la clase padre que no requiere valores
        super();
        respuestas = new ArrayList<>();
    }
   public Mul_Pregunta (String texto, int peso){
    super(texto,peso);
    respuestas = new ArrayList<>();
   }
   public void agregarRespuestas(String respuesta){
    respuestas.add(respuesta);
   }
    public void buscar(usuario usuario){
        Mul_Pregunta pregunta1 = new Mul_Pregunta("\n¿De que color es el agua?\n",2);
        pregunta1.agregarRespuestas("a) Color blanco");
        pregunta1.agregarRespuestas("b) incoloro");
        pregunta1.agregarRespuestas("c) azul");
        Mul_Pregunta pregunta2 = new Mul_Pregunta("¿Que ruido hacen las girafas?",3);
        pregunta2.agregarRespuestas("a) Maullan");
        pregunta2.agregarRespuestas("b) No emiten ruidos");
        pregunta2.agregarRespuestas("c) Gruñen");
        Mul_Pregunta pregunta3 = new Mul_Pregunta("¿De que compañia pertenece la marca 'kapo'?",4);
        pregunta3.agregarRespuestas("a) Coca-Cola");
        pregunta3.agregarRespuestas("b) P&G");
        pregunta3.agregarRespuestas("c) Andina");        
        //String textoIngresado = scanner.nextLine();
        System.out.println("\nPreguntas de seleccion multiples!\n");
        for (int i = 1; i <4; i++){
            switch (i) {
                case 1:
                    System.out.println(pregunta1.texto);
                    for (String j : pregunta1.respuestas) {
                        System.out.println(j);
                    }
                    String textoIngresado = scanner.nextLine();
                    if (textoIngresado.equalsIgnoreCase("b")){    
                        int p = pregunta1.getPeso();                
                        usuario.cambiarPuntaje(p);
                        System.out.println("respuesta correcta!\n");    
                    }else{
                        System.out.println("\nIncorrecto... La respuesta correcta era = " + pregunta1.respuestas.get(1));

                    }
                    break;
                case 2:
                    System.out.println(pregunta2.texto);
                    for (String j : pregunta2.respuestas) {
                        System.out.println(j);
                    }
                    textoIngresado = scanner.nextLine();
                    if (textoIngresado.equalsIgnoreCase("b")){    
                        int p = pregunta2.getPeso();                
                        usuario.cambiarPuntaje(p);
                        System.out.println("respuesta correcta!");    
                    }else{
                        System.out.println("Incorrecto... La respuesta correcta era = " + pregunta2.respuestas.get(1));

                    }
                    break;
                case 3:
                    System.out.println(pregunta3.texto);
                    for (String j : pregunta3.respuestas) {
                        System.out.println(j);
                    }
                    textoIngresado = scanner.nextLine();
                    if (textoIngresado.equalsIgnoreCase("a")){    
                        int p = pregunta3.getPeso();                
                        usuario.cambiarPuntaje(p);
                        System.out.println("respuesta correcta!");    
                    }else{
                        System.out.println("Incorrecto... La respuesta correcta era = " + pregunta3.respuestas.get(0));

                    }
                    break;
                default:
                System.out.println("er0rr");
                    break;
            }
        }    
    }    
}
