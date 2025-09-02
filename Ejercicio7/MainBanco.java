package Ejercicio7;

import javax.swing.JOptionPane;

public class MainBanco {
    
    public static void main(String[] args) {
        
        int numCuentas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese numero de cuentas a crear"));
        Banco b1[] = new Banco[numCuentas];
        int nUser = 0;
        
        for (int i = 0; i < b1.length; i++) {
            String nombre = JOptionPane.showInputDialog("Cuenta "+(i+1)+"\n"
                    + "Ingrese nombre: ");
            String apellido = JOptionPane.showInputDialog("Cuenta "+(i+1)+"\n"
                    + "Ingrese apellido: ");
            int dni = Integer.parseInt(JOptionPane.showInputDialog("Cuenta "+(i+1)+"\n"
                    + "Ingrese DNI: "));
            
            b1[i] = new Banco(nombre, apellido, dni);
        }

        int opc;
        
        do {
            opc = Integer.parseInt(JOptionPane.showInputDialog("Bienvenido a Banco Bienestar\n"
                + "1. Ingrese su numero de cuenta\n"
                + "2. Salir"));
            
            switch(opc){
                case 1: 
                    int nCuenta = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su numero de cuenta: "));
                    boolean encontrado = false;
                    for (int i = 0; i < b1.length; i++) {
                        if (nCuenta == b1[i].getNumeroCuenta()) {
                            encontrado = true;
                            nUser = i;
                        }
                    }
                        if (encontrado != true) {
                            JOptionPane.showMessageDialog(null, "Numero no encontrado");
                        }else{
                            do {
                                opc = Integer.parseInt(JOptionPane.showInputDialog("Bienvenido "+b1[nUser].getNombre()+"\n"
                                    + "1. Consultar saldo"+"\n"
                                    + "2. Ingresar dinero"+"\n"
                                    + "3. Retirar dinero"+"\n"
                                    + "4. Imprimir datos"+"\n"
                                    + "5. Salir\n"
                                    + "Ingrese una opcion: "));
                            
                            switch(opc){
                                case 1:
                                    JOptionPane.showMessageDialog(null, "Tu saldo actual es: "+b1[nUser].getSaldo());
                                    break;
                                case 2:
                                    double ingresarDinero = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la cantidad de dinero a depositar: "));
                                    b1[nUser].ingresarDinero(ingresarDinero);
                                    break;
                                case 3:
                                    double retirarDinero = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la cantidad de dinero a retirar: "));
                                    b1[nUser].retirarDinero(retirarDinero);
                                    break;
                                case 4:
                                    b1[nUser].imprimirDatos();
                                    break;
                                case 5:
                                    break;
                                default:
                                    JOptionPane.showMessageDialog(null, "Opcion no valida");
                            }
                        } while (opc != 5);
                    }
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "Hasta luego");
                    break; 
                }
        } while (opc != 2);
    }
}