package EjercicoPrueba4;

public class Principal {
    
    public static void main(String[] args) {
        
        Motor m1 = new Motor("v8", 480);
        Carro c1 = new Carro("Volkswagen", "2008", m1);

        System.out.println(c1.mostrarInformacion());
    }
}