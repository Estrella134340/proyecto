/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Estre
 */
public class Alumno {
    
    
    private String nombre,carrera,cuatrimestre;
    private int edad;
    private float promedio;

    public String getNombre() {
        return nombre;
    }

    public String getCarrera() {
        return carrera;
    }

    public String getCuatrimestre() {
        return cuatrimestre;
    }

    public int getEdad() {
        return edad;
    }

    public float getPromedio() {
        return promedio;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public void setCuatrimestre(String cuatrimestre) {
        this.cuatrimestre = cuatrimestre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setPromedio(float promedio) {
        this.promedio = promedio;
    }

    public Alumno(String nombre, String carrera, String cuatrimestre, int edad, float promedio) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.cuatrimestre = cuatrimestre;
        this.edad = edad;
        this.promedio = promedio;
    }
    
    public Alumno() {
    }

    @Override
    public String toString() {
        return "Alumno{" + "nombre=" + nombre + ", carrera=" + carrera + ", cuatrimestre=" + cuatrimestre + ", edad=" + edad + ", promedio=" + promedio + '}';
    }
    
}
