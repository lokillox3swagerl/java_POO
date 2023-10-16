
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
        int cont = 0;
        Mul_Pregunta pregunta1 = new Mul_Pregunta("\nque color es el agua?\n",2);
        pregunta1.agregarRespuestas("a) Color blanco");
        pregunta1.agregarRespuestas("b) incoloro");
        pregunta1.agregarRespuestas("c) azul");
        //Mul_Pregunta pregunta2 = new Mul_Pregunta("que ruido hacen las girafas",3);
        //Mul_Pregunta pregunta3 = new Mul_Pregunta("de que compañia pertenece la marca 'kapo'",4);
        //String textoIngresado = scanner.nextLine();
        System.out.println("\nPreguntas de seleccion multiples!\n");
        System.out.println(pregunta1.texto);
        for (String j : pregunta1.respuestas) {
            System.out.println(j);
        }
        for (String i : respuestas) {
            System.out.println(i + "\n");
        }
        String textoIngresado = scanner.nextLine();
        for (String i : pregunta1.respuestas) {
            if (textoIngresado.equalsIgnoreCase("b")){    
                int p = pregunta1.getPeso();
                usuario.cambiarPuntaje(p);
                System.out.println("respuesta correcta!");
                break;     
            }else if(cont <= respuestas.size()){ 
                    System.out.println("\nIncorrecto... :c\nla respuesta correcta era = B");
                    break; 
            }
        }
        /*for (int i=0;i<3;i++){
        System.out.println("pregunta "+ i + ":" + pregunta1 + "en la posicion i");
        System.out.println("imprimir aqui las respuestas  para que el usuario vea cual seleccionar 'a,b,c' que deberian estar guardadas en el ArrayList=respuestas");
        String textoIngresado = scanner.nextLine();//aqui leer la respuesta del usuario
            if(textoIngresado == "a"){//si la repsuesta del usuario es correcta
                int p = pregunta1.getPeso();
                usuario.cambiarPuntaje(p);
            }else{
                System.out.println("la respuesta correcta era:");
                //imprimir respuesta correcta
            }
        }*/
    }    
}
