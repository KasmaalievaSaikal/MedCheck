package dao.impl;

import dao.HospitalDao;
import database.Database;
import models.Hospital;
import models.Patient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HospitalDaoImpl implements HospitalDao {

    @Override
    public String addHospital(Hospital hospital) {
        Database.hospitals.add(hospital);
        return "Success";
    }

    @Override
    public Hospital findHospitalById(Long id) {
        try {
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId() == id) {
                    return hospital;
                } else {
                    throw new RuntimeException("Not found hospitalId: " + id);
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Hospital> getAllHospital() {
        return Database.hospitals;
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        try {
            if (id == null || id <= 0) {
                throw new RuntimeException("Id null je ters san bolo albait!");
            }
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId() == id) {
                    return hospital.getPatients();
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String deleteHospitalById(Long id) {
        Database.hospitals.removeIf(hospital -> hospital.getId() == id);
        return "Success";
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        Map<String, Hospital> result = new HashMap<>();
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getAddress().equalsIgnoreCase(address)) {
                result.put(hospital.getHospitalName(), hospital);
            }
        }
        return result;
    }
}


