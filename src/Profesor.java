import java.util.ArrayList;
import java.util.List;

public class Profesor extends Persona implements MiembroUniversidad{
    private String especialidad;
    private int añosExperencia;
    private List <String> materiasAsignadas;

    public Profesor(){
        this.materiasAsignadas = new ArrayList<>();
    }

    public Profesor(String especialidad, int añosExperencia, String nombre, String apellido, int edad, String documento){
        super(nombre, apellido, edad, documento);
        this.especialidad = especialidad;
        this.añosExperencia = añosExperencia;
        this.materiasAsignadas = new ArrayList<>();
    }

    public String getEspecialidad(){
        return especialidad;
    }
    public void setEspecialidad(String especialidad){
        this.especialidad = especialidad;
    }
    public int getAñosExperiencia(){
        return añosExperencia;
    }
    public void setAñosExperiencia(int añosExperencia){
        this.añosExperencia = añosExperencia;
    }
    public void asignarMaterias(String materia) {
        this.materiasAsignadas.add(materia);
    }
    public String toString(){
        return "Profesor: " + getNombre() + " " + getApellido() + ", Edad: " + getEdad() + ", Documento: " + getDocumento() + ", Especialidad: " + especialidad + ", Años de Experiencia: " + añosExperencia + ", Materias Asignadas: " + materiasAsignadas;
    }
        @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Profesor profesor = (Profesor) obj;
        return getDocumento().equals(profesor.getDocumento());
    }

    @Override
    public int hashCode() {
        return getDocumento().hashCode();
    }

    @Override
    public String obtenerRol(){
        return "Profesor";
    } 

    @Override
    public String obtenerInformacionCompleta(){
        String materiasAsignadas = String.join(", ", this.materiasAsignadas);

        return "Rol: " + obtenerRol() + ", Nombre: " + getNombre() + " " + getApellido() + ", Edad: " + getEdad() + ", Documento: " + getDocumento() + ", Especialidad: " + getEspecialidad() + ", Años de Experiencia: " + getAñosExperiencia() + ", Materias Asignadas: " + materiasAsignadas;
    }
}


