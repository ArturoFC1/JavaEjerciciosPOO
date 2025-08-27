package EjercicioPrueba3;

import javax.swing.JOptionPane;

public class CuentaBancaria {
    
    private String titular;
    private double saldo;
    public static final int comision = 10;
    
    public CuentaBancaria(String titular){
        this.titular = titular;
        this.saldo = 0;
    }
    
    public String getTitular(){
        return titular;
    }
    
    public double getSaldo(){
        return saldo;
    }
    
    public void depositarSaldo(double deposito){
        saldo += deposito;
    }
    
    public void retirarSaldo(double retiro){
        saldo -= retiro;
    }
    
    public void retirarSaldo(double retiro, int comision){
        saldo = saldo - retiro - comision;
    }
    public void consultarDatos(){
        JOptionPane.showMessageDialog(null, "Datos del Usuario\n"
                + "Nombre del titular: "+titular+"\n"
                        + "Monto total: "+saldo);
    }
}
