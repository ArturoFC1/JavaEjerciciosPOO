package Ejercicio8;

import javax.swing.JOptionPane;
public class Paquete {
    
    private double pesoPaquete;  
    private int prioridadPaquete; //normal=1 alta=10, expres=20
    private int numeroReferencia; 
    private String dniRemitente;

    public Paquete(double pesoPaquete, int numeroReferencia, String dniRemitente, String prioridad) {
        this.pesoPaquete = pesoPaquete;
        setPrioridad(prioridad);
        this.numeroReferencia = numeroReferencia;
        this.dniRemitente = dniRemitente;
    }
    
    //Metodos selectores   
    
    public void setPrioridad(String prioridad){
        if (prioridad.equalsIgnoreCase("normal")) {
            prioridadPaquete = 1;
        }else if(prioridad.equalsIgnoreCase("alta")){
            prioridadPaquete = 10;
        }else if (prioridad.equalsIgnoreCase("expres")) {
            prioridadPaquete = 20;
        }else{
            JOptionPane.showMessageDialog(null, "Prioridad invalida, se asigno normal por defecto");
            prioridadPaquete = 1;
        }
    }

    public double getPesoPaquete() {
        return pesoPaquete;
    }

    public int getPrioridadPaquete() {
        return prioridadPaquete;
    }

    public int getNumeroReferencia() {
        return numeroReferencia;
    }

    public String getDniRemitente() {
        return dniRemitente;
    }
}