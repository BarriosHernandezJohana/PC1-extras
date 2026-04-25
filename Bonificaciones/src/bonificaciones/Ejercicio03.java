/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bonificaciones;
import java.util.Scanner;

/**
 *
 * @author Johana
 */
public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        
        double tarifa, sueldoNormal, sueldoExtra = 0, bonoMovilidad = 0, total;
        int cantidad;
        
        System.out.print("Ingrese la tarifa por hora: ");
        tarifa = lector.nextDouble();
        
        System.out.print("Ingrese las horas trabajadas: ");
        cantidad = lector.nextInt();
        
        if (cantidad>40){
            sueldoNormal = 40 * tarifa;
            
            int horasExtras = cantidad-40;
            
            sueldoExtra = horasExtras * (tarifa*1.5);
        } else {
            sueldoNormal = cantidad * tarifa;
            sueldoExtra = 0;
        }
        
        if (sueldoNormal>1500){
            bonoMovilidad = sueldoNormal * 0.15;
        }else{
            bonoMovilidad = 0;
        }
        
        total = sueldoNormal + sueldoExtra + bonoMovilidad;
        
        System.out.println("\n---RESULTADOS---");
        
        System.out.printf("Sueldo horas normales(40h): S/ %5.2f%n", sueldoNormal);
        System.out.printf("Sueldo horas extras (5h): S/ %5.2f%n", sueldoExtra);
        System.out.printf("Bono de movilidad: S/ %5.2f%n", bonoMovilidad);
        System.out.printf("Total neto a pagar: S/ %5.2f%n", total);
        
        lector.close();
    }
}
