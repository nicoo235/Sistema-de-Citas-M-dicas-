package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Cita {
    private static int contador = 1;
    private final int idCita;
    private LocalDate fecha;
    private LocalTime hora;
    private String estado;
    private final Paciente paciente;
    private final Medico medico;

    public Cita(Paciente paciente, Medico medico, LocalDate fecha, LocalTime hora) {
        this.idCita = contador++;
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = "Programada";
    }

    public int getIdCita() {
        return this.idCita;
    }

    public LocalDate getFecha() {
        return this.fecha;
    }

    public LocalTime getHora() {
        return this.hora;
    }

    public String getEstado() {
        return this.estado;
    }

    public Paciente getPaciente() {
        return this.paciente;
    }

    public Medico getMedico() {
        return this.medico;
    }

    public void confirmar() {
        this.estado = "Confirmada";
    }

    public void cancelar() {
        this.estado = "Cancelada";
    }

    public void reprogramar(LocalDate nuevaFecha, LocalTime nuevaHora) {
        this.fecha = nuevaFecha;
        this.hora = nuevaHora;
        this.estado = "Reprogramada";
    }

    public String toString() {
        return String.format("Cita #%d | %s con Dr. %s (%s) el %s a las %s | Estado: %s", this.idCita, this.paciente.getNombre(), this.medico.getNombre(), this.medico.getEspecialidad(), this.fecha, this.hora, this.estado);
    }
}
