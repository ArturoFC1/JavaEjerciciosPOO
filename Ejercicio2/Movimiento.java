package Ejercicio2;

import javax.swing.JOptionPane;

public class Movimiento {
    
    /*
    Ejercicio 2: Construir un programa que permita dirigir el movimiento de un 
    objeto dentro de un tablero y actualice su posición dentro del mismo. Los 
    movimientos posibles son ARRIBA, ABAJO, IZQUIERDA y DERECHA. Tras cada movimiento, 
    el programa mostrará la nueva dirección elegida y las coordenadas de la situación 
    del objeto dentro del tablero
    */
    private int x;
    private int y;
    
    //Constructor
    public Movimiento(int x, int y){
        this.x = x;
        this.y = y;
    }
    //Metdodos de movimiento
   
    public void moverArriba(){
        this.y += 1;
    }
    public void moverAbajo(){
        this.y -= 1;
    }
    public void moverDerecha(){
        this.x += 1;
    }
    public void moverIzquierda(){
        this.x -= 1;
    }
     //Setters and Getters
    
    public void setX(int x){
        this.x = x;
    }
    public void setY(int y){
        this.y = y;
    }
    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }
    public void imprimirCoordenadas(){
        JOptionPane.showMessageDialog(null, "Las coordenadas son: \n"
                + "("+x+" - "+y+")");
    }
}
