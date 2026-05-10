package com.example.patient_management_1.service;

import com.example.patient_management_1.entity.Doctor;
import com.example.patient_management_1.repository.DoctorRepository;
import com.example.patient_management_1.service.DoctorService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import java.util.Optional;

@SpringBootTest
@DisplayName("Testing Service Layer for Doctor")
public class DoctorServiceTests {
    @MockBean
    DoctorRepository doctorRepository;
    @Autowired
    DoctorService doctorService;

    @Test
    @DisplayName("Testing getDoctor() method")
    void shouldTestGetDoctor() {
        // Doctor id for searching Doctor
        Long doctorId = 1L;
        // Creating a dummy Doctor
        Doctor expectedDoctor = new Doctor();
        expectedDoctor.setId(1L);
        expectedDoctor.setName("Dr. Smith");
        expectedDoctor.setSpecialty("Cardiology");
        // Mocking DoctorRepository as we only want to test the service layer.
        Mockito.when(doctorRepository.findById(doctorId)).thenReturn(Optional.of(expectedDoctor));
        // Service getDoctor() method call
        Doctor result = doctorService.getDoctor(1L);
        // Doing Assertions
        Assertions.assertEquals(expectedDoctor, result);
        Assertions.assertEquals(expectedDoctor.getName(), result.getName());
    }

    @Test
    @DisplayName("Testing createDoctor() method")
    void shouldTestCreateDoctor() {
        // Creating a dummy Doctor
        Doctor doctorToCreate = new Doctor();
        doctorToCreate.setName("New Doctor");
        doctorToCreate.setSpecialty("New Specialty");
        // Mocking DoctorRepository as we only want to test the service layer.
        Mockito.when(doctorRepository.save(doctorToCreate)).thenReturn(doctorToCreate);
        // Service createDoctor() method call
        Doctor createdDoctor = doctorService.createDoctor(doctorToCreate);
        // Doing Assertions
        Assertions.assertNotNull(createdDoctor);
        Assertions.assertEquals(doctorToCreate.getName(), createdDoctor.getName());
        Assertions.assertEquals(doctorToCreate.getSpecialty(), createdDoctor.getSpecialty());
    }

    @Test
    @DisplayName("Testing updateDoctor() method")
    void shouldTestUpdateDoctor() {
        Doctor doctorToUpdate = new Doctor();
        doctorToUpdate.setId(1L);
        doctorToUpdate.setName("Updated Doctor");
        doctorToUpdate.setSpecialty("Updated Specialty");

        Mockito.when(doctorRepository.save(doctorToUpdate)).thenReturn(doctorToUpdate);

        Doctor updatedDoctor = doctorService.updateDoctor(doctorToUpdate);

        Assertions.assertNotNull(updatedDoctor);
        Assertions.assertEquals(doctorToUpdate.getName(), updatedDoctor.getName());
        Assertions.assertEquals(doctorToUpdate.getSpecialty(), updatedDoctor.getSpecialty());
    }

    @Test
    @DisplayName("Testing deleteDoctor() method")
    void shouldTestDeleteDoctor() {
        Long doctorIdToDelete = 1L;
        Mockito.doNothing().when(doctorRepository).deleteById(doctorIdToDelete);
        Mockito.when(doctorRepository.existsById(doctorIdToDelete)).thenReturn(true);
        boolean status = doctorService.deleteDoctor(doctorIdToDelete);
        Assertions.assertTrue(status);
    }
}
