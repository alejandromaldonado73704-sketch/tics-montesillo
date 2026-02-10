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
package Tema_1IDE;


public class Student {
    private String controlNumber;
    private String name;
    private String career;
    private String gender;

    public Student(String controlNumber, String name, String career, String gender) {
        this.controlNumber=controlNumber;
        this.name=name;
        this.career=career;
        this.gender=gender;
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

    public void setControlNumber(String controlNumber) {
        this.controlNumber = controlNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCareer(String career) {
        this.career = career;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    
    


    }

  
 
    
    

