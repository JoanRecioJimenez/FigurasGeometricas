
package triangulos;


public class TrianguloEscaleno extends Triangulo {
    public TrianguloEscaleno(double lado1, double lado2, double lado3) {
        super(lado1, lado2, lado3);
    }
    
    @Override
    protected double calcularArea() {
       double s = (lado1+lado2+lado3)/2;  //s es igual a semiperimetro
        return Math.sqrt(s *(s-lado1)*(s-lado2)*(s-lado3));
    }
}
 