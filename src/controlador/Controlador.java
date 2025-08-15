/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.Scanner;
import modelo.Alumno;

/**
 *
 * @author Estre
 */
public class Controlador {
    
    private Alumno[][] grupo;
    private int filas;
    private int columnas;
    
            //datos 
        public void obtenerDatos() {
            Scanner sc = new Scanner(System.in);

            System.out.print("Ingrese numero de filas: ");
            filas = sc.nextInt();
            System.out.print("Ingrese numero de alumnos por fila (columnas): ");
            columnas = sc.nextInt();

            grupo = new Alumno[filas][columnas];

            for (int i = 0; i < filas; i++) {
                for (int j = 0; j < columnas; j++) {
                    sc.nextLine(); // limpiar buffer
                    System.out.println("Ingrese datos del alumno [" + (i+1) + "][" + (j+1) + "]:");
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Carrera: ");
                    String carrera = sc.nextLine();
                    System.out.print("Cuatrimestre: ");
                    String cuatrimestre = sc.next();
                    System.out.print("Promedio: ");
                    float promedio = sc.nextFloat();

                    grupo[i][j] = new Alumno(nombre, carrera, cuatrimestre, edad, promedio);
                }
            }
        }
        
        public void generarCalculos(){
            // Promedio por fila
            double[] promedioFila = new double[filas];
            for (int i = 0; i < filas; i++) {
                double suma = 0;
                for (int j = 0; j < columnas; j++) {
                    suma += grupo[i][j].getPromedio();
                }
                promedioFila[i] = suma / columnas;
                System.out.println("La fila " + (i+1) + " tiene un promedio de: " + promedioFila[i]);
            }
            
            // Promedio de edad grupal
            int sumaEdades = 0;
            int totalAlumnos = filas * columnas;
            for (int i = 0; i < filas; i++) {
                for (int j = 0; j < columnas; j++) {
                    sumaEdades += grupo[i][j].getEdad();
                }
            }
            double promedioEdad = sumaEdades / totalAlumnos;
            
            System.out.println("El promedio de edad grupal es de: "+promedioEdad);
            
            // Fila más destacada
            promedioFila = new double[filas];
            int filaDestacada = 0;
            for (int i = 1; i < filas; i++) {
                double suma =0;
            for (int j =0; j<columnas;j++) {
              suma+=grupo[i][j].getPromedio();
            }
            promedioFila[i]=suma/columnas;
        }
            for (int i = 1; i < filas; i++) {
                if (promedioFila[i]>promedioFila[filaDestacada]){
                    filaDestacada=i;
                }
                    }       
            
            System.out.println("La fila mas destacada es la fila: " + (filaDestacada + 1) +
                           " con un promedio de: " + promedioFila[filaDestacada]);
 
            // Alumno más destacado
            Alumno mejorAlumno = grupo[0][0];
            for (int i = 0; i < filas; i++) {
                for (int j = 0; j < columnas; j++) {
                    if (grupo[i][j].getPromedio() > mejorAlumno.getPromedio()) {
                        mejorAlumno = grupo[i][j];
                    }
                }
            }
            System.out.println("El alumno mas destacado es: " + mejorAlumno.getNombre() +
                               " con un promedio de: " + mejorAlumno.getPromedio());
        }
     
}