
package main;
import figurasgeometricas.FigGeo;
import circulos.Circulo;


public class main {

   
    public static void main(String[] args) {
      Circulo c1 = new Circulo(2);
      c1.calcularPerimetro();
      c1.calcularArea();
        System.out.println(c1.getPerimetro());
        System.out.println(c1.getArea());
        System.out.println(c1.getDiametro());
        System.out.println(c1.getRadio());
   
    }
    
}
