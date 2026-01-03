package Springboot.HospitalManagement;

import Springboot.HospitalManagement.dto.BloodGroupCountResponseEntity;
import Springboot.HospitalManagement.entity.Patient;
import Springboot.HospitalManagement.entity.type.BloodGroupType;
import Springboot.HospitalManagement.repository.PatientRepository;
import Springboot.HospitalManagement.service.PatientService;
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

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){
        List<Patient> patientList = patientRepository.findAllPatientWithAppointment();
        System.out.println(patientList);


    }

    @Test
    public void testTransactionMethods() {
       //Patient patient = patientService.getPatientById(1L);


       // Patient patient = patientRepository.findByName("Rohan");

        // List<Patient> patientList = patientRepository.findByBirthDateOrEmail(LocalDate.of(2025, 01, 29), "zoya.ms799@gmail.com");

        //List<Patient> patientList = patientRepository.findByNameContainingOrderByIdDesc("ro");

       // List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);

       // List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(2000, 05, 15));

//        List<Patient> patientList = patientRepository.findAllPatients();
//        for(Patient patient: patientList) {
//            System.out.println(patient);
//        }
//
//        List<Object[]> bloodGroupList = patientRepository.countEachBloodGroupType();
//        for(Object[] objects: bloodGroupList){
//            System.out.println(objects[0] +" "+ objects[1]);
//        }

//        int rowsUpdated = patientRepository.updateNameWithId("zooya", 3L);
//        System.out.println(rowsUpdated);

//        List<BloodGroupCountResponseEntity> bloodGroupList = patientRepository.countEachBloodGroupType();
//        for(BloodGroupCountResponseEntity bloodGroupCountResponseEntity: bloodGroupList){
//            System.out.println(bloodGroupCountResponseEntity);
//        }

        Page<Patient> patientList = patientRepository.findAllPatients(PageRequest.of(1, 2, Sort.by("name")));
        for(Patient patient: patientList) {
            System.out.println(patient);
        }

    }

}
