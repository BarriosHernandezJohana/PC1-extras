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
public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        
        System.out.println("---Calculadora de areas");
        System.out.println("1: Circulo");
        System.out.println("2. Cuadrado");
        System.out.println("3. Triangulo");
        System.out.println("4. Rectangulo");
        System.out.print("Seleccione una figura: ");
        
        int opcion = lector.nextInt();
        double area= 0;
        
        switch(opcion){
            case 1:
                System.out.print("Ingrese el radio: ");
                double radio = lector.nextDouble();
                area = 3.1416 * radio * radio;
                break;
            
            case 2:
                System.out.print("Ingrese el lado: ");
                double lado = lector.nextDouble();
                area = lado * lado;
                break;
            
            case 3:
                System.out.print("Ingrese la base: ");
                double baseT = lector.nextDouble();
                System.out.print("Ingrese la altura: ");
                double alturaT = lector.nextDouble();
                area = (baseT * alturaT)/2;
                break;
                
            case 4:
                System.out.print("Ingrese la base: ");
                double baseR = lector.nextDouble();
                System.out.print("Ingrese la altura: ");
                double alturaR = lector.nextDouble();
                area = baseR * alturaR;
                break;
                
            default:
                System.out.println("Opcion no valida");
                return;
        }
        
        System.out.printf("El area es: %5.2f%n", area);
        lector.close();
    }
}
