package org.example;

public class Almacen {
    private String nombre;
    private int prodsDisponibles=0;
    private final static int MAXPRODS=3;
    private Producto[] productos=new Producto[MAXPRODS];
    int anadir (Producto producto){
        if (prodsDisponibles<MAXPRODS){
            productos[prodsDisponibles++]=producto;
            return 0;
        }
        else return -1;
    }
}
