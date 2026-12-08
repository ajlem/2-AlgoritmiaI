package ejerciciofiguras;

/**
 * Triangulo, subclase que extiende la clase Figura.
 * Como parámetro, requiere lados a y b (ambos double). Automáticamente calcula lado c.
 * 
 * @author Jiasheng i Toni
 */
public class Triangulo extends Figura {
    double c;
    
    /**
     * Crea una instancia de la clase Triangulo
     *
     * @param a Lado "a" 
     * @param b Lado "b"
     */
    public Triangulo(double a,double b){
        super(3,a,b);
        this.c = formula();
    }
    
    private double formula(){
        return Math.sqrt(Math.pow(super.getPosX(),2)+Math.pow(super.getPosY(),2));
    }
    
    @Override
    public double area(){
        return Math.sqrt((perimetre()/2)*((perimetre()/2)-super.getPosX())*((perimetre()/2)-super.getPosY())*((perimetre()/2)-c));
    }
    
    @Override
    public double perimetre() {
        return super.getPosX()+super.getPosY()+c;
    }
}
