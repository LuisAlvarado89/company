package readers;

import App.CompanyApp;
import lombok.AllArgsConstructor;
import lombok.Data;
import model.Department;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class CompanyAppMain {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var workerReader = new WorkerReader(scanner);
        var departmentReader = new DepartmentReader(scanner, workerReader);
        var companyReader = new CompanyReader(scanner, departmentReader);
        var companyApp = new CompanyApp(scanner, companyReader);
        companyApp.run();

    }
}
