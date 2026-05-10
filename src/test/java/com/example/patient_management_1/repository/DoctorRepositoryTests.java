package com.example.patient_management_1.repository;

import com.example.patient_management_1.entity.Doctor;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import java.util.Optional;

@DataJpaTest
@ActiveProfiles("test")
@DisplayName("Testing Repository Layer for Doctor")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DoctorRepositoryTests {

    @Autowired
    private DoctorRepository doctorRepository;

    private Doctor savedDoctor;

    @BeforeEach
    void setup(){
        Doctor doctorToCreate = new Doctor();
        doctorToCreate.setName("Dr. John");
        doctorToCreate.setSpecialty("Pediatrics");
        savedDoctor = doctorRepository.save(doctorToCreate);
    }

    @AfterEach
    void cleanup() {
        doctorRepository.deleteAll();
    }

    @Test
    @Order(1)
    @DisplayName("Testing createDoctor() method")
    void shouldTestCreateDoctor() {
        Doctor newDoctor = new Doctor();
        newDoctor.setName("Dr. Jane");
        newDoctor.setSpecialty("Cardiology");
        Doctor savedNewDoctor = doctorRepository.save(newDoctor);
        Assertions.assertThat(savedNewDoctor)
        .usingRecursiveComparison().ignoringFields("id")
        .isEqualTo(newDoctor);
    }

    @Test
    @Order(2)
    @DisplayName("Testing getDoctor() method")
    void shouldTestGetDoctor() {
        Optional<Doctor> retrievedDoctor = doctorRepository.findById(savedDoctor.getId());
        Assertions.assertThat(retrievedDoctor).isPresent()
        .get().usingRecursiveComparison().isEqualTo(savedDoctor);
    }

    @Test
    @Order(3)
    @DisplayName("Testing updateDoctor() method")
    void shouldTestUpdateDoctor() {
        savedDoctor.setSpecialty("Neurology");
        Doctor updatedDoctor = doctorRepository.save(savedDoctor);
        Assertions.assertThat(updatedDoctor).usingRecursiveComparison()
        .isEqualTo(savedDoctor);
    }

    @Test
    @Order(4)
    @DisplayName("Testing deleteDoctor() method")
    void shouldTestDeleteDoctor() {
        doctorRepository.deleteById(savedDoctor.getId());
        Optional<Doctor> deletedDoctor = doctorRepository.findById(savedDoctor.getId());
        Assertions.assertThat(deletedDoctor).isEmpty();
    }
}
