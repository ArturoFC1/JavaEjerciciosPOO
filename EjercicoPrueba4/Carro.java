package EjercicoPrueba4;

public class Carro {
    
    private String marca;
    private String modelo;
    Motor m1;
    
    public Carro(String marca, String modelo, Motor m1){
        this.marca = marca;
        this.modelo = modelo;
        this.m1 = m1;
    }
    public String mostrarInformacion(){
        return "Marca: "+marca+"\n"
        + "Modelo: "+modelo+"\n"
        + m1.mostrarInformacion();
    }
}