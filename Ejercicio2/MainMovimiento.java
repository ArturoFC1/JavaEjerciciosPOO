package Ejercicio2;

import javax.swing.JOptionPane;

public class MainMovimiento {
    
    public static void main(String[] args) {
        
        Movimiento m1 = new Movimiento(0,0);
        int opc = 0;
        
        String entrada = JOptionPane.showInputDialog("¿Desea ingresar valores de inicio en coordenadas? {si / no}");
        if (entrada.equalsIgnoreCase("si")) {
            int x = Integer.parseInt(JOptionPane.showInputDialog("Ingrese X"));
            m1.setX(x);
            int y = Integer.parseInt(JOptionPane.showInputDialog("Ingrese valor de Y"));
            m1.setY(y);
        }
        do{
            opc = Integer.parseInt(JOptionPane.showInputDialog("MENU DE NAVEGACION"+"\n"
                    + "Coordenadas Actuales: ("+m1.getX()+" , "+m1.getY()+")\n"
                            + "1. Arriba\n"
                                + "2. Abajo\n"
                                    + "3. Izquierda\n"
                                       + "4. Derecha\n"
                                            + "5. Salir\n"
                                                + "Seleccione una opcion: "));
            switch(opc){
                case 1: 
                    m1.moverArriba();
                    break;
                case 2:
                    m1.moverAbajo();
                    break;
                case 3:
                    m1.moverIzquierda();
                    break;
                case 4:
                    m1.moverDerecha();
                    break;
                case 5:
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion incorrecta ingrese de nuevo");
            }
        }while(opc != 5);
        
        m1.imprimirCoordenadas();
    }
}
