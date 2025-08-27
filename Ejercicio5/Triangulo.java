package Ejercicio5;

public class Triangulo {
    /**
     * Ejercicio 5: Diseñar un programa para trabajar con triángulos isósceles. 
     * Para ello, define los atributos necesarios que se requieren, proporciona 
     * métodos de consulta, un método constructor e implementa métodos para calcular 
     * el perímetro y el área de un triángulo, además de implementar un método que, 
     * a partir de un arreglo de triángulos, devuelva el área del triángulo de mayor superficie
     */
      private float lado;
      private float base;
      private float altura;
      
      public Triangulo(float lado, float base, float altura){
          this.lado = lado;
          this.base = base;
          this.altura = altura;
      }
      
      public float perimetroTriangulo(){
          return (2*lado) + base;
      }
      public float areaTriangulo(){
          return (base*altura)/2;
      }
      
      public void imprimir(int indice){
          System.out.println("El tringulo de mayor longitud es: "+"\n"
                  + "Triangulo "+indice+"\n"
                          + "Lados: "+lado+"\n"
                                  + "Base: "+base+"\n"
                                          + "Altura: "+altura+"\n"
                                                  + "Area: "+areaTriangulo()+"\n"
                                                          + "Perimetro: "+perimetroTriangulo());
      }
}