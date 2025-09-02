package Ejercicio7Mejorado;

public class Cuenta {
    
    private int numeroCuenta;
    private double saldo;
    
    
    public Cuenta(int numeroCuenta, double saldo){
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }
    
    //Metodos accesores
    public int getNumeroCuenta(){
        return numeroCuenta;
    }
    
    public double getSaldo(){
        return saldo;
    }
    
    //Metodos
    public void ingresarDinero(double cantidad){
        saldo += cantidad;
    }
    
    public void retirarDinero(double cantidad){
        if (saldo > cantidad) {
            saldo -= cantidad;
        }
    }
}