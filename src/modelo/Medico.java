
package model;

import java.util.ArrayList;
import java.util.List;

public class Medico {
    private final int idMedico;
    private String nombre;
    private String especialidad;
    private List<Cita> citas = new ArrayList();

    public Medico(int idMedico, String nombre, String especialidad) {
        this.idMedico = idMedico;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public int getIdMedico() {
        return this.idMedico;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }

    public List<Cita> consultarCitas() {
        return this.citas;
    }

    public void agregarCita(Cita cita) {
        this.citas.add(cita);
    }

    public String toString() {
        return String.format("%d - Dr. %s (%s)", this.idMedico, this.nombre, this.especialidad);
    }
}