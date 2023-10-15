
package examdemo;
import java.util.Scanner;
import java.util.ArrayList;

public class Mul_Pregunta extends Pregunta{
   ArrayList<String> respuestas;
   public Mul_Pregunta (String texto, int peso){
    super(texto,peso);
   }
   Scanner scanner = new Scanner(System.in);

   Mul_Pregunta pregunta1 = new Mul_Pregunta("que color es el agua",2);
   Mul_Pregunta pregunta2 = new Mul_Pregunta("que ruido hacen las girafas",3);
   Mul_Pregunta pregunta3 = new Mul_Pregunta("de que compañia pertenece la marca 'kapo'",4);
    public void buscar(usuario usuario){
        //String textoIngresado = scanner.nextLine();
        System.out.println("\nPreguntas de seleccion multiples!\n");
        for (int i=0;i<3;i++){
        System.out.println("pregunta "+ i + ":" + pregunta"en la posicion i");
        System.out.println("imprimir aqui las respuestas  para que el usuario vea cual seleccionar 'a,b,c' que deberian estar guardadas en el ArrayList=respuestas");
        String textoIngresado = scanner.nextLine();//aqui leer la respuesta del usuario
            if(/*la respuesta del usuario es correcta*/){
                int p = pregunta1.getPeso();
                usuario.cambiarPuntaje(p);
            }else{
                System.out.println("la respuesta correcta era:");
                //imprimir respuesta correcta
            }
        }
    }    
}
