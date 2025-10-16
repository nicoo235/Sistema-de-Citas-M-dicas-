package controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import model.Cita;
import model.Medico;
import model.Paciente;
import model.SistemaCitas;

public class SistemaCitasController {
    private final SistemaCitas sistema;

    public SistemaCitasController(SistemaCitas sistema) {
        this.sistema = sistema;
    }

    public Cita crearCita(Paciente paciente, Medico medico, LocalDate fecha, LocalTime hora) {
        return this.sistema.registrarCita(paciente, medico, fecha, hora);
    }

    public void cancelarCita(Cita cita) {
        cita.cancelar();
    }

    public void reprogramarCita(Cita cita, LocalDate nuevaFecha, LocalTime nuevaHora) {
        cita.reprogramar(nuevaFecha, nuevaHora);
    }

    public List<Cita> listarCitasPorPaciente(Paciente paciente) {
        return this.sistema.obtenerCitasPorPaciente(paciente);
    }

    public List<Cita> listarTodas() {
        return this.sistema.getCitas();
    }
}