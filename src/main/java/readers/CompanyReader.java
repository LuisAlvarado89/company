package readers;

import lombok.AllArgsConstructor;
import lombok.Data;
import model.Company;
import model.Department;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class CompanyReader {
    private final Scanner scanner;
    private final DepartmentReader departmentReader;

    public Company read() {
        System.out.println("Empresa: ");
        System.out.println("Nombre");
        String name = scanner.nextLine();
        System.out.println("CIF");
        String cif = scanner.nextLine();
        Department[] departments = getDepartment();

        return new Company(name, cif, departments);
    }

    private Department[] getDepartment() {
        int depNumber;
        do {
            System.out.println("Apartamentos");
            depNumber = scanner.nextInt();
            scanner.nextLine();
        } while (depNumber <= 0);
        Department[] departments = new Department[depNumber];
        for (int i = 0; i < depNumber; i++) {
            departments[i] = departmentReader.read();
        }
        return departments;
    }
}
