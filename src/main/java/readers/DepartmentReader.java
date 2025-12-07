package readers;

import lombok.AllArgsConstructor;
import lombok.Data;
import model.Department;
import model.Worker;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class DepartmentReader {
    private final Scanner scanner;
    private final WorkerReader workerReader;

    public Department read() {
        System.out.println("Datos del Apartamento");
        System.out.println("Nombre");
        String name = scanner.nextLine();
        System.out.println("Presupuesto");
        double budget = scanner.nextDouble();
        scanner.nextLine();
        Worker[] workers = getWorkers();
        return new Department(name, budget, workers);
    }

    private Worker[] getWorkers() {
        int numWorker;
        do {
            System.out.println("Número de Empleados");
            numWorker = scanner.nextInt();
            scanner.nextLine();
        } while (numWorker <= 0);
        Worker[] workers = new Worker[numWorker];
        for (int i = 0; i < numWorker; i++) {
            workers[i] = workerReader.read();

        }
        return workers;
    }
}
