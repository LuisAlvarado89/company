package model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class Department {
    private String name;
    private double budget;
    private Worker[] workers;

    public void showInfo() {
        System.out.println("Nombre: " + name);
        System.out.println("Presupuesto: " + budget);
        System.out.println("Emplieado: ");
        for (Worker worker : workers) {
            worker.showInfo();
        }
    }
}
