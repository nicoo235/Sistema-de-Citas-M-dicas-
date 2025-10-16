//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Recepcionista {
    private final int idRecepcionista;
    private String nombre;

    public Recepcionista(int idRecepcionista, String nombre) {
        this.idRecepcionista = idRecepcionista;
        this.nombre = nombre;
    }

    public Cita registrarCita(Paciente paciente, Medico medico, LocalDate fecha, LocalTime hora, SistemaCitas sistema) {
        return sistema.registrarCita(paciente, medico, fecha, hora);
    }

    public void cancelarCita(Cita cita) {
        cita.cancelar();
    }

    public void reprogramarCita(Cita cita, LocalDate nuevaFecha, LocalTime nuevaHora) {
        cita.reprogramar(nuevaFecha, nuevaHora);
    }

    public List<Cita> consultarCitas(SistemaCitas sistema) {
        return sistema.getCitas();
    }

    public String toString() {
        return String.format("Recepcionista #%d - %s", this.idRecepcionista, this.nombre);
    }
}