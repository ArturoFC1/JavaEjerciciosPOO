package EjercicioPrueba3;

import javax.swing.JOptionPane;

public class MainCuentaBancaria {
    
    public static void main(String[] args) {
        int opc;
        String titular = JOptionPane.showInputDialog("Ingrese nombre del titular");
        CuentaBancaria cb = new CuentaBancaria(titular);
        
        do {
        opc = Integer.parseInt(JOptionPane.showInputDialog("Banco Bienestar\n"
                + "1. Consultar Saldo\n"
                + "2. Depositar\n"
                + "3. Retirar desde APP\n"
                + "4. Retirar desde Sucursal\n"
                + "5. Cosultar datos\n"
                + "6. Salir\n"
                + "Seleccione una opcion:"));
        switch(opc){
            case 1:
                JOptionPane.showMessageDialog(null, "Banco Bienestar\n"
                        + "Su saldo es: "+cb.getSaldo());
                break;
            case 2: 
                double deposito = Double.parseDouble(JOptionPane.showInputDialog("Banco Bienestar\n"
                        + "Ingese la cantidad a depositar: "));
                cb.depositarSaldo(deposito);
                break;
            case 3:
                double retiro = Double.parseDouble(JOptionPane.showInputDialog("Banco Bienestar\n"
                        + "Ingrese la cantidad a retirar: "));
                if (cb.getSaldo() >= retiro) {
                    cb.retirarSaldo(retiro);
                }else{
                    JOptionPane.showMessageDialog(null, "El retiro es mayor al saldo, intente otra cantidad");
                }
                break;
            case 4:
                retiro = Double.parseDouble(JOptionPane.showInputDialog("Banco Bienestar\n"
                        + "Ingrese la cantidad a retirar: "));
                if (cb.getSaldo() >= (retiro+CuentaBancaria.comision)) {
                    cb.retirarSaldo(retiro, CuentaBancaria.comision);
                }else{
                    JOptionPane.showMessageDialog(null, "El retiro es mayor al saldo, intente otra cantidad");
                }
                break;
            case 5:
                cb.consultarDatos();
                break;
            case 6:
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opcion incorrecta");
        }
        } while (opc != 6);
    }
}