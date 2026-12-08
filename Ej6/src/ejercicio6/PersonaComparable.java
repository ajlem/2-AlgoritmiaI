package ejercicio6;

/**
 * La clase PersonaComparable representa una clase que guarda nombre y edad de una persona,
 * Más importante, implementa la interfaz Comparable para permitir la comparación
 * en función de su edad en el compareTo().
 * 
 * @author Jiasheng Liu y Antoni Jaume
 */
public class PersonaComparable implements Comparable<PersonaComparable> {
    String nom;
    int edad;

    /**
     * Constructor que crea una instancia de PersonaComparable con nombre y edad (parámetro)
     *
     * @param nom  El nombre de la persona.
     * @param edad La edad de la persona.
     */
    public PersonaComparable(String nom, int edad) {
        this.nom = nom;
        this.edad = edad;
    }  

    /* GETTERS I SETTERS */
    
    
    /**
     * Obtiene el nombre de la persona.
     *
     * @return El nombre de la persona.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Establece el nombre de la persona.
     *
     * @param nom El nombre de la persona.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Obtiene la edad de la persona.
     *
     * @return La edad de la persona.
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Establece la edad de la persona.
     *
     * @param edad La edad de la persona.
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    
    /**
     * Compara la edad de esta persona con la edad de otra persona.
     *
     * @param pers La persona con la que se compara la edad.
     * @return Un valor positivo si esta persona es mayor, un valor negativo si es menor y 0 si son de la misma edad.
     */
    @Override
    public int compareTo(PersonaComparable pers) {
        if (this.getEdad()>pers.getEdad()) {
            return 1;
        }else if (this.getEdad()<pers.getEdad()) {
            return -1;
        }else {
            return 0;
        }
    }
    
    
}
