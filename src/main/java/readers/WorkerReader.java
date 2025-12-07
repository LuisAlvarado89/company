package readers;

import lombok.AllArgsConstructor;
import lombok.Data;
import model.Worker;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class WorkerReader {
    private final Scanner scanner;

    public Worker read() {
        System.out.println("Empleado");
        System.out.println("NIF");
        String nif = scanner.nextLine();
        System.out.println("Nombre");
        String name = scanner.nextLine();
        System.out.println("Apellidos");
        String surname = scanner.nextLine();
        System.out.println("Puesto");
        String workstation = scanner.nextLine();

        return new Worker(nif, name, surname, workstation);
    }
}
