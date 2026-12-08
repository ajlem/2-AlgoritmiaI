package ejercicio5;

/**
 * La clase Professor representa a un profesor que hereda de la clase Persona.
 */
public class Professor extends Persona {
    private String area;  // El área de especialización del profesor.
    private double sou; // El salario del profesor.

    /**
     * Constructor de la clase Professor.
     *
     * @param nom       El nombre del profesor.
     * @param direccion La dirección del profesor.
     * @param area      El área de especialización del profesor.
     * @param sou       El salario del profesor.
     */
    public Professor(String nom, String direccion, String area, double sou) {
        super(nom, direccion);
        this.area = area;
        this.sou = sou;
    }

    /**
     * Obtiene el área de especialización del profesor.
     *
     * @return El área del profesor.
     */
    public String getArea() {
        return area;
    }

    /**
     * Establece el área de especialización del profesor.
     *
     * @param area El área del profesor.
     */
    public void setArea(String area) {
        this.area = area;
    }

    /**
     * Obtiene el salario del profesor.
     *
     * @return El salario del profesor.
     */
    public double getSou() {
        return sou;
    }

    /**
     * Establece el salario del profesor.
     *
     * @param sou El salario del profesor.
     */
    public void setSou(double sou) {
        this.sou = sou;
    }

    /**
     * Devuelve una representación en forma de String del profesor.
     *
     * @return Un String que representa al profesor, incluyendo su nombre, dirección, área de
     *         especialización y salario.
     */
    @Override
    public String toString() {
        String pers = super.toString();
        return "Professor/"+pers+",{" + "area=" + area + ", sou=" + sou + '}';
    }
    
    
}
