/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nota;
import java.util.Scanner;
/**
 *
 * @author Lenovo
 */
public class Nota {
// Función de tres notas como parámetros y retorna el promedio
    public static double calcularPromedio(double nota1, double nota2, double nota3) {
        double suma = nota1 + nota2 + nota3;
        double promedio = suma / 3;
        return promedio; //este es el retorno del valor 
    }
  // El estudiante aprueba o reprueba
    public static String obtenerEstado(double promedio) {
        if (promedio >= 7.0) {
            return "APROBADO ";
        } else {
            return "REPROBADO ";
        }
    }

    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);

        System.out.println("Promedio de Notas");
        System.out.print("Ingrese la nota 1 (0-10): ");
        double nota1 = sm.nextDouble();

        System.out.print("Ingrese la nota 2 (0-10): ");
        double nota2 = sm.nextDouble();

        System.out.print("Ingrese la nota 3 (0-10): ");
        double nota3 = sm.nextDouble();

        // Llamada a las funciones: se pasan parámetros y se captura el retorno
        double promedio = calcularPromedio(nota1, nota2, nota3);
        String estado = obtenerEstado(promedio);

        System.out.println("\n Resultado");
        System.out.printf("Promedio: %.2f%n", promedio);
        System.out.println("Estado:   " + estado);

        sm.close();
    }
}
