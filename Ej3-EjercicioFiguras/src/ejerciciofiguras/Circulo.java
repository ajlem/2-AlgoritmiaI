package ejerciciofiguras;

/**
 * Circulo, subclase que extiende la clase Figura.
 * Como parámetro, requiere el radio del círculo (double).
 * 
 * @author Jiasheng i Toni
 */
public class Circulo extends Figura {
    /**
     * Crea una instancia de la clase Circulo
     *
     * @param rad Radio del círculo
     */
    public Circulo(double rad){ //Usando radio del círculo
        super(0,rad,rad);
    }
    
    @Override
    public double area(){
        return Math.PI*Math.pow(super.getPosX(),2);
    }
    
    @Override
    public double perimetre() {
        return 2*Math.PI*super.getPosX();
    }
}
