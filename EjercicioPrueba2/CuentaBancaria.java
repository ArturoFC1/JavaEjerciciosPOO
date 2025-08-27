package EjercicioPrueba2;

public class CuentaBancaria {
    
    private String titular;
    private double saldo;
    private int nCuenta;
    public static int numeroCuenta = 1000;
    public static int conteoCuentas = 0;
    
    
    public final int COMISION_RETIRO = 10;
    
    //Costructor
    
    public CuentaBancaria(String titular){
        this.titular = titular;
        this.saldo = 0;
        this.nCuenta = numeroCuenta++;
        conteoCuentas++;
        
    }
    //Getters and Setters
    
    public void setTitular(String titular){
        this.titular = titular;
    }
    public String getTitular(){
        return ("El titular es: "+titular+", ");
    }
    public String getConsultarSaldo(){
        return ("El saldo actual es: "+saldo+", ");
    }
    public int getConsultarNumeroCuenta(){
        return nCuenta;
    }
    //Metodos
    
    public void depositar(double cantidad){
        saldo += cantidad;
    }
    
    public void depositar(double cantidad, String moneda){
        if(moneda.equalsIgnoreCase("dolar")){
            saldo += (cantidad*18);
        }else if (moneda.equalsIgnoreCase("euro")) {
            saldo += (cantidad*20);
        }
    }
    
    public void retirar(double cantidad){
        saldo -= (cantidad + COMISION_RETIRO);
    }
    
    public void consultarUsuario(){
        System.out.println("Usuario: "+titular+"\n"
                + "Saldo: "+saldo+"\n"
                        + "Numero de cuenta: "+nCuenta+"\n");
    }
}