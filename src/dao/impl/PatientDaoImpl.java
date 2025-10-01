package dao.impl;

import dao.GenericDao;
import dao.PatientDao;
import database.Database;
import models.Doctor;
import models.Hospital;
import models.Patient;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PatientDaoImpl implements PatientDao, GenericDao<Patient> {
    @Override
    public String add(Long hospitalId, Patient patient) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId() == hospitalId) {
                hospital.getPatients().add(patient);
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
    public String updateById(Long id, Patient patient) {
        for (Hospital hospital : Database.hospitals) {
            for (Patient patient1 : hospital.getPatients()) {
                if (patient1.getId() == id) {
                    patient1.setFirstName(patient.getFirstName());
                    patient1.setLastName(patient.getLastName());
                    return "Success";
                }
            }
        }
        return null;
    }

    @Override
    public String addPatientsToHospital(Long id, List<Patient> patients) {
        for (Hospital hospital : Database.hospitals) {
            hospital.getPatients().addAll(patients);
        }
        return "Succes";
    }

    @Override
    public Patient getPatientById(Long id) {
        for (Hospital hospital : Database.hospitals) {
            for (Patient patient : hospital.getPatients()) {
                if (patient.getId() == id) {
                    return patient;
                }
            }

        }
        return null;
    }

    @Override
    public Map<Integer, Patient> getPatientByAge() {
        Map<Integer, Patient> result = new HashMap<>();
        for (Hospital hospital : Database.hospitals) {
            for (Patient patient : hospital.getPatients()) {
                result.put(patient.getAge(), patient);
            }
        }
        return result;
    }

    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {

        Comparator<Patient> patient = null;
        if (ascOrDesc.equalsIgnoreCase("Asc")) {
            patient = Comparator.comparing(Patient::getAge);
        } else if (ascOrDesc.equalsIgnoreCase("Desc")) {
            patient = Comparator.comparing(Patient::getAge).reversed();
        }

        for (Hospital hospital : Database.hospitals) {
            hospital.getPatients().sort(patient);
            return hospital.getPatients();
        }
        return null;
    }
}

