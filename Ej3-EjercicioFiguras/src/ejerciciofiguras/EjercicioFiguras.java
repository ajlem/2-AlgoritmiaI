package ejerciciofiguras;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

/**
 * Esta clase contiene el main() del programa, que crea una instancia que genera figuras aleatorias
 * con áreas y perimetros también aleatorias y muestra la información en consola.
 * 
 * @author Jiasheng i Toni
 */
public class EjercicioFiguras {
    private final int NUM_FIGURES = 10000;
    private final double MIN_X = 1;
    private final double MAX_X = 100;
    private final double MIN_Y = 1;
    private final double MAX_Y = 100;
    
    /**
     * Método main, empieza la ejecución y crea una instancia
     *
     * @param args Argumentos
     */
    public static void main(String[] args) {
        EjercicioFiguras instancia = new EjercicioFiguras();
        instancia.programa();
    }

    /**
     * Ejecuta diversas subrutinas (generar figuras, metSum y metStream y ordenarFiguras)
     */
    private void programa(){
//        * Heu de generar de manera aleatòria 10000 figures i emmagatzemar-les en una Collection
        System.out.println("Generant figures...");
        Collection<Figura> figuras = new ArrayList();
        for(int i=0;i<NUM_FIGURES;i++){
            figuras.add(figuraAleatoria());
        }
        System.out.println(figuras);
        System.out.println("\n- - - - - - - - - - - - - - - - - - - - - - - -\n");
//        metBucles i metStream compleixen:        
//        * Heu de calcular la suma de les àrees i perímetres de totes les figures
//        * Heu de calcular la suma de les àrees i perímetres de cada tipus de figura
//        * Heu de calcular l’àrea màxima i mínima de totes les figures i per a cada tipus de figures.    

        metBucles(figuras); //Métode usant múltiples bucles for()
        System.out.println("\n- - - - - - - - - - - - - - - - - - - - - - - -\n");
        metStream(figuras); //Métode aprofitant les característiques del COllections
        
        System.out.println("\n- - - - - - - - - - - - - - - - - - - - - - - -\n");

//        Heu de poder ordenar les figures per àrees i per perímetre i mostrar les 10 primeres.
        ordenarFiguras(figuras);
        System.out.println("\n- - - - - - - - - - - - - - - - - - - - - - - -\n");
        System.out.println("Fin. ");
    }
    
    /**
     * Método mediante bucles for que suma áreas/perímetros y áreas max/mín
     *
     * @param figuras Collection de figuras.
     * @return Suma áreas/perímetros i área max/mín (impreso por consola)
     */
    private void metBucles(Collection<Figura> figuras){
        //0 = suma Area/perimetro ; 
        //1~4 = suma Area/Perimetro según tipo de figura i-1; 1=0=circulo; 2=1=Cuadrado, etc.
        double[] sumAreas = new double[5];
        double[] sumPerimetros = new double[5];
        
        Figura[] maxAreas = new Figura[5];
        Figura[] minAreas = new Figura[5];

        for (Figura figura : figuras) {
            if(maxAreas[0] == null || figura.area() > maxAreas[0].area()){
                maxAreas[0] = figura;
            }
            if(minAreas[0] == null || figura.area() < minAreas[0].area()){
                minAreas[0] = figura;
            }
            
            sumPerimetros[0] += figura.perimetre();
            sumAreas[0] += figura.area();
            
            int tipoFigura = figura.getTipus();
            if(maxAreas[tipoFigura+1] == null || figura.area() > maxAreas[tipoFigura+1].area()){
                maxAreas[tipoFigura+1] = figura;
            }
            if(minAreas[tipoFigura+1] == null || figura.area() < minAreas[tipoFigura+1].area()){
                minAreas[tipoFigura+1] = figura;
            }
            
            sumPerimetros[tipoFigura+1] += figura.perimetre();
            sumAreas[tipoFigura+1] += figura.area(); 
        }
        
        System.out.println("MÉTODO MEDIANTE BUCLES for()");
        
        System.out.println("\nSUMA AREAS: "+sumAreas[0]);
        System.out.println("SUMA PERIMETROS: "+sumPerimetros[0]);
        
        System.out.println("\nSUMA AREAS Circulos: "+sumAreas[1]);
        System.out.println("SUMA PERIMETROS Circulos: "+sumPerimetros[1]);
        
        System.out.println("\nSUMA AREAS Cuadrados: "+sumAreas[2]);
        System.out.println("SUMA PERIMETROS Cuadrados: "+sumPerimetros[2]);
        
        System.out.println("\nSUMA AREAS Rectangulo: "+sumAreas[3]);
        System.out.println("SUMA PERIMETROS Rectangulo: "+sumPerimetros[3]);
        
        System.out.println("\nSUMA AREAS Triangulo: "+sumAreas[4]);
        System.out.println("SUMA PERIMETROS Triangulo: "+sumPerimetros[4]); 
        
        System.out.print("\nFIG. CON MAXIMA AREA: "+maxAreas[0]);
        System.out.print("\nFIG. CON MINIMA AREA: "+minAreas[0]);
        
        System.out.print("\nCIRCULO CON MAXIMA AREA: "+maxAreas[1]);
        System.out.print("\nCIRCULO CON MINIMA AREA: "+minAreas[1]);
        
        System.out.print("\nCUADRADO CON MAXIMA AREA: "+maxAreas[2]);
        System.out.print("\nCUADRADO CON MINIMA AREA: "+minAreas[2]);
        
        System.out.print("\nRECTANGULO CON MAXIMA AREA: "+maxAreas[3]);
        System.out.print("\nRECTANGULO CON MINIMA AREA: "+minAreas[3]);
        
        System.out.print("\nTRIANGULO CON MAXIMA AREA: "+maxAreas[4]);
        System.out.print("\nTRIANGULO CON MINIMA AREA: "+minAreas[4]);
    }
    
