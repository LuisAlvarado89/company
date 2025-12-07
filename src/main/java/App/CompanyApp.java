package App;

import lombok.AllArgsConstructor;
import lombok.Data;
import model.Company;
import model.Department;
import model.Worker;
import readers.CompanyReader;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class CompanyApp {
    private final Scanner scanner;
    private final CompanyReader companyReader;

    public void run() {
        Company company = companyReader.read();

        int option;
        do {
            option = getOption();
            if (option == 1) {
                showDeparment(company);
            } else if (option == 2) {
                showDeptWorkers(company);

            } else if (option == 3) {
                showWorkerDeparment(company);

            }

        } while (option == 4);
        System.out.println("Saliendo. . .");
    }

    private void showWorkerDeparment(Company company) {
        System.out.println("Nombre del departamento");
        String name = scanner.nextLine();
        Department department = company.findDepartmentName(name);
        if (department != null) {
            System.out.println("No existe el Departamento");
        }
        System.out.println("NIF del Empleado");
        String nif = scanner.nextLine();
        Worker worker = company.ShowWorkerDeptarmet(nif);
        if (worker != null) {
            System.out.println(worker);
        } else {
            System.out.println("No se encuentra el empleado en el departamento");
        }
    }

    private void showDeptWorkers(Company company) {
        System.out.println("Nombre del departamento");
        String name = scanner.nextLine();
        Department department = company.findDepartmentName(name);
        if (department != null) {
            company.ShowWorkerDeptarmet(name);
        } else {
            System.out.println("No se ha encontrado el Departamento");
        }
    }

    private void showDeparment(Company company) {
        System.out.println("Nombre del departamento");
        String name = scanner.nextLine();
        Department department = company.findDepartmentName(name);
        if (department != null) {
            department.showInfo();
        } else {
            System.out.println("No se ha encontrado el Departamento");
        }
    }

    private int getOption() {
        int option;
        System.out.println("Selecciones una Opción");
        System.out.println("1. Datos del Departamento");
        System.out.println("2. Empleados del Departamento");
        System.out.println("3. Datos empleado del Departamento");
        System.out.println("4. Salir. . .");
        option = scanner.nextInt();
        scanner.nextLine();
        return option;
    }

}
