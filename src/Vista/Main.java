/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Vista;

import Modelo.WalkOnAMultiplicationTable;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.time.StopWatch;

/**
 *
 * @author N
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        WalkOnAMultiplicationTable w = new WalkOnAMultiplicationTable();
        StopWatch tiempo = new StopWatch();
        
        System.out.println("--------------- EJERCICIO Walk on Multiplication Table ---------------");
        System.out.println("INSTANCIA 1");
        System.out.println("Numero: 10\n");
        tiempo.start();
        
        System.out.print("RESULTADO METODO CANDIDO: ");
        System.out.println(w.metodoCandido(10));
        tiempo.stop();
        long mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos \n");
        tiempo.reset();

        System.out.print( "RESULTADO METODO OPTIMO: ");
        tiempo.start();
        System.out.println(w.metodoOptimo(10));
        tiempo.stop();
        long mili2 = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili2 + " microsegundos \n");
        tiempo.reset();
        
        System.out.println("INSTANCIA 2");
        System.out.println("Numero: 9146\n");
        tiempo.start();
        
        System.out.print("RESULTADO METODO CANDIDO: ");
        System.out.println(w.metodoCandido(9146));
        tiempo.stop();
        long mili5 = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili5 + " microsegundos \n");
        tiempo.reset();

        System.out.print( "RESULTADO METODO OPTIMO: ");
        tiempo.start();
        System.out.println(w.metodoOptimo(9146));
        tiempo.stop();
        long mili6 = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili6 + " microsegundos \n");
        tiempo.reset();
        
        System.out.println("INSTANCIA 3");
        System.out.println("Numero: 10000000019\n");
        tiempo.start();
        
        System.out.print("RESULTADO METODO CANDIDO: ");
        //System.out.println(w.metodoCandido(10000000019l));
        tiempo.stop();
        long mili3 = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili3 + " microsegundos \n");
        tiempo.reset();

        System.out.print( "RESULTADO METODO OPTIMO: ");
        tiempo.start();
        System.out.println(w.metodoOptimo(10000000019l));
        tiempo.stop();
        long mili4 = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili4 + " microsegundos \n");
        tiempo.reset();
    }
    
}
