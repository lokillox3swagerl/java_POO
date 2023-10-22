package examdemo;

import java.util.Scanner;

/**
 *
 * @author rgera
 */
public class TFpregunta extends Pregunta {
    private String respuestaCorrecta;

    public TFpregunta(String texto, String respuestaCorrecta, int peso) {
        this.respuestaCorrecta = respuestaCorrecta;
        setPeso(peso);
    }

    public void buscar(usuario usuario) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("\nPregunta de Verdadero o Falso:");
            System.out.println(texto);

            while (true) {
                System.out.print("Responda con 'T' para Verdadero o 'F' para Falso: ");
                String respuestaUsuario = sc.nextLine().toUpperCase();

                if (respuestaUsuario.equals("T") || respuestaUsuario.equals("F")) {
                    if (respuestaUsuario.equals(respuestaCorrecta)) {
                        System.out.println("Respuesta correcta");
                        int p = getPeso();
                        usuario.cambiarPuntaje(p);
                    } else {
                        System.out.println("Respuesta incorrecta. La respuesta es: " + respuestaCorrecta);
                    }
                    break;
                } else {
                    System.out.println("Respuesta no válida. Intente de nuevo.");
                }
            }
        } finally {
            sc.close();
        }
    }

    public void realizarPreguntas(usuario usuario) {
        Scanner sc = new Scanner(System.in);

        try {
            TFpregunta tfpregunta1 = new TFpregunta("Pregunta 1: ¿Java es un lenguaje de programación?", "T", 5);
            TFpregunta tfpregunta2 = new TFpregunta("Pregunta 2: ¿El cielo es verde?", "F", 3);
            TFpregunta tfpregunta3 = new TFpregunta("Pregunta 3: ¿2 + 2 = 4?", "T", 2);

            System.out.println("Comencemos las preguntas de Verdadero y Falso");

            System.out.println(tfpregunta1.texto);
            tfpregunta1.buscar(usuario);

            System.out.println(tfpregunta2.texto);
            tfpregunta2.buscar(usuario);

            System.out.println(tfpregunta3.texto);
            tfpregunta3.buscar(usuario);
        } finally {
            sc.close();
        }
    }

}
