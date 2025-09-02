package Ejercicio7Mejorado;

public class Cliente {
    
    private String nombre;
    private String apellido;
    private String dni;
    Cuenta cuentas[];

    
    public Cliente(String nombre, String apellido, String dni, Cuenta [] cuentas){
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.cuentas = cuentas;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public String getApellido(){
        return apellido;
    }
    
    public String getDni(){
        return dni;
    }
    
    public double consultarSaldo(int n){
        return cuentas[n].getSaldo();
    }
    
    public void ingresarDinero(int n, double cantidad){
        cuentas[n].ingresarDinero(cantidad);
    }
    
    public void retirarDinero(int n, double cantidad){
        cuentas[n].retirarDinero(cantidad);
        
    }
    
    public void imptimirDatos(int n){
        System.out.println("Nombre: "+nombre+"\n"
                + "Apellido: "+apellido+"\n"
                        + "DNI: "+dni+"\n"
                                + "Numero de Cuenta: "+cuentas[n].getNumeroCuenta()+"\n"
                                        + "Saldo: "+cuentas[n].getSaldo());
    }
}