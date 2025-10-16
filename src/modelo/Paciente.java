
package model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Paciente {
    private final int idPaciente;
    private String nombre;
    private String telefono;
    private String email;
    private List<Cita> citas = new ArrayList();

    public Paciente(int idPaciente, String nombre, String telefono, String email) {
        this.idPaciente = idPaciente;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    public int getIdPaciente() {
        return this.idPaciente;
    }

    public String getNombre() {
        return this.nombre;
    }

    public Cita reservarCita(LocalDate fecha, LocalTime hora, Medico medico, SistemaCitas sistema) {
        Cita cita = sistema.registrarCita(this, medico, fecha, hora);
        this.citas.add(cita);
        return cita;
    }

    public List<Cita> consultarCitas() {
        return this.citas;
    }

    public void cancelarCita(Cita cita) {
        cita.cancelar();
    }

    public void reprogramarCita(Cita cita, LocalDate nuevaFecha, LocalTime nuevaHora) {
        cita.reprogramar(nuevaFecha, nuevaHora);
    }

    public String toString() {
        return String.format("%d - %s (%s)", this.idPaciente, this.nombre, this.email);
    }
}