package model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Worker {
    private String nif;
    private String name;
    private String surname;
    private String workstation;

    public void showInfo() {
        System.out.println("Nombre: " + name);
        System.out.println("Apellido: " + surname);
        System.out.println("Puesto: " + workstation);
        System.out.println("NIF: " + nif);
    }
}
