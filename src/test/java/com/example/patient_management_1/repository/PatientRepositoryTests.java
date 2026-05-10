package com.example.patient_management_1.repository;

import com.example.patient_management_1.entity.Address;
import com.example.patient_management_1.entity.Doctor;
import com.example.patient_management_1.entity.Patient;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import java.util.Optional;

@DataJpaTest
@ActiveProfiles("test")
@DisplayName("Testing Repository Layer for Patient")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PatientRepositoryTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private AddressRepository addressRepository;

    private Patient savedPatient;

    @BeforeEach
    void setup() {
        Address address = new Address();
        address.setStreet("123 Main St");
        address.setCity("New City");
        address.setState("State");
        address.setZipCode("12345");
        Address savedAddress = addressRepository.save(address);

        Doctor doctor = new Doctor();
        doctor.setName("Dr. Smith");
        doctor.setSpecialty("Cardiology");
        Doctor savedDoctor = doctorRepository.save(doctor);

        Patient patientToCreate = new Patient();
        patientToCreate.setName("John Doe");
        patientToCreate.setAddress(savedAddress);
        patientToCreate.setDoctor(savedDoctor);
        savedPatient = patientRepository.save(patientToCreate);
    }

    @AfterEach
    void cleanup() {
        patientRepository.deleteAll();
    }

    @Test
    @Order(1)
    @DisplayName("Testing createPatient() method")
    void shouldTestCreatePatient() {
        Patient newPatient = new Patient();
        newPatient.setName("Jane Doe");

        Address address = new Address();
        address.setStreet("456 Elm St");
        address.setCity("Another City");
        address.setState("Another State");
        address.setZipCode("54321");
        Address savedNewAddress = addressRepository.save(address);

        Doctor doctor = new Doctor();
        doctor.setName("Dr. Brown");
        doctor.setSpecialty("Pediatrics");
        Doctor savedNewDoctor = doctorRepository.save(doctor);

        newPatient.setAddress(savedNewAddress);
        newPatient.setDoctor(savedNewDoctor);

        Patient savedNewPatient = patientRepository.save(newPatient);

        Assertions.assertThat(savedNewPatient)
                .usingRecursiveComparison()
                .ignoringFields("id")
                .isEqualTo(newPatient);
    }

    @Test
    @Order(2)
    @DisplayName("Testing getPatient() method")
    void shouldTestGetPatient() {
        Optional<Patient> retrievedPatient = patientRepository.findById(savedPatient.getId());
        Assertions.assertThat(retrievedPatient)
                .isPresent()
                .get()
                .usingRecursiveComparison()
                .isEqualTo(savedPatient);
    }

    @Test
    @Order(3)
    @DisplayName("Testing updatePatient() method")
    void shouldTestUpdatePatient() {
        savedPatient.setName("Updated Name");
        Patient updatedPatient = patientRepository.save(savedPatient);
        Assertions.assertThat(updatedPatient)
                .usingRecursiveComparison()
                .isEqualTo(savedPatient);
    }

    @Test
    @Order(4)
    @DisplayName("Testing deletePatient() method")
    void shouldTestDeletePatient() {
        patientRepository.deleteById(savedPatient.getId());
        Optional<Patient> deletedPatient = patientRepository.findById(savedPatient.getId());
        Assertions.assertThat(deletedPatient).isEmpty();
    }
}
