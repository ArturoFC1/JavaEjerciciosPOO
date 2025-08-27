package Ejercicio1;

public class AreaPerimetro {
        /**
     * Ejercicio 1: Construir un programa que calcule el área y el perímetro 
     * de un cuadrilátero dada la longitud de sus dos lados. Los valores de la 
     * longitud deberán introducirse por línea de órdenes. Si es un cuadrado, 
     * solo se proporcionará la longitud de uno de los lados al constructor
     */
    private int ladoa;
    private int ladob;
    
    public AreaPerimetro(int ladoa){
        this.ladoa = ladoa;
        this.ladob = ladoa;
    }
    public AreaPerimetro(int ladoa, int ladob){
        this.ladoa = ladoa;
        this.ladob = ladob;
    }
    public double getArea(){
        double area;
        if (ladoa == ladob) {
            area = Math.pow(ladoa, 2);
        }else{
            area = ladoa * ladob;
        }
        return area;
    }
    public double getPerimetro(){
        double perimetro;
        if (ladoa == ladob) {
            perimetro = 4 * ladoa;
        }else{
            perimetro = 2*(ladoa+ladob);
        }
        return perimetro;
    }
}