package examdemo;

import java.util.Scanner;

public class TFpregunta extends Pregunta {
    private String respuestaCorrecta;

    public TFpregunta() {
        super();
    }

    public TFpregunta(String texto, String respuestaCorrecta, int peso) {
        super(texto, peso);
        this.respuestaCorrecta = respuestaCorrecta;
    }
    public TFpregunta inicializarPreguntas(int i){
        switch(i){
            case 1:
        TFpregunta pregunta1 = new TFpregunta("Pregunta 1: ¿Java es un lenguaje de programación?", "T", 5);
        return pregunta1;
            case 2:
        TFpregunta pregunta2 = new TFpregunta("Pregunta 2: ¿El cielo es verde?", "F", 3);
        return pregunta2;
            case 3:
        TFpregunta pregunta3 = new TFpregunta("Pregunta 3: ¿2 + 2 = 4?", "T", 2);
        return pregunta3;
        }
        return null;        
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
                        System.out.println("\nRespuesta correcta");
                        int p = getPeso();
                        usuario.cambiarPuntaje(p);
                    } else {
                        System.out.println("\nRespuesta incorrecta. La respuesta es: " + respuestaCorrecta);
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

    public boolean verificarRespuestaCorrecta(String respuestaUsuario) {
        return respuestaUsuario.equalsIgnoreCase(respuestaCorrecta);
    }

    public String getRespuestaCorrecta() {
        return respuestaCorrecta;
    }

    public static TFpregunta inicializarPreguntas(String texto, String respuestaCorrecta, int peso) {
        return new TFpregunta(texto, respuestaCorrecta, peso);
    }

    public void realizarPreguntas(usuario usuario) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Comencemos las preguntas de Verdadero y Falso\n");

            buscar(usuario);

        } finally {
            sc.close();
        }
    }
}
