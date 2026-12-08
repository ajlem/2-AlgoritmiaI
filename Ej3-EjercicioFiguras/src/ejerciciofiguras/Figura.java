package ejerciciofiguras;

/**
 * Clase superior abstracta que las diferentes figuras deben extender
 * 
 * @author Jiasheng i Toni
 */
public abstract class Figura implements Comparable<Figura> {
    private double posX;
    private double posY;
    private int tipus;
    
    private boolean compareAreas = true;
    
    /**
     * Crea una instancia de la clase Figura
     *
     * @param tipus int numérico 0-3 (respectivamente: Círculo,Cuadrado,Rectángulo,Triangulo)
     * @param posX Lado x (generalmente, base)
     * @param posY Lado y (generalmente, altura)
     */
    public Figura(int tipus, double posX, double posY){
        this.tipus = tipus;
        this.posX = posX;
        this.posY = posY;
    }

    /**
     * Devuelve posición horizontal
     * 
     * @return posX Posición horizontal
     */
    public double getPosX() {
        return posX;
    }

    /**
     * Devuelve posición vertical
     * 
     * @return posY Posición vertical
     */
    public double getPosY() {
        return posY;
    }

    /**
     * Hace set de la posición horizontal
     * 
     * @param posX posición horizontal
     */
    public void setPosX(double posX) {
        this.posX = posX;
    }

    /**
     * Hace set de la posición vertical
     * 
     * @param posY posición vertical
     */
    public void setPosY(double posY) {
        this.posY = posY;
    }
    
    /**
     * Devuelve tipo de figura
     * 
     * @return Tipo de figura (int)
     */
    public int getTipus(){
        return tipus;
    }
    
    /**
     * Clase que compara la figura con otra
     *
     * @param o Figura con la que comparar
     * @return int representando comparación
     */
    @Override
    public int compareTo(Figura o){
        if(compareAreas){
            return (int) (this.area()-o.area());
        }else{
            return (int) (this.perimetre()-o.perimetre());
        }
    }
    
    /**
     * Área figura
     *
     * @return Área (double)
     */
    public abstract double area();
    
    /**
     * Perímetro figura
     *
     * @return Perímetro (double)
     */
    public abstract double perimetre();
    
    /**
     * Devuelve un String sobre la figura
     *
     * @return String con datos de la figura
     */
    @Override 
    public String toString() {
        String tipusFig = "Figura: Desconeguda";
        switch(tipus){
            case 0:
                tipusFig = "Figura: Cercle";
                break;
            case 1:
                tipusFig = "Figura: Quadrat";
                break;
            case 2:
                tipusFig = "Figura: Rectangle";
                break;
            case 3:
                tipusFig = "Figura: Triangle";
                break;
        }
        return tipusFig+"; Area="+area()+"; Perimetre="+perimetre()+"\n";
    }
}
