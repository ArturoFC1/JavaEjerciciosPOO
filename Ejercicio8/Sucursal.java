package Ejercicio8;
/**
 Ejercicio 8: Una empresa de envío de paquetes tiene varias
 sucursales en todo el país. Cada sucursal se define por su número de sucursal, 
 dirección y ciudad. Para calcular el precio que cuesta enviar cada paquete, las 
 sucursales tienen en cuenta el peso del paquete y la prioridad, sabiendo que 
 se cobra un dólar por kilo, 10 dólares más si la prioridad es alta y 20 si es 
 exprés. Cada paquete enviado tendrá un número de referencia y el DNI de la persona que lo envía
 */

public class Sucursal {
    
    private int numeroSucursal;
    private String direccionSucursal;
    private String ciudadSucursal;
    Paquete paqueton[];

    public Sucursal(int numeroSucursal, String direccionSucursal, String ciudadSucursal, Paquete[] paqueton) {
        this.numeroSucursal = numeroSucursal;
        this.direccionSucursal = direccionSucursal;
        this.ciudadSucursal = ciudadSucursal;
        this.paqueton = paqueton;
    }
    
    public double precioEnvio(int n){
        double precioEnvio = paqueton[n].getPesoPaquete() * paqueton[n].getPrioridadPaquete();
        return precioEnvio;
    }
 
    
}