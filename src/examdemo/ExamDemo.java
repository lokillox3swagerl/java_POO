package examdemo;

public class ExamDemo {

    public static void main(String[] args){
        usuario u1 = new usuario(02,"pepe");
        Exam demo = new Exam();
        //Mul_Pregunta pregunta1 = new Mul_Pregunta();
        demo.darExamen(u1);
        //pregunta1.buscar(u1);
        //Resp_Cortas_Preguntas preg1 = new Resp_Cortas_Preguntas();
        //preg1.buscar(u1);
        u1.imprimir_usuario(u1);
    }
    
}
