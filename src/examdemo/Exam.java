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
        Resp_Cortas_Preguntas pregunta1 = new Respons_Cortas_Preguntas();
    }
}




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