
package circulos;
import figurasgeometricas.FigGeo;

public class Circulo extends FigGeo{
    private double radio;
    private static final double PI =Math.PI;
    
    public double getRadio (){
        return radio;
    }
    public double getDiametro(){
        return calcularDiametro();
    }
    public static double getPI(){
        return PI;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }
    public Circulo( double radio){
        this.radio = radio;
        
    }
    private double calcularDiametro(){
        return 2 * radio;
    }
    
    
    @Override
    protected double calcularPerimetro(){
        return  2 * PI * radio;              // se hace protected por el metodo heredado padre
    }
                                           // se aplica sobrescritura por la herencia (Polimorfismo)
    
    @Override 
    protected double calcularArea(){
        return Math.pow(radio, 2) * PI;  // Se eleva un numero con el Math.pow
    }
      
    
     
 
     
}
