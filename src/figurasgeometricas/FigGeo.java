
package figurasgeometricas;


public abstract class FigGeo {


    
    
    public double getPerimetro(){
        return this.calcularPerimetro();
    }
    public double getArea(){
        return this.calcularArea();
    }
    
    protected abstract double calcularPerimetro();
    protected abstract double calcularArea();
    
        
}
