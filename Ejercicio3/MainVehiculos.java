package Ejercicio3;

import java.util.Scanner;

public class MainVehiculos {
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);
        
        String marca, modelo;
        int precio;
        
        int iterador = 0;
        
        System.out.print("Ingrese numero de vehiculos a registrar: ");
        int numVehiculos = entrada.nextInt();
        
        Vehiculos[] v1 = new Vehiculos[numVehiculos];
        
        for (int i = 0; i < v1.length; i++) {
            System.out.print("\nIngrese Marca del coche "+(i+1)+": ");
            marca = entrada.next();
            System.out.print("Ingrese Modelo del coche "+(i+1)+": ");
            modelo = entrada.next();
            System.out.print("Ingrese Precio del coche "+(i+1)+": ");
            precio = entrada.nextInt();
            v1[i] = new Vehiculos(marca, modelo, precio);
        }
        int precioMasBajo = v1[0].getPrecio();
        for (int i = 0; i < v1.length; i++) {
            if (v1[i].getPrecio() < precioMasBajo) {
                precioMasBajo = v1[i].getPrecio();
                iterador = i;
            }
        }
        v1[iterador].imprimirDatos();
    }
}
