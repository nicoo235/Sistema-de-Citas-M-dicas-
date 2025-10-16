
package vista;

import controller.SistemaCitasController;
import java.io.PrintStream;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import model.Cita;
import model.Medico;
import model.Paciente;

public class ConsolaView {
    private final SistemaCitasController controller;
    private final List<Paciente> pacientes;
    private final List<Medico> medicos;
    private final Scanner scanner;

    public ConsolaView(SistemaCitasController controller, List<Paciente> pacientes, List<Medico> medicos) {
        this.scanner = new Scanner(System.in);
        this.controller = controller;
        this.pacientes = pacientes;
        this.medicos = medicos;
    }

    public void mostrarMenu() {
        while(true) {
            System.out.println("\n=== Sistema de Citas Médicas ===");
            System.out.println("1. Reservar cita");
            System.out.println("2. Consultar citas por paciente");
            System.out.println("3. Cancelar cita");
            System.out.println("4. Reprogramar cita");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            String op = this.scanner.nextLine();

            try {
                switch (op) {
                    case "1":
                        this.reservarCita();
                        break;
                    case "2":
                        this.consultarCitas();
                        break;
                    case "3":
                        this.cancelarCita();
                        break;
                    case "4":
                        this.reprogramarCita();
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Opción inválida");
                }
            } catch (Exception e) {
                System.out.println("⚠ Error: " + e.getMessage());
            }
        }
    }

    private void reservarCita() {
        Paciente p = this.elegirPaciente();
        Medico m = this.elegirMedico();
        System.out.print("Fecha (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(this.scanner.nextLine());
        System.out.print("Hora (HH:MM): ");
        LocalTime hora = LocalTime.parse(this.scanner.nextLine());
        Cita cita = this.controller.crearCita(p, m, fecha, hora);
        System.out.println("✅ Cita creada: " + String.valueOf(cita));
    }

    private void consultarCitas() {
        Paciente p = this.elegirPaciente();
        List<Cita> citas = this.controller.listarCitasPorPaciente(p);
        if (citas.isEmpty()) {
            System.out.println("No tiene citas registradas.");
        } else {
            PrintStream var10001 = System.out;
            Objects.requireNonNull(var10001);
            citas.forEach(var10001::println);
        }

    }

    private void cancelarCita() {
        System.out.print("ID de cita a cancelar: ");
        int id = Integer.parseInt(this.scanner.nextLine());
        Cita cita = this.buscarCitaPorId(id);
        this.controller.cancelarCita(cita);
        System.out.println("❌ Cita cancelada.");
    }

    private void reprogramarCita() {
        System.out.print("ID de cita a reprogramar: ");
        int id = Integer.parseInt(this.scanner.nextLine());
        Cita cita = this.buscarCitaPorId(id);
        System.out.print("Nueva fecha (AAAA-MM-DD): ");
        LocalDate nuevaFecha = LocalDate.parse(this.scanner.nextLine());
        System.out.print("Nueva hora (HH:MM): ");
        LocalTime nuevaHora = LocalTime.parse(this.scanner.nextLine());
        this.controller.reprogramarCita(cita, nuevaFecha, nuevaHora);
        System.out.println("\ud83d\udd01 Cita reprogramada: " + String.valueOf(cita));
    }

    private Paciente elegirPaciente() {
        System.out.println("Pacientes:");
        this.pacientes.forEach((p) -> {
            PrintStream var10000 = System.out;
            int var10001 = p.getIdPaciente();
            var10000.println(var10001 + ". " + p.getNombre());
        });
        System.out.print("Seleccione ID: ");
        int id = Integer.parseInt(this.scanner.nextLine());
        return (Paciente)this.pacientes.stream().filter((p) -> p.getIdPaciente() == id).findFirst().orElseThrow();
    }

    private Medico elegirMedico() {
        System.out.println("Médicos:");
        this.medicos.forEach((m) -> {
            PrintStream var10000 = System.out;
            int var10001 = m.getIdMedico();
            var10000.println(var10001 + ". " + m.getNombre() + " (" + m.getEspecialidad() + ")");
        });
        System.out.print("Seleccione ID: ");
        int id = Integer.parseInt(this.scanner.nextLine());
        return (Medico)this.medicos.stream().filter((m) -> m.getIdMedico() == id).findFirst().orElseThrow();
    }

    private Cita buscarCitaPorId(int id) {
        return (Cita)this.controller.listarTodas().stream().filter((c) -> c.getIdCita() == id).findFirst().orElseThrow(() -> new IllegalArgumentException("Cita no encontrada."));
    }
}