package EjercicioPrueba3;

import java.util.Scanner;

public class MainCirculo {
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        double radio, diametro;
        String respuesta;
        
        System.out.print("Ingrese el radio del circulo: ");
        radio = entrada.nextInt();
        Circulo c1 = new Circulo(radio);
        
        System.out.println("¿Tiene el diametro del circulo?");
        respuesta = entrada.next();
        if (respuesta.equalsIgnoreCase("si")) {
            System.out.print("Ingrese diametro: ");
            diametro = entrada.nextDouble();
            System.out.print("El perimetro es: "+c1.obtenerPerimetro(diametro));
        }else{
            System.out.print("El perimetro es: "+c1.obtenerPerimetro());
        }
        System.out.println("\nEl area es: "+c1.obtenerArea());
    }
}