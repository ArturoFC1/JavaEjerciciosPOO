package EjercicioPrueba2;

import java.util.Scanner;
import static javafx.application.Platform.exit;
import javax.swing.JOptionPane;

public class MainCuentaBancaria {
    
    public static CuentaBancaria[] pedirClientes (int numeroClientes){
        CuentaBancaria [] cb = new CuentaBancaria[numeroClientes];
            for (int i = 0; i < cb.length; i++) {
            String titular = JOptionPane.showInputDialog("Ingrese nombre del titular");
            cb[i] = new CuentaBancaria(titular);
        }
          return cb;
    }
    
    public static void main(String[] args) {
        int opcion = 0;
        int nCuenta;
        double cantidad;
        
        int numeroClientes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese total de cuentas a crear"));
        CuentaBancaria[] cb = pedirClientes(numeroClientes);
        
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog("-----BANCO BIENESTAR----\n"
                    + "1. Ingresar numero de cuenta\n"
                    + "2. Crear Usuario\n"
                    + "3. Salir"));
            
            switch(opcion){
                case 1: 
                    nCuenta = Integer.parseInt(JOptionPane.showInputDialog("Ingrese numero de cuenta: "));
                    for (int i = 0; i < cb.length; i++) {
                        if (nCuenta == cb[i].getConsultarNumeroCuenta()) {
                            do {
                            opcion = Integer.parseInt(JOptionPane.showInputDialog("--------CUENTA BANCARIA--------\n"
                                + "1. Consultar Saldo\n"
                                + "2. Retirar Dinero\n"
                                + "3. Agregar Fondos\n"
                                + "4. Consultar Datos\n"
                                + "5. Cambiar Cuenta\n"
                                + "6. Salir\n"
                                + "Ingrese una opcion: "));
                                switch(opcion){
                                    case 1:
                                        JOptionPane.showMessageDialog(null, "Su saldo es:\n"
                                                +cb[i].getConsultarSaldo()+"$");
                                        break;
                                    case 2:
                                        cantidad = Double.parseDouble(JOptionPane.showInputDialog("Ingrese cantidad a retirar"));
                                        cb[i].retirar(cantidad);
                                        break;
                                    case 3:
                                        String respuesta = JOptionPane.showInputDialog("Ingrese moneda a depositar {peso, dolar, euro}");
                                        cantidad = Double.parseDouble(JOptionPane.showInputDialog("Ingrese cantidad a depositar"));
                                        if (respuesta.equalsIgnoreCase("peso")) {
                                            cb[i].depositar(cantidad);
                                        }else if(respuesta.equalsIgnoreCase("dolar")){
                                            cb[i].depositar(cantidad, respuesta);
                                        }else if(respuesta.equalsIgnoreCase("euro")){
                                            cb[i].depositar(cantidad, respuesta);
                                        }else{
                                            JOptionPane.showMessageDialog(null, "Moneda invalida");
                                        }
                                        break;
                                    case 4:
                                        cb[i].consultarUsuario();
                                        break;
                                    case 5:
                                        JOptionPane.showMessageDialog(null, "Saliendo de cuenta");
                                        break;
                                    case 6:
                                        exit();
                                        break;
                                    default:
                                        JOptionPane.showMessageDialog(null, "Opcion incorrecta ingrese nuevamente");
                                }
                            } while (opcion != 5);
                        }else{
                            JOptionPane.showMessageDialog(null, "Usuario no existe, ingrese nuevamente");
                        }
                    }
                    break;
                case 2:
                    numeroClientes++;
                    cb = pedirClientes(numeroClientes);
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Hasta luego");
                    break;
                default:
                    JOptionPane.showInputDialog("Opcion incorrecta, ingrese de nuevo");
                }
            } while (opcion!=3);
        }
    }