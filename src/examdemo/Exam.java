package examdemo;

import java.util.Scanner;
import java.util.ArrayList;

public class Exam {
    Object[] objetos = new Object[10];
    int cantidadPregunta;
    public Exam(usuario usuario,int cantidadPregunta){
        this.cantidadPregunta = cantidadPregunta;
    }
    void darExamen(){
        Mul_Pregunta pregunta = new Mul_Pregunta();
        Resp_Cortas_Preguntas pregunta1 = new Resp_Cortas_Preguntas();
        objetos[0] = pregunta.inicializarPreguntas(1);
        objetos[1] = pregunta1.inicializarPreguntas(1);
        objetos[2] = pregunta.inicializarPreguntas(2);
        objetos[3] = pregunta1.inicializarPreguntas(2);
        objetos[4] = pregunta.inicializarPreguntas(3);
        objetos[5] = pregunta1.inicializarPreguntas(3);
        //objetos[6] =
        //objetos[7] =
        //objetos[8] =
    }
}

objetos[0] = "Hola, soy una cadena";
objetos[1] = 42;
objetos[2] = 3.14159;
objetos[3] = new MiClase();
objetos[4] = new Date();



/*for (int i = 0; i < objetos.length; i++) {
    if (objetos[i] instanceof String) {
        String cadena = (String) objetos[i];
        System.out.println("Cadena: " + cadena);
    } else if (objetos[i] instanceof Integer) {
        int entero = (Integer) objetos[i];
        System.out.println("Entero: " + entero);
    } else if (objetos[i] instanceof Double) {
        double doble = (Double) objetos[i];
        System.out.println("Doble: " + doble);
    } else if (objetos[i] instanceof MiClase) {
        MiClase miObjeto = (MiClase) objetos[i];
        System.out.println("Objeto personalizado: " + miObjeto);
    } else if (objetos[i] instanceof Date) {
        Date fecha = (Date) objetos[i];
        System.out.println("Fecha: " + fecha);
    }
}*/