package EjercicioPrueba3;

public class Circulo {
    
    private double radio;
    public final double pi = Math.PI;
    
    public Circulo(double radio){
        this.radio = radio;
    }
    
    //Metodos accesores
    
    public void setRadio(double radio){
        this.radio = radio;
    }
    public double getRadio(){
        return radio;
    }
    
    //Metodo area circulo
    public double obtenerArea(){
        double area = pi*(Math.pow(radio, 2));
        return area;
    }
    
    public double obtenerPerimetro(){
        double perimetro = 2*pi*radio;
        return perimetro;
    }
    
    public double obtenerPerimetro(double diametro){
        double perimetro = pi * diametro;
        return perimetro;
    }
}