package service;

import models.Department;
import models.Hospital;
import models.Patient;

import java.util.List;
import java.util.Map;

public interface DepartmentService {

    List<Department> getAllDepartmentByHospital(Long id);

    Department findDepartmentByName(String name);

    }
