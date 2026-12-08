package ejercicio5;

import java.util.Objects;

/**
 * La classe Persona representa una persona que té un nom i una direcció.
 */
public class Persona {
    private String nom; //Nom de la persona
    private String direccion; //Direcció de la persona
    
    /**
     * Crea una nova instància de la classe Persona amb el nom i la direcció especificats.
     *
     * @param nom       El nom de la persona.
     * @param direccion La direcció de la persona.
     */
    public Persona(String nom,String direccion){
        this.nom = nom;
        this.direccion = direccion;
    }

    /**
     * Obté el nom de la persona.
     *
     * @return El nom de la persona.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Estableix el nom de la persona.
     *
     * @param nom El nou nom de la persona.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Obté la direcció de la persona.
     *
     * @return La direcció de la persona.
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     * Estableix la direcció de la persona.
     *
     * @param direccion La nova direcció de la persona.
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

     /**
     * Retorna un String de la Persona en format:
     * "Persona{nom=nom, adreça=direccion}"
     *
     * @return Una String que representa la persona.
     */
    @Override
    public String toString() {
        return "Persona{" + "nom=" + nom + ", adreça=" + direccion + '}';
    }

    /**
     * Compara aquesta persona amb un altre objecte per veure si són iguals.
     *
     * @param obj L'objecte amb el qual es compara aquesta persona.
     * @return Cert si les persones són iguals, fals en cas contrari.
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
        final Persona other = (Persona) obj;
        if (!Objects.equals(this.nom, other.nom)) {
            return false;
        }
        return Objects.equals(this.direccion, other.direccion);
    }
    
    /**
     * Compara aquesta persona amb una altra persona basant-se en el seu nom.
     *
     * @param other L'altra persona amb la qual es compara aquesta persona.
     * @return Un valor negatiu si aquesta persona té un nom anterior en ordre lexicogràfic,
     *         un valor positiu si té un nom posterior, i zero si tenen el mateix nom.
     */
    public int compareTo(Persona other) { //"compareTo by name"
        return this.nom.compareTo(other.getNom());
    }
    
}
