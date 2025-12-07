package model;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class Company {
    private String name;
    private String cif;
    private Department[] departments;

    public Department findDepartmentName(String name) {
        for (Department department : departments) {
            if (department.getName().equals(name)) {
                return department;
            }
        }
        return null;
    }

    public Worker ShowWorkerDeptarmet(String name) {
        Department department = findDepartmentName(name);
        if (department != null) {
            Worker[] worker = department.getWorkers();
            for (Worker worker1 : worker) {
                worker1.showInfo();
            }
        }
        return null;
    }
}
