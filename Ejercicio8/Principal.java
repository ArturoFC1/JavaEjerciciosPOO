package Ejercicio8;

import javax.swing.JOptionPane;

public class Principal {
    
    public static int retornarNumeroReferencia(Paquete paqueton [], int nReferencia){
        boolean encontrado = false;
        int i = 0, iterador = -1;
        while (i < paqueton.length && encontrado == false){
            if (paqueton[i].getNumeroReferencia() == nReferencia) {
                encontrado = true;
                iterador = i;
            }
            i++;
        }
        return iterador;
    }
    public static void retornarTodosPaquetes(Paquete paqueton []){
        for (int i = 0; i < paqueton.length; i++) {
            JOptionPane.showMessageDialog(null,"No  No Referencia  Prioridad  Peso\n"
                    + paqueton[i].getNumeroReferencia()+" - "+paqueton[i].getPrioridadPaquete()+" - "+paqueton[i].getPesoPaquete());
        }
    }
    
    public static void main(String[] args) {
        
        int opc, numeroPaquetes;
        int numeroSucursal;
        String direccionSucursal;
        String ciudadSucursal;
        
        double pesoPaquete;  
        String prioridadPaquete; //normal=1 alta=10, expres=20
        int numeroReferencia; 
        String dniRemitente;
        int validadorCuenta;
        
        numeroSucursal = Integer.parseInt(JOptionPane.showInputDialog("Ingrese numero de sucursal: "));
        direccionSucursal = JOptionPane.showInputDialog("Ingrese direccion de sucursal: ");
        ciudadSucursal = JOptionPane.showInputDialog("Ingrese ciudad de la sucursal");
      
        numeroPaquetes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de paquetes a enviar"));
        Paquete paqueton [] = new Paquete[numeroPaquetes];
        
        for (int i = 0; i < paqueton.length; i++) {
                pesoPaquete = Integer.parseInt(JOptionPane.showInputDialog((i+1)+". Ingrese peso del paquete"));
                numeroReferencia = Integer.parseInt(JOptionPane.showInputDialog((i+1)+". Ingrese numero de referencia del paquete"));
                dniRemitente = JOptionPane.showInputDialog((i+1)+". Ingrese id del remitente");
                prioridadPaquete = JOptionPane.showInputDialog("Ingrese prioridad del paquete {normal, alta, expres}");
                paqueton[i] = new Paquete(pesoPaquete, numeroReferencia, dniRemitente, prioridadPaquete);
        }
        Sucursal s1 = new Sucursal(numeroSucursal, direccionSucursal, ciudadSucursal, paqueton);
        
        do {
            opc = Integer.parseInt(JOptionPane.showInputDialog("-- MENU ALIEXPRES --\n"
                    + "1. Enviar Paquetes\n"
                    + "2. Imprimir todos los paquetes\n"
                    + "3. Total de paquetes registrados\n"
                    + "4. Salir\n"
                    + "Seleccione una opcion: "));
            
            switch(opc){
                case 1:
                    numeroReferencia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese numero de referencia: "));
                    validadorCuenta = retornarNumeroReferencia(paqueton, numeroReferencia);
                    if (validadorCuenta == -1) {
                        JOptionPane.showMessageDialog(null, "Numero de referencia no encontrado");
                    }else{
                        JOptionPane.showMessageDialog(null, "Costo total de enviar paquete "+numeroReferencia+ "\n"
                                + "- Precio: "+s1.precioEnvio(validadorCuenta));
                    }
                    break;
                case 2:
                    retornarTodosPaquetes(paqueton);
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "El total de paquetes registrados: "+numeroPaquetes);
                    break;
                case 4:
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion incorrecta");
            }
            
        } while (opc != 4);
    }
}