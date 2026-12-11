package com.example.springDataJpa;

import com.example.springDataJpa.dto.BloodGroupCountResponseEntity;
import com.example.springDataJpa.entity.Patient;
import com.example.springDataJpa.entity.type.BloodGroup;
import com.example.springDataJpa.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

//    @Test
//    public void testPatientRepository(){
//        List<Patient> patientList = patientRepository.findAll();
//        System.out.println(patientList);
//    }
//
//    @Test
//    public void testTransactionMethods(){
//
//        List<Patient> malePatient = patientRepository.findByGender("MALE");
//
//        for(Patient male : malePatient){
//            System.out.println(male);
//        }
//
//        List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroup.O_POSITIVE);
//
//        for(Patient oPositive : patientList){
//            System.out.println(oPositive);
//        }
//
////        List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(1995, 1, 26));
//
//        for(Patient oPositive : patientList){
//            System.out.println(oPositive);
//        }
//
////        List<Object[]> bloodGroupList = patientRepository.countEachBloodGroupType();
////        for(Object[] object : bloodGroupList){
////            System.out.println(object[0] +" "+ object[1]);
////        }
//
//        Page<Patient> patientOnPage = patientRepository.findAllPatients(PageRequest.of(0, 2, Sort.by("name")));
//        for(Patient patient: patientOnPage){
//            System.out.println(patient);
//        }
//
//        int rowsUpdated = patientRepository.updateNameWithId("Mazhar", 1L);
//        System.out.print(rowsUpdated);
//
//        List<BloodGroupCountResponseEntity> bloodGroupList = patientRepository.countEachBloodGroup();
//        for(BloodGroupCountResponseEntity bloodGroupCountResponse: bloodGroupList) {
//            System.out.println(bloodGroupCountResponse);
//        }
//    }
}
