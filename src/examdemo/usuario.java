package examdemo;

import java.util.ArrayList;

class usuario {
    int id;
    String nombre;
    double puntaje;
    ArrayList<usuario> usuarios;

    public usuario(int id, String nombre){
        this.id = id;
        this.nombre = nombre;
        this.usuarios = new ArrayList<>();
        this.puntaje = 0;
    }
    public void guardar_usuario(usuario usuario){
        usuarios.add(usuario);
    }
    String getNombre(){
        return nombre;
    }
    int getId(){
        return id;
    }
    double getPuntaje(){
        return puntaje;
    }
    void cambiarPuntaje(int puntos){
        puntaje = puntaje + puntos;
    }
    void imprimir_usuario(usuario usuario){
        nombre = usuario.getNombre();
        id = usuario.getId();
        puntaje = usuario.getPuntaje();
        puntaje =(puntaje/25)*100;
        System.out.println("ID: "+id+"\nnombre: "+nombre+" "+"\npuntaje = "+puntaje+"%");
    }
}   