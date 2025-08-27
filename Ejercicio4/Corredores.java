package Ejercicio4;

public class Corredores {
    
    private int numAtleta;
    private String nombre;
    private double tiempoCarrera;
    
    //Creamos un constructor
    
    public Corredores(int numAtleta, String nombre, double tiempoCarrera){
        this.numAtleta = numAtleta;
        this.nombre = nombre;
        this.tiempoCarrera = tiempoCarrera;
    }
    
    public double getTiempoCarrera(){
        return tiempoCarrera;
    }
    
    public void imprimirDatos(){
        System.out.println("----El ganador es -----\n"
                + "Nombre atleta: "+nombre+"\n"
                        + "Numero de camiseta: "+numAtleta+"\n"
                                + "Tiempo de carrera: "+tiempoCarrera);
    }
}
