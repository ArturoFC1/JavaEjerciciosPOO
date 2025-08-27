package EjercicioPrueba3;

import javax.swing.JOptionPane;

public class MainEstudiante {
    
    public static void main(String[] args) {
        
        Estudiante e1 [] = new Estudiante [Estudiante.numeroEstudiantes];
        int opc;
        int contadorAprobados=0;
        int contadorReprobados=0;
        String nombreCambiar;
        boolean cambio = false;
        
        for (int i = 0; i < e1.length; i++) {
            String nombre = JOptionPane.showInputDialog((i+1)+". Ingrese nombre del estudiante ");
            int edad = Integer.parseInt(JOptionPane.showInputDialog((i+1)+". Ingrese edad del estudiante "));
            double calificacion = Double.parseDouble(JOptionPane.showInputDialog((i+1)+". Ingrese calificacion del estudiante"));
            
            e1[i] = new Estudiante(nombre, edad, calificacion);
        }
        
        do {
            opc = Integer.parseInt(JOptionPane.showInputDialog("ESCUELA ANAHUAC\n"
                    + "1. Ver datos del estudiante\n"
                    + "2. Ver alumnos reprobados\n"
                    + "3. Ver alumnos aprobados\n"
                    + "4. Cambiar calificacion de estudiante\n"
                    + "5. Salir"));
            
            switch(opc){
                case 1:
                    int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese id de estudiante"));
                    if (id == 0) {
                        e1[id].imprimirDatos();
                    }else if(id == 1){
                        e1[id].imprimirDatos();
                    }else{
                        JOptionPane.showMessageDialog(null, "Id no existe");
                    }
                    break;
                case 2:
                    for (int i = 0; i < e1.length; i++) {
                        if (e1[i].calificacionAprobatoria() == false) {
                            contadorReprobados++;
                            e1[i].imprimirDatos();
                        }
                    }
                    JOptionPane.showMessageDialog(null, "Total de reprobados "+contadorReprobados);
                    break;
                case 3:
                    for (int i = 0; i < e1.length; i++) {
                        if (e1[i].calificacionAprobatoria() == true) {
                            contadorAprobados++;
                            e1[i].imprimirDatos();
                        }
                    }
                    JOptionPane.showMessageDialog(null, "Total de aprobados "+contadorAprobados);
                    break;
                case 4:
                    nombreCambiar = JOptionPane.showInputDialog("Ingrese nombre de la persona a cambiar calificacion");
                    for (int i = 0; i < e1.length; i++) {
                        if (nombreCambiar.equalsIgnoreCase(e1[i].getNombre())) {
                            double nuevaCalificacion = Double.parseDouble(JOptionPane.showInputDialog("Ingrese nueva calificacion"));
                            e1[i].setCalificacion(nuevaCalificacion);
                            cambio = true;
                        }
                    }
                    if (cambio == false) {
                        JOptionPane.showMessageDialog(null, "No se encontro usuario");
                    }else{
                        JOptionPane.showMessageDialog(null, "Cambio exitoso");
                    }
                    break;
                case 5:
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Ingrese otra opcion");
            }
        } while (opc != 5);
    }
}
