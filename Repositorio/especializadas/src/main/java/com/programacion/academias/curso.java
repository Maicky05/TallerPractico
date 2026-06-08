package com.programacion.academias;
import java.util.Random;
public final class curso {
    private String Nombre;
    private int CantidadMaximaDeAlumnos;
    private int CantidadDeInscritos;

    public curso(String Nombre, int CantidadDeInscritos) {
        this.Nombre = Nombre ;
        Random random = new Random ;
        this.CantidadMaximaDeAlumnos = random.nextInt(16) + 20 ;
        if(CantidadDeInscritos > CantidadMaximaDeAlumnos){
        System.out.println("El Numero de Alumnos es Superior a la Cantidad Maxima" + CantidadMaximaDeAlumnos );
        }else {
        this.CantidadDeInscritos = CantidadDeInscritos ;
    }
    }

    

    public String getNombre(){
        return Nombre ;
    }

    public int  getCantidadMaximaDeAlumnos(){
        return CantidadMaximaDeAlumnos ;
    }
    public int getCantidadDeInscritos(){
        return CantidadDeInscritos ;
    }

    @Override
    public String toString(){
        return "Curso"+ Nombre + "Inscritos" + CantidadDeInscritos + "Capacidad Maxima" + 
CantidadMaximaDeAlumnos ;




    }


