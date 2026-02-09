/*
* 20026 ITESS-TICs
*Periodo:Enero-Junio
*Asignatura:Programacion Orientada a Objetos
*Docente:Javier Montesillo 
*Descripcion: Tema 1. ENTORNO DE DESARROLLO
1.2.-PROCESO DE DESAROLLO
*                     Prueba del entorno de desarrollo y github
*Programador:JAMC
*Fecha:06/02/2026
 */
package Toma1IDE;


public class Student {
    private String controlNumber;
    private String name;
    private String career;
    private String gender;

    public Student() {
    }

    public String getControlNumber() {
        return controlNumber;
    }

    public String getName() {
        return name;
    }

    public String getCareer() {
        return career;
    }

    public String getGender() {
        return gender;
    }

    @Override
    public String toString() {
        return "Student{" + "controlNumber=" + controlNumber + ", name=" + name + ", career=" + career + ", gender=" + gender + '}';
    }
    
    
}
