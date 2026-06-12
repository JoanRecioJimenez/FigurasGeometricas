
package figurasgeometricas;


public abstract class FigGeo {
    protected double perimetro;
    protected double area;
    
    
    public double getPerimetro(){
        return perimetro;
    }
    public double getArea(){
        return area;
    }
    
    public abstract double calcularPerimetro();
    public abstract double calcularArea();
    
    
}
