package Ejercicio1;

import java.util.Scanner;

public class mainAreaPerimetro {
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        AreaPerimetro ap;
    
        System.out.print("Ingrese el valor del primer lado: ");
        int n1 = entrada.nextInt();
        System.out.print("Ingrese el valor del segundo valor: ");
        int n2 = entrada.nextInt();
        
        if (n1 == n2) {
            ap = new AreaPerimetro(n1);
        }else{
            ap = new AreaPerimetro(n1,n2);
        }
        

        System.out.println("El area del cuadrilatero es: "+ap.getArea()+"cm\n"
                + "El perimetro del cuadrilatero es: "+ap.getPerimetro()+"cm");
    }
}
