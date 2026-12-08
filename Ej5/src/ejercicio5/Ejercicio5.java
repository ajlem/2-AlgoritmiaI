/**
 * Este paquete contiene clases relacionadas con la gestión de estudiantes y profesores.
 * Incluye clases para representar Estudiant y Professor, así como utilidades relacionadas.
 */
package ejercicio5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Random;

/**
 * Clase principal del ejercicio 5
 * 
 * @author Antoni y Jiasheng
 */
public class Ejercicio5 {

    private final String NAME_FILE = "first-names.txt";
    private final String ADDRESS_FILE = "address.txt";
    
    private ArrayList<String> NAMES;
    private ArrayList<String> ADDRESSES;
    
    /**
     * Punto de entrada principal de la aplicación.
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Ejercicio5 aux = new Ejercicio5();
        aux.setNameAddress();
        aux.randomAndSort();
    }
    
    /**
     * Da valor a los aArrayList de nombres y direcciones
     */
    private void setNameAddress(){
        NAMES = generateNameArray();
        ADDRESSES = generateAddressArray();
    }
    
    /**
     * Crea aleatoriamente 10^6 personas (cualquier tipo)
     * y después llama a los métodos de ordenación pertinentes
     */
    private void randomAndSort() {
        ArrayList<Persona> lista = new ArrayList<>();
        ArrayList<Estudiant> students = new ArrayList<>();
        ArrayList<Professor> teachers = new ArrayList<>();
        Random r = new Random();

        for (int i = 0; i < Math.pow(10, 6); i++) {
            int aux = r.nextInt(1, 4);
            switch (aux) {
                case 1:
                    Estudiant s = generateStudent();
                    lista.add(s);
                    students.add(s);
                    break;
                case 2:
                    Professor t = generateTeacher();
                    lista.add(t);
                    teachers.add(t);
                    break;
                default:
                    Persona p = new Persona(generateName(), generateAddress());
                    lista.add(p);
                    break;
            }
        }
        printSorted(lista,students,teachers);
    }
    
    /**
     * Llama a los métodos encargados de ordenar cada tipo de dato
     * y los imprime por consola
     */
    private void printSorted(ArrayList<Persona> listaPers, ArrayList<Estudiant> listaE, ArrayList<Professor> listaProf){
        ArrayList<Persona> a = ReverseTop10PersonByName(listaPers);
        ArrayList<Estudiant> b = ReverseTop10StudentByProgrammeAndName(listaE);
        ArrayList<Professor> c = ReverseTop10ProfByAreaAndName(listaProf);
        System.out.println("---- PERSONAS ORDENADAS ----");
        for (int i = 0; i < 10; i++) {
            System.out.println(a.get(i).toString());
        }
        System.out.println(" ");
        System.out.println("---- ESTUDIANTES ORDENADOS ----");
        for (int i = 0; i < 10; i++) {
            System.out.println(b.get(i).toString());
        }
        System.out.println(" ");
        System.out.println("---- PROFESORES ORDENADOS ----");
        for (int i = 0; i < 10; i++) {
            System.out.println(c.get(i).toString());
        }
        System.out.println(" ");
    }
    
    /**
     * Enumeración que representa diferentes programas a los que pueden estar inscritos los estudiantes.
     */
    public enum prog {
        /**
         * Programa de Informática.
         */
        INFORMATICA,

        /**
         * Programa de Robótica.
         */
        ROBOTICA,

        /**
         * Programa de Medicina.
         */
        MEDICINA,

        /**
         * Programa de Letras.
         */
        LETRA,

        /**
         * Programa de Física.
         */
        FISICA,

        /**
         * Programa de Matemática.
         */
        MATEMATICA,

        /**
         * Programa de Economía.
         */
        ECONOMINA
    }

    /**
     * Enumeración que representa diferentes áreas de especialización de los profesores.
     */
    public enum are {
        /**
         * Área de Filosofía.
         */
        FILOSOFIA,

        /**
         * Área de Ciencia.
         */
        CIENCIA,

        /**
         * Área de Letras.
         */
        LETRAS
    }
    