    /**
     * Método mediante el .stream() propio del Collections. Suma de áreas/perímetros y áreas max/mín
     *
     * @param figuras Collection de figuras.
     * @return Suma áreas/perímetros i área max/mín (impreso por consola)
     */
    private void metStream(Collection<Figura> figuras){
        double sumAreas = figuras.stream().mapToDouble(Figura::area).sum();
        double sumPerimetros = figuras.stream().mapToDouble(Figura::perimetre).sum();
        
        double sumAreasCirculo = figuras.stream().filter(o -> o.getTipus() == 0).mapToDouble(Figura::area).sum();
        double sumPerimetrosCirculo = figuras.stream().filter(o -> o.getTipus() == 0).mapToDouble(Figura::perimetre).sum();
    
        double sumAreasCuadrado = figuras.stream().filter(o -> o.getTipus() == 1).mapToDouble(Figura::area).sum();
        double sumPerimetrosCuadrado = figuras.stream().filter(o -> o.getTipus() == 1).mapToDouble(Figura::perimetre).sum();
        
        double sumAreasTriangulo = figuras.stream().filter(o -> o.getTipus() == 3).mapToDouble(Figura::area).sum();
        double sumPerimetrosTriangulo = figuras.stream().filter(o -> o.getTipus() == 3).mapToDouble(Figura::perimetre).sum();
    
        double sumAreasRectangulo = figuras.stream().filter(o -> o.getTipus() == 2).mapToDouble(Figura::area).sum();
        double sumPerimetrosRectangulo = figuras.stream().filter(o -> o.getTipus() == 2).mapToDouble(Figura::perimetre).sum();
    
        System.out.println("MÉTODO MEDIANTE .stream() y .filter()");
        
        System.out.println("\nSUMA AREAS: "+sumAreas);
        System.out.println("SUMA PERIMETROS: "+sumPerimetros);
        
        System.out.println("\nSUMA AREAS Circulos: "+sumAreasCirculo);
        System.out.println("SUMA PERIMETROS Circulos: "+sumPerimetrosCirculo);
        
        System.out.println("\nSUMA AREAS Cuadrados: "+sumAreasCuadrado);
        System.out.println("SUMA PERIMETROS Cuadrados: "+sumPerimetrosCuadrado);
        
        System.out.println("\nSUMA AREAS Rectangulo: "+sumAreasRectangulo);
        System.out.println("SUMA PERIMETROS Rectangulo: "+sumPerimetrosRectangulo);
        
        System.out.println("\nSUMA AREAS Triangulo: "+sumAreasTriangulo);
        System.out.println("SUMA PERIMETROS Triangulo: "+sumPerimetrosTriangulo);
        
        Figura maxFigura = figuras.stream().max(Comparator.comparing(Figura::area)).get();
        Figura minFigura = figuras.stream().min(Comparator.comparing(Figura::area)).get();
        
        Figura maxCirculo = figuras.stream().filter(o -> o.getTipus() == 0).max(Comparator.comparing(Figura::area)).get();
        Figura minCirculo = figuras.stream().filter(o -> o.getTipus() == 0).min(Comparator.comparing(Figura::area)).get();
        
        Figura maxCuadrado = figuras.stream().filter(o -> o.getTipus() == 1).max(Comparator.comparing(Figura::area)).get();
        Figura minCuadrado = figuras.stream().filter(o -> o.getTipus() == 1).min(Comparator.comparing(Figura::area)).get();
        
        Figura maxRectangulo = figuras.stream().filter(o -> o.getTipus() == 2).max(Comparator.comparing(Figura::area)).get();
        Figura minRectangulo = figuras.stream().filter(o -> o.getTipus() == 2).min(Comparator.comparing(Figura::area)).get();
        
        Figura maxTriangulo = figuras.stream().filter(o -> o.getTipus() == 3).max(Comparator.comparing(Figura::area)).get();
        Figura minTriangulo = figuras.stream().filter(o -> o.getTipus() == 3).min(Comparator.comparing(Figura::area)).get();
        
        System.out.print("\nFIG. CON MAXIMA AREA: "+maxFigura);
        System.out.print("\nFIG. CON MINIMA AREA: "+minFigura);
        
        System.out.print("\nCIRCULO CON MAXIMA AREA: "+maxCirculo);
        System.out.print("\nCIRCULO CON MINIMA AREA: "+minCirculo);
        
        System.out.print("\nCUADRADO CON MAXIMA AREA: "+maxCuadrado);
        System.out.print("\nCUADRADO CON MINIMA AREA: "+minCuadrado);
        
        System.out.print("\nRECTANGULO CON MAXIMA AREA: "+maxRectangulo);
        System.out.print("\nRECTANGULO CON MINIMA AREA: "+minRectangulo);
        
        System.out.print("\nTRIANGULO CON MAXIMA AREA: "+maxTriangulo);
        System.out.print("\nTRIANGULO CON MINIMA AREA: "+minTriangulo);
    }
    
