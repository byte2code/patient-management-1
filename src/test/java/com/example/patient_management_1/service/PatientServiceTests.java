package com.example.patient_management_1.service;

import com.example.patient_management_1.entity.Address;
import com.example.patient_management_1.entity.Doctor;
import com.example.patient_management_1.entity.Patient;
import com.example.patient_management_1.repository.PatientRepository;
import com.example.patient_management_1.service.PatientService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import java.util.Optional;

@SpringBootTest
@DisplayName("Testing Service Layer for Patient")
public class PatientServiceTests {

    @MockBean
    PatientRepository patientRepository;

    @Autowired
    PatientService patientService;

    @Test
    @DisplayName("Testing getPatient() method")
    void shouldTestGetPatient() {
        // Patient id for searching Patient
        Long patientId = 1L;
        // Creating a dummy Patient
        Patient expectedPatient = new Patient();
        expectedPatient.setId(1L);
        expectedPatient.setName("John Doe");

        Address address = new Address();
        address.setId(1L);
        address.setStreet("123 Main St");
        address.setCity("New York");
        address.setState("NY");
        address.setZipCode("10001");

        expectedPatient.setAddress(address);

        Doctor doctor = new Doctor();
        doctor.setId(1L);
        doctor.setName("Dr. Smith");
        doctor.setSpecialty("Cardiology");

        expectedPatient.setDoctor(doctor);

        // Mocking PatientRepository as we only want to test the service layer.
        Mockito.when(patientRepository.findById(patientId)).thenReturn(Optional.of(expectedPatient));
        Patient result = patientService.getPatient(1L);
        // Doing Assertions
        Assertions.assertEquals(expectedPatient, result);
        Assertions.assertEquals(expectedPatient.getName(), result.getName());
        Assertions.assertEquals(expectedPatient.getAddress(), result.getAddress());
        Assertions.assertEquals(expectedPatient.getDoctor(), result.getDoctor());
    }

    @Test
    @DisplayName("Testing createPatient() method")
    void shouldTestCreatePatient() {
        Patient patientToCreate = new Patient();
        patientToCreate.setName("New Patient");

        Address address = new Address();
        address.setId(1L);
        address.setStreet("456 Oak St");
        address.setCity("Los Angeles");
        address.setState("CA");
        address.setZipCode("90001");

        patientToCreate.setAddress(address);

        Doctor doctor = new Doctor();
        doctor.setId(1L);
        doctor.setName("Dr. Johnson");
        doctor.setSpecialty("Orthopedics");

        patientToCreate.setDoctor(doctor);

        Mockito.when(patientRepository.save(patientToCreate)).thenReturn(patientToCreate);

        Patient createdPatient = patientService.createPatient(patientToCreate);

        Assertions.assertNotNull(createdPatient);
        Assertions.assertEquals(patientToCreate.getName(), createdPatient.getName());
        Assertions.assertEquals(patientToCreate.getAddress(), createdPatient.getAddress());
        Assertions.assertEquals(patientToCreate.getDoctor(), createdPatient.getDoctor());
    }

    @Test
    @DisplayName("Testing updatePatient() method")
    void shouldTestUpdatePatient() {
        Patient patientToUpdate = new Patient();
        patientToUpdate.setId(1L);
        patientToUpdate.setName("Updated Patient");

        Address address = new Address();
        address.setId(1L);
        address.setStreet("789 Pine St");
        address.setCity("San Francisco");
        address.setState("CA");
        address.setZipCode("94102");

        patientToUpdate.setAddress(address);

        Doctor doctor = new Doctor();
        doctor.setId(1L);
        doctor.setName("Dr. Updated");
        doctor.setSpecialty("Dermatology");

        patientToUpdate.setDoctor(doctor);

        Mockito.when(patientRepository.save(patientToUpdate)).thenReturn(patientToUpdate);

        Patient updatedPatient = patientService.updatePatient(patientToUpdate);

        Assertions.assertNotNull(updatedPatient);
        Assertions.assertEquals(patientToUpdate.getName(), updatedPatient.getName());
        Assertions.assertEquals(patientToUpdate.getAddress(), updatedPatient.getAddress());
        Assertions.assertEquals(patientToUpdate.getDoctor(), updatedPatient.getDoctor());
    }

    @Test
    @DisplayName("Testing deletePatient() method")
    void shouldTestDeletePatient() {
        Long patientIdToDelete = 1L;
        Mockito.doNothing().when(patientRepository).deleteById(patientIdToDelete);
        Mockito.when(patientRepository.existsById(patientIdToDelete)).thenReturn(true);
        boolean status = patientService.deletePatient(patientIdToDelete);;
        Assertions.assertTrue(status);

    }
}
