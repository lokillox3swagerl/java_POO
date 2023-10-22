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
