package Ejercicio6;

public class NumeroComplejo {
    /**
     * Ejercicio 6: Construir un programa
       Para trabajar con 2 números complejos, implementa el siguiente menú:
       1. Sumar dos números complejos
       2. Multiplicar 2 números complejos
       3. Comparar 2 números complejos (iguales o no)
       4. Multiplicar un número complejo por un entero
     */
    
    private int parteReal;
    private int parteImaginaria;
    
    public NumeroComplejo(int parteReal, int parteImaginaria){
        this.parteReal = parteReal;
        this.parteImaginaria = parteImaginaria;
    }
    
    public int getParteReal(){
        return parteReal;
    }
    public int getParteImaginaria(){
        return parteImaginaria;
    }
    
    
    public String sumarComplejos(NumeroComplejo[] nc){
        int sumaReal = nc[0].getParteReal() + nc[1].getParteReal();
        int sumaImaginaria = nc[0].getParteImaginaria() + nc[1].getParteImaginaria();
        return ("Suma: "+sumaReal+" + "+sumaImaginaria+"i");
    }
    
    public String multiplicarComplejos(NumeroComplejo[] nc){
        int step1 = nc[0].getParteReal() * nc[1].getParteReal();
        int step2 = nc[0].getParteReal() * nc[1].getParteImaginaria();
        int step3 = nc[0].getParteImaginaria() * nc[1].getParteReal();
        int step4 = (nc[0].getParteImaginaria() * nc[1].getParteImaginaria()) * -1;
        int sumaReales = step1 + step4;
        int sumaImaginarios = step2 + step3;
        return ("Multiplicacion: "+sumaReales+" + "+sumaImaginarios+"i");
    }
    
    public boolean compararComplejos(NumeroComplejo[] nc){
        boolean iguales = false;
        if (nc[0].getParteReal() == nc[1].getParteReal() && nc[0].getParteImaginaria() == nc[1].getParteImaginaria()) {
            iguales = true;
        }
        return iguales;
    }
    
    public String multiplicarEntero(int entero, NumeroComplejo[] nc){
        int multiplicacionReal = nc[0].getParteReal() * entero;
        int multiplicacionImaginaria = nc[0].getParteImaginaria() * entero;
        return ("Multiplicacion con entero: "+multiplicacionReal+" + "+multiplicacionImaginaria+"i");
    }
}
