package dao.impl;

import dao.DoctorDao;
import dao.GenericDao;
import database.Database;
import models.Department;
import models.Doctor;
import models.Hospital;

import java.util.List;

public class DoctorDaoImpl implements DoctorDao, GenericDao<Doctor> {
    @Override
    public Doctor findDoctorById(Long id) {
        try {
            for (Hospital hospital : Database.hospitals) {
                for (Doctor doctor : hospital.getDoctors()) {
                    if (doctor.getId() == id) {
                        return doctor;
                    } else {
                        throw new RuntimeException("Not found doctorId: " + id);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        for (Hospital hospital : Database.hospitals) {
            for (Department department : hospital.getDepartments()) {
                if (department.getId() == departmentId) {
                    for (Doctor doctor : hospital.getDoctors()) {
                        if (doctorsId.contains(doctor.getId())) {
                            department.getDoctors().add(doctor);
                        }
                    }
                }
            }
        }
        return "Succes";
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        try {
            if (id == null || id <= 0) {
                throw new RuntimeException("Id null je ters san bolo albait!");
            }
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId() == id) {
                    return hospital.getDoctors();
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        for (Hospital hospital : Database.hospitals) {
            for (Department department : hospital.getDepartments()) {
                if (department.getId() == id) {
                    return department.getDoctors();
                }
            }

        }
        return null;
    }

    @Override
    public String add(Long hospitalId, Doctor doctor) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId() == hospitalId) {
                hospital.getDoctors().add(doctor);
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
    public String updateById(Long id, Doctor doctor) {
        for (Hospital hospital : Database.hospitals) {
            for (Doctor doctor1 : hospital.getDoctors()) {
                if (doctor1.getId() == id) {
                    doctor1.setFirstName(doctor.getFirstName());
                    doctor1.setLastName(doctor.getLastName());
                }
            }
        }
        return null;
    }
}