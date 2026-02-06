package org.example;

public class Aplicacion {
    public static void main(String[] args) {
        Producto p=new Producto(32, "patatas" ,1.32);
        System.out.println(p);
        Almacen a=new Almacen();
        a.anadir(p);
        a.getProductos()[0].setPrecios(3.33);
        System.out.println(a);
    }
}
