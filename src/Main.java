//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import controller.SistemaCitasController;
import java.util.Arrays;
import java.util.List;
import model.Medico;
import model.Paciente;
import model.SistemaCitas;
import vista.ConsolaView;

public class Main {
    public static void main(String[] args) {
        SistemaCitas sistema = new SistemaCitas();
        SistemaCitasController controller = new SistemaCitasController(sistema);
        List<Paciente> pacientes = Arrays.asList(new Paciente(1, "Ana Pérez", "555-1234", "ana@mail.com"), new Paciente(2, "Luis Gómez", "555-5678", "luis@mail.com"));
        List<Medico> medicos = Arrays.asList(new Medico(1, "Dr. Ramírez", "Cardiología"), new Medico(2, "Dra. López", "Pediatría"));
        ConsolaView view = new ConsolaView(controller, pacientes, medicos);
        view.mostrarMenu();
    }
}

