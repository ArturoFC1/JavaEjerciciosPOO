package EjercicioPrueba3;

import javax.swing.JOptionPane;

public class Estudiante {
    
    private String nombre;
    private int edad;
    private double promedio;
    public static final int numeroEstudiantes = 2;
    private final int promedioAprobatorio = 6;
    
    
    public Estudiante(String nombre, int edad, double promedio){
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public int getEdad(){
        return edad;
    }
    
    public double getPromedio(){
        return promedio;
    }
    
    public void setCalificacion(double promedio){
        this.promedio = promedio;
    }
    
    public boolean calificacionAprobatoria(){
        boolean aprobo = false;
        if (promedio >= promedioAprobatorio) {
            aprobo = true;
        }
        return aprobo;
    }
    public void imprimirDatos(){
        JOptionPane.showMessageDialog(null, "Universidad ANAHUAC\n"
                + "Nombre: "+nombre+"\n"
                        + "Edad: "+edad+"\n"
                                + "Promedio: "+promedio);
    }
}