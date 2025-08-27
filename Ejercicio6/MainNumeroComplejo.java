package Ejercicio6;

import java.util.Scanner;
import javax.swing.JOptionPane;

public class MainNumeroComplejo {
    
    public static NumeroComplejo[] pedirNumeros(int cantidad){
        NumeroComplejo[] nc = new NumeroComplejo[cantidad];
            
        for (int i = 0; i < nc.length; i++) {
            int numeroReal = Integer.parseInt(JOptionPane.showInputDialog((i+1)+". Ingrese numero real"));
            int numeroImaginario = Integer.parseInt(JOptionPane.showInputDialog((i+1)+". Ingrese numero imaginario"));
            nc[i] = new NumeroComplejo(numeroReal,numeroImaginario);
        }
            return nc;
    }
    
    public static void main(String[] args) {
        
        NumeroComplejo[] nc = pedirNumeros(2);
        int opc;
        
        do {
            opc = Integer.parseInt(JOptionPane.showInputDialog("  --MENU DE NUMEROS COMPLEJOS--\n"
                    + "1. Sumar 2 numeros complejos\n"
                    + "2. Multiplicar 2 numeros complejos\n"
                    + "3. Comparar 2 numeros complejos\n"
                    + "4. Multiplicar 1 numero complejo con entero\n"
                    + "5. Cambiar numeros complejos\n"
                    + "6. Salir\n"
                    + "Ingrese una opcion: "));
            
            switch(opc){
                case 1:
                    JOptionPane.showMessageDialog(null, nc[0].sumarComplejos(nc));
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, nc[0].multiplicarComplejos(nc));
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "¿Los numeros complejos ingresados son iguales?: "+nc[0].compararComplejos(nc));
                    break;
                case 4:
                    int num = Integer.parseInt(JOptionPane.showInputDialog("Ingrese numero para multiplicar"));
                    JOptionPane.showMessageDialog(null, nc[0].multiplicarEntero(num, nc));
                    break;
                case 5:
                    nc = pedirNumeros(2);
                    break;
                case 6:
                    JOptionPane.showMessageDialog(null, "SEE YOUU");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion incorrecta");
            }
        } while (opc != 6);
    }
}
