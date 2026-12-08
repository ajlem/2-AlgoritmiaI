package ejercicio5;

import java.util.Objects;

/**
 * La clase Estudiant representa a un estudiante que hereda de la clase Persona.
 */
public class Estudiant extends Persona {
    private String programa; // El programa al que el estudiante está inscrito.
    private int curs; // El año o curso en el que se encuentra el estudiante.
    private double quota; // La cuota o tarifa pagada por el estudiante.
    
    /**
     * Constructor de la clase Estudiant.
     *
     * @param nom       El nombre del estudiante.
     * @param direccion La dirección del estudiante.
     * @param programa  El programa al que el estudiante está inscrito.
     * @param curs      El año o curso en el que se encuentra el estudiante.
     * @param quota     La cuota o tarifa pagada por el estudiante.
     */
    public Estudiant(String nom, String direccion,String programa,int curs, double quota) {
        super(nom, direccion);
        this.programa = programa;
        this.curs=curs;
        this.quota=quota;
    }

    /**
     * Obtiene el programa al que el estudiante está inscrito.
     *
     * @return El programa del estudiante.
     */
    public String getPrograma() {
        return programa;
    }

    /**
     * Establece el programa al que el estudiante está inscrito.
     *
     * @param programa El programa del estudiante.
     */
    public void setPrograma(String programa) {
        this.programa = programa;
    }

    /**
     * Obtiene el año o curso en el que se encuentra el estudiante.
     *
     * @return El año o curso del estudiante.
     */
    public int getCurs() {
        return curs;
    }

    /**
     * Establece el año o curso en el que se encuentra el estudiante.
     *
     * @param curs El año o curso del estudiante.
     */
    public void setCurs(int curs) {
        this.curs = curs;
    }

    /**
     * Obtiene la cuota o tarifa pagada por el estudiante.
     *
     * @return La cuota del estudiante.
     */
    public double getQuota() {
        return quota;
    }

    /**
     * Establece la cuota o tarifa pagada por el estudiante.
     *
     * @param quota La cuota del estudiante.
     */
    public void setQuota(double quota) {
        this.quota = quota;
    }

    /**
     * Devuelve una representación en forma de String del estudiante.
     *
     * @return Un String que representa al estudiante, incluyendo su nombre, dirección,
     *         programa, curso y cuota.
     */
    @Override
    public String toString() {
        String pers = super.toString();
        return "Estudiant/"+pers+",{programa=" + programa + ", curs=" + curs + ", quota=" + quota + '}';
    }

    /**
     * Compara si dos objetos de tipo Estudiant son iguales.
     *
     * @param obj El objeto a comparar con el estudiante actual.
     * @return true si los objetos son iguales, false en caso contrario.
     */
    @Override
    public boolean equals(Object obj) { //REV
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Estudiant other = (Estudiant) obj;
        if (this.curs != other.curs) {
            return false;
        }
        if (Double.doubleToLongBits(this.quota) != Double.doubleToLongBits(other.quota)) {
            return false;
        }
        return Objects.equals(this.programa, other.programa);
    }   
    
}
