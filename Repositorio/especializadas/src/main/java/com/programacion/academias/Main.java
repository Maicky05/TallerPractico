package com.programacion.academias;

public class Main {
    public static void main(String[] args) {
        curso [][] sucursaless = {
            new curso("Matematicas" , 18) ,
            new curso("Fisica" , 25) ,
            new curso("Quimica" , 20) ,
        }
        {
            new curso("Matematicas" , 32) ,
            new curso("Fisica" , 15) ,
            new curso("Quimica" , 28) ,
            new curso("Biologia" , 32) ,
            new curso("Historia" , 32) ,
            new curso("Geografia" , 32) ,

        }
        {
            new curso("Literatura" , 18) ,
            new curso("Artes" , 25) ,
            new curso("Botanica" , 20) ,
            new curso("Programacion" , 34) ,
        } ;

        String [] nombre ={
            " Sucursal A ",
             " Sucursal B ",
              " Sucursal C ",
        };

        for (int i = 0; i < sucursales.length; i++) {
            System.out.println("\n" + nombre[i]);
            for (int j = 0; i < sucursales.length; j++) {
                  System.out.println(sucursales[i][j]);
            }
        }

        
    


        
    }
}