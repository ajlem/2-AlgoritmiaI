/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package peak;

import java.awt.Point;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Jiasheng y Antoni
 */
public class PeakImplTest {
    
    /**
     * Test of peak method, of class PeakImpl.
     */
    @Test
    public void testPeak() {
        System.out.println("peak");
        int[] a = {1,3,5,7,8,5,2,1};
        Point expResult = new Point(8,4);
        Peak p = new PeakImpl();
        Point result = p.peak(a);
        assertEquals(expResult, result);
    }
    
    @Test
    public void testPeak2() {
        System.out.println("peak 2");
        int[] a = {1,2,3,4,5,6,7,8,10,15,20,21,17,11,10};
        Point expResult = new Point(21,11);
        Peak p = new PeakImpl();
        Point result = p.peak(a);
        System.out.println(result);
        result.getX();
        assertEquals((int)expResult.getX(), (int)result.getX());
       
    }
    
    //Test amb un gran conjunt, valor aproximadament al centre
    @Test
    public void testPeak3() {
        System.out.println("peak 3");
        int[] a = new int[1000000+1000000];
        for(int i=0;i<=1000000;i++){
            a[i] = i;
        }
        int i=1000000;
        for(int j=999998;i<a.length;j--){
            a[i] = j;
            i = i+1;
        }
        
        /*for(int u=0;u<a.length;u++){
            System.out.println("["+u+"] = "+a[u]);
        }*/
        Point expResult = new Point(999999,999999);
        Peak p = new PeakImpl();
        Point result = p.peak(a);
        System.out.println(result);
        result.getX();
        assertEquals((int)expResult.getX(), (int)result.getX());
       
    }
    
    //Test amb un gran conjunt, valor molt a l'esquerra
    @Test
    public void testPeak4() {
        System.out.println("peak 4");
        int[] a = new int[1000000];
        a[0] = 2121212;
        a[1] = 2147483647; //màxim nombre d'integer 32bits amb + i -
        int i=2;
        for(int j=999998;i<a.length;j--){
            a[i] = j;
            i = i+1;
        }
        Point expResult = new Point(2147483647,1);
        Peak p = new PeakImpl();
        Point result = p.peak(a);
        System.out.println(result);
        result.getX();
        assertEquals((int)expResult.getX(), (int)result.getX());
       
    }
    
    //Conjunt de 1 únic element
    @Test
    public void testPeak5() {
        System.out.println("peak 5");
        int[] a = {777};
        Point expResult = new Point(777,0);
        Peak p = new PeakImpl();
        Point result = p.peak(a);
        System.out.println(result);
        result.getX();
        assertEquals((int)expResult.getX(), (int)result.getX());
        assertEquals((int)expResult.getY(), (int)result.getY());
    }
    
}