    /**
     * @return NAMES Un ArrayList de nombres. Un método que se encarga de
     * extraer (Lectura) los nombres del fichero y meterlos en un arraylist.
     */
    private ArrayList<String> generateNameArray() {
        ArrayList<String> A = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(NAME_FILE));
            String line;
            while ((line = br.readLine()) != null) {
                A.add(line);
            }
        } catch (IOException e) {
            e.getMessage();
        }
        return A;

    }

    /**
     * @return ADDRESSES Un ArrayList de direcciones. Un método que se encarga
     * de extraer (Lectura) las direcciones del fichero y meterlos en un
     * arraylist.
     */
    private ArrayList<String> generateAddressArray() {
        ArrayList<String> A = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(ADDRESS_FILE));
            String line;
            while ((line = br.readLine()) != null) {
                A.add(line);
            }
        } catch (IOException e) {
            e.getMessage();
        }
        return A;
    }

    /**
     *
     * @return Un objeto aleatorio de la clase Student
     */
    private Estudiant generateStudent() {
        Random r = new Random();
        Estudiant s = new Estudiant(generateName(), generateAddress(), generateProgramme(), r.nextInt(1, 5), r.nextDouble(500, 2000));
        return s;
    }

    /**
     *
     *
     * @return un objeto aleatorio de la clase Teacher.
     */
    private Professor generateTeacher() {
        Random r = new Random();
        Professor t = new Professor(generateName(), generateAddress(), generateArea(), r.nextDouble(2000, 10000));
        return t;
    }

    /**
     * Un método que elige aleatoriamente un elemento de ENUM y lo devuelve como
     * String
     *
     * @return Un string aleatorio para el atributo Programme.
     */
    private String generateProgramme() {

        Random ran = new Random();
        prog[] programas = prog.values();
        int random_p = ran.nextInt(programas.length);
        String programa = programas[random_p].name();
        return programa;

    }

    /**
     * Un método que elige un número aleatorio a partir del array de NAMES.
     *
     *
     * @return Un string aleatorio para el atributo Name.
     */
    private String generateName() {
        String name = "RandomName";
        Random ran = new Random();
        int counter = ran.nextInt(NAMES.size());

        name = NAMES.get(counter);
        return name;
    }

    /**
     * Un método que elige una dirección aleatoria a partir del array de
     * ADDRESSES
     *
     * @return Un string aleatorio para el atributo Address.
     */
    private String generateAddress() {
        String address = "RandomAddress";
        Random ran = new Random();
        int counter = ran.nextInt(ADDRESSES.size());

        address = ADDRESSES.get(counter);

        return address;
    }

    /**
     * Un método que elige aleatoriamente un elemento de ENUM y lo devuelve como
     * String
     *
     * @return Un string aleatorio para el atributo Area.
     */
    private String generateArea() {
        Random ran = new Random();
        are[] areas = are.values();
        int random_p = ran.nextInt(areas.length);
        String area = areas[random_p].name();
        return area;
    }

    /**
     * Un método que define un comparator específico(comparando el atributo
     * Name) para hacer un sort de orden inversa a la ArrayList del parámetro.
     *
     * @param lista una ArrayList de personas
     *
     */
    private ArrayList ReverseTop10PersonByName(ArrayList<Persona> lista) {
        // Precondició:
        
        // Llenguatge natural: 'lista' és un ArrayList no-null amb objectes tipus Persona. 'lista' té, al manco, 10 elements
        
        // P: {∀x∈lista:(Persona^!null) ^ lista.length >= 10}
        
        Comparator personNameComparator = Comparator.comparing(Persona::getNom);
        Collections.sort(lista, personNameComparator.reversed());
        return lista;
        // Postcondició:
        
        // Llenguatge natural: 'lista' és un ArrayList no-null amb objectes tipus Persona, els seus elements
        // estan ordenats descendentment segons 'nom'. 'lista' té el mateix nombre d'elements.
        
        // Q: {∀x∈lista:(Persona^!null) ^ ∀i:lista[i].getNom()≥lista[i+1].getNom() ^ lista.length=lista.length}
    }

    /**
     * Un método que define un comparator específico(comparando el atributo
     * Programa y Nom) para hacer un sort de orden inversa a la ArrayList del parámetro.
     *
     * @param lista una ArrayList de estudiantes
     *
     */
    private ArrayList ReverseTop10StudentByProgrammeAndName(ArrayList<Estudiant> lista) {
        // Precondició:
        
        // Llenguatge natural: 'lista' és un ArrayList no-null amb objectes tipus Estudiant. 'lista' té, al manco, 10 elements
        
        // P: {∀x∈lista:(Estudiant^!null) ^ lista.length >= 10}
        Comparator studentProgrammeComparator = Comparator.comparing(Estudiant::getPrograma);
        Collections.sort(lista, studentProgrammeComparator);
        Comparator studentNameComparator = Comparator.comparing(Estudiant::getNom);
        Collections.sort(lista, studentNameComparator.reversed());
        return lista;
        // Postcondició:
        
        // Llenguatge natural: 'lista' és un ArrayList no-null amb objectes tipus Estudiant, els seus elements
        // estan ordenats descendentment segons 'programa' i 'nom'. 'lista' té el mateix nombre d'elements.
        
        // Q: {∀x∈lista:(Estudiant^!null) ^ ∀i:lista[i].getPrograma()≥lista[i+1].getPrograma() ^ ∀i:lista[i].getNom()≥lista[i+1].getNom() ^ lista.length=lista.length}

    }
    
    /**
     * Un método que define un comparator específico(comparando el atributo
     * Área y Nom) para hacer un sort de orden inversa a la ArrayList del parámetro.
     *
     * @param lista una ArrayList de profesores
     *
     */
    private ArrayList ReverseTop10ProfByAreaAndName(ArrayList<Professor> lista) {
        // Precondició:
        
        // Llenguatge natural: 'lista' és un ArrayList no-null amb objectes tipus Professor. 'lista' té, al manco, 10 elements
        
        // P: {∀x∈lista:(Professor^!null) ^ lista.length >= 10}
        
        Comparator teacherAreaComparator = Comparator.comparing(Professor::getArea);
        Collections.sort(lista, teacherAreaComparator);
        Comparator teacherNameComparator = Comparator.comparing(Professor::getNom);
        Collections.sort(lista, teacherNameComparator.reversed());
        return lista;
        // Postcondició:
        
        // Llenguatge natural: 'lista' és un ArrayList no-null amb objectes tipus Professor, els seus elements
        // estan ordenats descendentment segons 'area' i 'nom'. 'lista' té el mateix nombre d'elements.
        
        // Q: {∀x∈lista:(Professor^!null) ^ ∀i:lista[i].getArea()≥lista[i+1].getArea() ^ ∀i:lista[i].getNom()≥lista[i+1].getNom() ^ lista.length=lista.length}
    }
    
}
