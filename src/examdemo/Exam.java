package examdemo;

import java.util.Scanner;

public class Exam {
    Scanner scanner = new Scanner(System.in);
    Object[] objetos = new Object[10];
    int cantidadPregunta;

    public Exam() {// constructor vacio hacer
        this.cantidadPregunta = 0;
    }

    void darExamen(usuario usuario) {
        Mul_Pregunta pregunta = new Mul_Pregunta();
        Resp_Cortas_Preguntas pregunta1 = new Resp_Cortas_Preguntas();
        TFpregunta tfpregunta1 = new TFpregunta("Pregunta 1: ¿Java es un lenguaje de programación?", "T", 5);
        TFpregunta tfpregunta2 = new TFpregunta("Pregunta 2: ¿El cielo es verde?", "F", 3);
        TFpregunta tfpregunta3 = new TFpregunta("Pregunta 3: ¿2 + 2 = 4?", "T", 2);
        objetos[0] = pregunta.inicializarPreguntas(1);
        objetos[1] = pregunta1.inicializarPreguntas(1);
        objetos[2] = pregunta.inicializarPreguntas(2);
        objetos[3] = pregunta1.inicializarPreguntas(2);
        objetos[4] = pregunta.inicializarPreguntas(3);
        objetos[5] = pregunta1.inicializarPreguntas(3);
        objetos[6] = tfpregunta1;
        objetos[7] = tfpregunta2;
        objetos[8] = tfpregunta3;
        for (int i = 0; i < 9; i++) {

            if (objetos[i] instanceof Mul_Pregunta) {
                Mul_Pregunta mulpreg = (Mul_Pregunta) objetos[i];
                System.out.println(mulpreg.texto);
                for (String j : mulpreg.respuestas) {
                    System.out.println(j);
                }
                String textoIngresado = scanner.nextLine();
                if (textoIngresado.equalsIgnoreCase(mulpreg.respuestaCorrecta.get(0))) {
                    int p = mulpreg.getPeso();
                    usuario.cambiarPuntaje(p);
                    System.out.println("\nRespuesta correcta!\n");
                } else {
                    System.out
                            .println("\nIncorrecto... La respuesta correcta era = " + mulpreg.respuestaCorrecta.get(0));
                }
            } else if (objetos[i] instanceof Resp_Cortas_Preguntas) {
                Resp_Cortas_Preguntas pregcor = (Resp_Cortas_Preguntas) objetos[i];
                System.out.println(pregcor.texto);
                String textoIngresado = scanner.nextLine();
                if (textoIngresado.equalsIgnoreCase(pregcor.respuestaCorrecta.get(0))) {
                    int p = pregcor.getPeso();
                    usuario.cambiarPuntaje(p);
                    System.out.println("\nRespuesta correcta!\n");
                } else {
                    System.out
                            .println("\nIncorrecto... La respuesta correcta era = " + pregcor.respuestaCorrecta.get(0));
                }
            } else if (objetos[i] instanceof TFpregunta) {
                TFpregunta tfpreg = (TFpregunta) objetos[i];
                System.out.println(tfpreg.texto);

                while (true) {
                    System.out.print("Responda con 'T' para Verdadero o 'F' para Falso: ");
                    String respuestaUsuario = scanner.nextLine().toUpperCase();

                    if (respuestaUsuario.equals("T") || respuestaUsuario.equals("F")) {
                        if (tfpreg.verificarRespuestaCorrecta(respuestaUsuario)) {
                            int p = tfpreg.getPeso();
                            usuario.cambiarPuntaje(p);
                            System.out.println("Respuesta correcta");
                        } else {
                            System.out
                                    .println("Respuesta incorrecta. La respuesta es: " + tfpreg.getRespuestaCorrecta());
                        }
                        break;
                    } else {
                        System.out.println("Respuesta no válida. Intente de nuevo.");
                    }
                }
            }
        }
    }
}
