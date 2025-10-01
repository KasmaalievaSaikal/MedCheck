package dao.impl;

import dao.DepartmentDao;
import dao.GenericDao;
import database.Database;
import models.Department;
import models.Doctor;
import models.Hospital;

import java.util.ArrayList;
import java.util.List;

public class DepartmentDaoImpl implements DepartmentDao, GenericDao<Department> {

    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        try {
            if (id == null || id <= 0) {
                throw new RuntimeException("Id null je ters san bolo albait!");
            }
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId() == id) {
                    return hospital.getDepartments();
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public Department findDepartmentByName(String name) {
        try {
            if (name == null || name.isEmpty()) {
                throw new RuntimeException("Name can not be null or empty!");
            }
            for (Hospital hospital : Database.hospitals) {
                for (Department department : hospital.getDepartments()) {
                    if (department.getDepartmentName().equalsIgnoreCase(name)) {
                        return department;
                    }
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String add(Long hospitalId, Department department) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId() == hospitalId) {
                hospital.getDepartments().add(department);
                return "Success";
            }
        }
        return null;
    }

    @Override
    public void removeById(Long id) {
        for (Hospital hospital : Database.hospitals) {
            List<Doctor> doctors = hospital.getDoctors();
            for (int i = 0; i < doctors.size(); i++) {
                if (doctors.get(i).getId().equals(id)) {
                    doctors.remove(i);
                    System.out.println("Success");
                    return;
                }
            }
        }
    }

    @Override
    public String updateById(Long id, Department department) {
        for (Hospital hospital : Database.hospitals) {
            for (Department department1 : hospital.getDepartments()) {
                if (department1.getId() == id) {
                    department1.setDepartmentName(department.getDepartmentName());
                }
            }
        }
        return null;
    }
}
