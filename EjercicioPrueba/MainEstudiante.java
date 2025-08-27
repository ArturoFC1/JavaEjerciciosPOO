package EjercicioPrueba;

import java.util.Scanner;

public class MainEstudiante {
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        Estudiante[] e1 = new Estudiante[3];
        
        for (int i = 0; i < e1.length; i++) {
            System.out.print("Ingrese nombre: ");
            String nombre = entrada.next();
            System.out.print("Ingrese calificacion: ");
            double calificacion = entrada.nextDouble();
            
            e1[i] = new Estudiante(nombre, calificacion);
        }
        
        double calificacionAlta = e1[0].getCalificacion();
        int bandera = 0;
        for (int i = 1; i < e1.length; i++) {
            if (e1[i].getCalificacion() > calificacionAlta ) {
                calificacionAlta = e1[i].getCalificacion();
                bandera = i;
            }
        }
        e1[bandera].imprimirCalificacionAlta();
    }
}
