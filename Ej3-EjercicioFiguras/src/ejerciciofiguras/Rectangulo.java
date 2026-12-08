package ejerciciofiguras;

/**
 * Rectangulo, subclase que extiende la clase Figura.
 * Como parámetro, requiere la base y altura (ambos double).
 * 
 * @author Jiasheng i Toni
 */
public class Rectangulo extends Figura {
    /**
     * Crea una instancia de la clase Rectangulo
     *
     * @param b Lado horizontal (base)
     * @param h Lado vertical (altura)
     */
    public Rectangulo(double b,double h){
        super(2,b,h);
    }
    
    @Override
    public double area(){
        return super.getPosX()*super.getPosY();
    }
    
    @Override
    public double perimetre() {
        return (2*super.getPosX())+(2*super.getPosY());
    }
}
