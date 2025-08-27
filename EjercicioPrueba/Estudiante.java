package EjercicioPrueba;

public class Estudiante {
    
    private String nombre;
    private double calificacion;
    
    //Constructor
    public Estudiante(String nombre, double calificacion){
        this.nombre = nombre;
        this.calificacion = calificacion;
    }
    
    //Setters and Getters
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getNombre(){
        return nombre;
    }
    public void setCalificacion(double calificacion){
        this.calificacion = calificacion;
    }
    public double getCalificacion(){
        return calificacion;
    }
    public void imprimirCalificacionAlta(){
        System.out.println("La calificacion mas alta es: \n"
                + "-Nombre: "+nombre+"\n"
                        + "-Calificacion: "+calificacion);
    }
}