    /**
     * Ordena figuras poasadas por parámetro y lo muestra por consola
     * 
     * @param figuras Collection de figuras
     */
    private void ordenarFiguras(Collection<Figura> figuras){
        List<Figura> areaFigurasDescendiente = figuras.stream().sorted(Comparator.comparing(Figura::area).reversed()).collect(Collectors.toList());
        List<Figura> perimetroFigurasDescendiente = figuras.stream().sorted(Comparator.comparing(Figura::perimetre).reversed()).collect(Collectors.toList());
        System.out.println("\nTOP FIGURAS SEGÚN AREA/PERIMETRO\n");
        for(int i = 0; i<10;i++){
            System.out.print("TOP "+(i+1)+" AREA: "+areaFigurasDescendiente.get(i));
            System.out.print("TOP "+(i+1)+" PERIMETRO: "+perimetroFigurasDescendiente.get(i));
        }
    }
    
    /**
     * Genera una figura aleatoria con parámetros aleatorios (dentro de un rango según variables globales MIN_X, MIN_Y, MAX_X y MAX_Y)
     *
     * @return fig Figura aleatoria
     */
    private Figura figuraAleatoria(){
        Random rand = new Random();
        int sel = rand.nextInt(4);
        Figura fig = null;
        double x = MIN_X + (MAX_X - MIN_X) * rand.nextDouble();
        double y = MIN_Y + (MAX_Y - MIN_Y) * rand.nextDouble();
        switch(sel){
            case 0:
                fig = new Circulo(x);
                break;
            case 1:
                fig = new Cuadrado(x);
                break;
            case 2:
                fig = new Rectangulo(x,y);
                break;
            case 3:
                fig = new Triangulo(x,y);
                break;
        }
        return fig;
    }
    
}
