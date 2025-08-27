package Ejercicio3;

public class Vehiculos {
    
    final String nombredelPrograma = "Caracteristicas de vehiculos"; 
    private String marca;
    private String modelo;
    private int precio;
    
    //Creamos metodo costructor
    
    public Vehiculos(String marca, String modelo, int precio){
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
    }
    public int getPrecio(){
        return precio;
    }
    public void setPrecio(int precio){
        this.precio = precio;
    }
    public void imprimirDatos(){
        System.out.println("El Auto Mas Barato Es:\n"
                +"Marca: "+marca+"\n"
                    + "Modelo: "+modelo+"\n"
                        + "Precio: "+precio);
    }
}