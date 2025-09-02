package Ejercicio7Mejorado;

import java.util.Scanner;

public class Principal {
    
    public static int buscarNumeroCuenta(Cuenta cuentas[], int n){
        int indice=0, i=0;
        boolean encontrada = false;
        
        while (i < cuentas.length && encontrada == false){
            if (cuentas[i].getNumeroCuenta() == n) {
                encontrada = true;
                indice = i;
            }else{
                indice = -1;
            }
            i++;
        }
        return indice;
    }
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        String nombre, apellido, dni;
        int numeroCuentas, numCuenta;
        int opc = 0;
        double saldo, dineroIngresar, dineroRetirar;
        
        System.out.print("Ingrese nombre: ");
        nombre = entrada.next();
        System.out.print("Ingrese apellido: ");
        apellido = entrada.next();
        System.out.print("Ingrese dni: ");
        dni = entrada.next();
        System.out.print("Ingrese numero total de cuentas: ");
        numeroCuentas = entrada.nextInt();
        
        Cuenta cuentas [] = new Cuenta[numeroCuentas];
        for (int i = 0; i < cuentas.length; i++) {
            System.out.print("Ingrese numero de cuenta: ");
            numCuenta = entrada.nextInt();
            System.out.print("Ingrese saldo: ");
            saldo = entrada.nextDouble();
            cuentas[i] = new Cuenta(numCuenta, saldo);
        }
        
        Cliente c1 = new Cliente(nombre, apellido, dni, cuentas);
        
        do {
            System.out.print("-----MENU----\n"
                    + "1. Consultar saldo\n"
                    + "2. Ingresar dinero\n"
                    + "3. Retirar dinero\n"
                    + "4. Imprimir datos\n"
                    + "5. Salir\n"
                    + "Ingrese una opcion: ");
            opc = entrada.nextInt();
            
            switch  (opc){
                case 1:
                    System.out.print("Ingrese numero de cuenta: ");
                    numCuenta = entrada.nextInt();
                    int bandera = buscarNumeroCuenta(cuentas, numCuenta);
                    if (bandera == -1) {
                        System.out.println("Cuenta no existe");
                    }else{
                        System.out.println("Saldo actual: "+c1.consultarSaldo(bandera));
                }
                    break;
                case 2: 
                    System.out.print("Ingrese numero de cuenta: ");
                    numCuenta = entrada.nextInt();
                    bandera = buscarNumeroCuenta(cuentas, numCuenta);
                    if (bandera == -1) {
                        System.out.println("Cuenta no existe");
                    }else{
                        System.out.print("Ingrese cantidad de dinero a ingresar: ");
                        dineroIngresar = entrada.nextDouble();
                        c1.ingresarDinero(bandera, dineroIngresar);
                        System.out.println("Cantidad actual: "+c1.consultarSaldo(bandera));
                }
                    break;
                case 3:
                    System.out.print("Ingrese numero de cuenta: ");
                    numCuenta = entrada.nextInt();
                    bandera = buscarNumeroCuenta(cuentas, numCuenta);
                    if (bandera == -1) {
                        System.out.println("Cuenta no existe");
                    }else{
                        System.out.print("Ingrese cantidad de dinero a retirar: ");
                        dineroRetirar = entrada.nextDouble();
                        c1.retirarDinero(bandera, dineroRetirar);
                        System.out.println("Cantidad actual: "+c1.consultarSaldo(bandera));
                    }
                    break;
                case 4:
                    System.out.print("Ingrese numero de cuenta: ");
                    numCuenta = entrada.nextInt();
                    bandera = buscarNumeroCuenta(cuentas, numCuenta);
                    if (bandera == -1) {
                        System.out.println("Cuenta no existe");
                    }else{
                        c1.imptimirDatos(bandera);
                    }
                    break;
                case 5: 
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        } while (opc != 5);
    }
}