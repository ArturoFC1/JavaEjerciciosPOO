package Ejercicio5;

import java.util.Scanner;

public class MainTriangulo {
    
    public static int areaMayor(Triangulo[] t1){
        float trianguloMayor = t1[0].areaTriangulo();
        int indiceMayor = 0;
        
        for (int i = 1; i < t1.length; i++) {
            if (trianguloMayor < t1[i].areaTriangulo()) {
            trianguloMayor = t1[i].areaTriangulo();
            indiceMayor = i;
        }
    }
        return indiceMayor;
}
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        float lado, base, altura;
        
        System.out.print("Ingrese el numero de triangulos a calcular: ");
        int numTriangulos = entrada.nextInt();
        
        Triangulo[] t1 = new Triangulo[numTriangulos];
        
        for (int i = 0; i < t1.length; i++) {
            System.out.print((i+1)+". Ingrese medida de un lado: ");
            lado = entrada.nextFloat();
            System.out.print((i+1)+". Ingrese medida de la base: ");
            base = entrada.nextFloat();
            System.out.print((i+1)+". Ingrese medida de la altura: ");
            altura = entrada.nextFloat();
            
            t1[i] = new Triangulo(lado,base,altura);
        }
        
        int indiceArea = areaMayor(t1);
        t1[indiceArea].imprimir((indiceArea+1));
    }
}
