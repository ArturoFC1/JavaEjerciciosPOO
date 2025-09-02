package Ejercicio7;

import javax.swing.JOptionPane;

public class Banco {
    /*
    Ejercicio 7: Haz un programa sencillo para realizar
    Gestiones en un banco para lo cual tendremos 2 clases (Cliente y Cuenta). 
    Considera que un cliente se caracteriza por su nombre, apellido y DNI. 
    El cliente puede consultar el saldo, así como ingresar y retirar dinero de 
    sus cuentas. Además, cada cuenta se caracteriza por un número de cuenta y un saldo
    */
    private String nombreCliente;
    private String apellidoCliente;
    private int DNI;
    private double saldo;
    private int nCuenta;
    public static int numCuenta = 1;
    
    public Banco(String nombreCliente, String apellidoCliente, int DNI){
        this.nombreCliente = nombreCliente;
        this.apellidoCliente = apellidoCliente;
        this.DNI = DNI;
        this.nCuenta = numCuenta++;
    }
    
    public double getSaldo(){
        return saldo;
    }
    
    public int getNumeroCuenta(){
        return nCuenta;
    }
    
    public String getNombre(){
        return nombreCliente;
    }
    
    public void ingresarDinero(double ingresarSaldo){
        if (ingresarSaldo < 0) {
            JOptionPane.showMessageDialog(null, "No se puede ingresar menor a 0 $");
        }else{
            JOptionPane.showMessageDialog(null, "Dinero ingresado");
            saldo += ingresarSaldo;
        }
    }
    
    public void retirarDinero(double retirarDinero){
        if (saldo < retirarDinero) {
            JOptionPane.showMessageDialog(null, "Dinero insuficiente, ingrese otra cantidad");
        }else{
            saldo -= retirarDinero;
            JOptionPane.showMessageDialog(null, "Dinero retirado");
        }
    }
    
    public void imprimirDatos(){
        JOptionPane.showMessageDialog(null, "Nombre:" + nombreCliente+"\n"
                + "Apellido: "+apellidoCliente+"\n"
                        + "DNI: "+DNI+"\n"
                                + "Saldo: "+saldo+"\n"
                                        + "Numero de cuenta: "+nCuenta);
    }
}