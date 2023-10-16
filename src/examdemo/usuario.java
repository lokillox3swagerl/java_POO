package examdemo;

import java.util.ArrayList;

class usuario {
    int id;
    String nombre;
    int puntaje;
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
    int getPuntaje(){
        return puntaje;
    }
    void cambiarPuntaje(int puntos){
        puntaje = puntaje + puntos;
    }
    void imprimir_usuario(usuario usuario){
        nombre = usuario.getNombre();
        id = usuario.getId();
        puntaje = usuario.getPuntaje();
        System.out.println(id+" "+nombre+" "+"puntaje = "+puntaje);
    }
}   