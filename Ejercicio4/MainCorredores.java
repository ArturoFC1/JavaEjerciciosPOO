package Ejercicio4;

import java.util.Scanner;

public class MainCorredores {
    
    public static int obtenerTiempo(Corredores[] c1){
        int bandera = 0;
        double tiempoMenor = c1[0].getTiempoCarrera();
        for (int i = 1; i < c1.length; i++) {
            if (tiempoMenor > c1[i].getTiempoCarrera()) {
                tiempoMenor = c1[i].getTiempoCarrera();
                bandera = i;
            }
        }
        return bandera;
    }
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        String nombre;
        int numAtleta;
        double tiempo;
        
        System.out.print("Ingrese numero de corredores: ");
        int corredores = entrada.nextInt();
        
        Corredores[] c1 = new Corredores[corredores];
        
        for (int i = 0; i <c1.length; i++) {
            System.out.print("Ingrese nombre: ");
            nombre = entrada.next();
            System.out.print("Ingrese numero de camiseta: ");
            numAtleta = entrada.nextInt();
            System.out.print("Ingrese tiempo de recorrido: ");
            tiempo = entrada.nextDouble();
            
            c1[i] = new Corredores(numAtleta, nombre, tiempo);
        }
        
        int bandera = obtenerTiempo(c1);
        
        c1[bandera].imprimirDatos();
        
    }
    
}
