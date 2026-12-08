package ejerciciofiguras;

/**
 * Cuadrado, subclase que extiende la clase Figura.
 * Como parámetro, requiere la longitud del lado (double).
 * 
 * @author Jiasheng i Toni
 */
public class Cuadrado extends Figura {
    /**
     * Crea una instancia de la clase Cuadrado
     *
     * @param b Longitud lados del cuadrado
     */
    public Cuadrado(double b){
        super(1,b,b);
    }
    
    @Override
    public double area(){
        return super.getPosX()*super.getPosX();
    }
    
    @Override
    public double perimetre() {
        return super.getPosX()*4;
    }
}
