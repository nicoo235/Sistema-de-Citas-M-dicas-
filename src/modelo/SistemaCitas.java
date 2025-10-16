
package model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class SistemaCitas {
    private List<Cita> citas = new ArrayList();

    public boolean buscarDisponibilidad(Medico medico, LocalDate fecha, LocalTime hora) {
        return this.citas.stream().noneMatch((c) -> c.getMedico().equals(medico) && c.getFecha().equals(fecha) && c.getHora().equals(hora) && !c.getEstado().equals("Cancelada"));
    }

    public Cita registrarCita(Paciente paciente, Medico medico, LocalDate fecha, LocalTime hora) {
        if (fecha.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("No se permiten fechas pasadas.");
        } else if (!this.buscarDisponibilidad(medico, fecha, hora)) {
            throw new IllegalArgumentException("El médico no está disponible en esa fecha y hora.");
        } else {
            Cita cita = new Cita(paciente, medico, fecha, hora);
            this.citas.add(cita);
            medico.agregarCita(cita);
            return cita;
        }
    }

    public List<Cita> obtenerCitasPorPaciente(Paciente paciente) {
        List<Cita> result = new ArrayList();

        for(Cita c : this.citas) {
            if (c.getPaciente().equals(paciente)) {
                result.add(c);
            }
        }

        return result;
    }

    public List<Cita> getCitas() {
        return this.citas;
    }
}