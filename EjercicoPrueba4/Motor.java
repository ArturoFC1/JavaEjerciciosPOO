package EjercicoPrueba4;

public class Motor {
    
    private String tipo;
    private int potencia;
    
    public Motor(String tipo, int potencia){
        this.tipo = tipo;
        this.potencia = potencia;
    }
    
    public String mostrarInformacion(){
        return "Tipo: "+tipo+"\n"
                + "Potencia: "+potencia;
    }
}