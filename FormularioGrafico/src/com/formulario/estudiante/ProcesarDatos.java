/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.formulario.estudiante;

/**
 *
 * @author LENOVO
 */
public class ProcesarDatos {
    
    // Atributos privados que almacenan los datos del estudiante    
    private String Nombre;
    private String Apellido;
    private String Matricula;
    private String Cuatrimestre;

    // Constructor con parametros
    public ProcesarDatos() {
    }
    
     // Constructor que recibe los datos del estudiante desde el inicio
    public ProcesarDatos(String Nombre, String Apellido, String Matricula, String Cuatrimestre) {
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.Matricula = Matricula;
        this.Cuatrimestre = Cuatrimestre;
    }

    // Métodos get y set de cada atributo para acceder y modificar su contenido
    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public String getMatricula() {
        return Matricula;
    }

    public void setMatricula(String Matricula) {
        this.Matricula = Matricula;
    }

    public String getCuatrimestre() {
        return Cuatrimestre;
    }

    public void setCuatrimestre(String Cuatrimestre) {
        this.Cuatrimestre = Cuatrimestre;
    }
    
// Método toString para mostrar los datos con formato organizado
@Override
public String toString() {
    return "📘 DATOS DEL ESTUDIANTE\n"
            + "--------------------------------\n"
            + "Nombre: " + Nombre + "\n"
            + "Apellido: " + Apellido + "\n"
            + "Matrícula: " + Matricula + "\n"
            + "Cuatrimestre: " + Cuatrimestre + "\n"
            + "--------------------------------";
}
 }

