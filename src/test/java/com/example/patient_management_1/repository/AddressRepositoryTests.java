package com.example.patient_management_1.repository;

import com.example.patient_management_1.entity.Address;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import java.util.Optional;

@DataJpaTest
@ActiveProfiles("test")
@DisplayName("Testing Repository Layer for Address")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AddressRepositoryTests {

    @Autowired
    AddressRepository addressRepository;

    Address savedAddress = new Address();

    Long id = null;

    @BeforeEach
    void setup(){
        Address addressToCreate = new Address();
        addressToCreate.setCity("New City");
        addressToCreate.setState("New State");
        addressToCreate.setStreet("New Street");
        addressToCreate.setZipCode("12345");
        savedAddress = addressRepository.save(addressToCreate);
        id = savedAddress.getId();
    }

    @AfterEach
    void dsetup(){
        addressRepository.deleteAll();
    }


    @Test
    @Order(1)
    @DisplayName("Testing createAddress() method")
    void shouldTestCreateAddress() {
        // Creating a dummy Address
        Address addressToCreate = new Address();
        addressToCreate.setCity("City");
        addressToCreate.setState("State");
        addressToCreate.setStreet("Street");
        addressToCreate.setZipCode("15008");
        Address savedAddress = addressRepository.save(addressToCreate);
        Assertions.assertThat(savedAddress).usingRecursiveComparison()
        .ignoringFields("id").isEqualTo(addressToCreate);
    }

    @Test
    @Order(2)
    @DisplayName("Testing getAddress() method")
    void shouldTestGetAddress() {
        Optional<Address> getAddress = addressRepository.findById(id);
        Assertions.assertThat(getAddress.get()).
                usingRecursiveComparison().isEqualTo(savedAddress);
    }


    @Test
    @Order(3)
    @DisplayName("Testing updateAddress() method")
    void shouldTestUpdateAddress() {
        // Creating a dummy Address
        Address addressToUpdate = new Address();
        addressToUpdate.setId(id);
        addressToUpdate.setCity("Updated City");
        addressToUpdate.setState("Updated State");
        addressToUpdate.setStreet("Updated Street");
        addressToUpdate.setZipCode("54321");
        Address updatedAddress = addressRepository.save(addressToUpdate);
        Assertions.assertThat(updatedAddress).
        usingRecursiveComparison().isEqualTo(updatedAddress);
    }

    @Test
    @Order(4)
    @DisplayName("Testing deleteAddress() method")
    void shouldTestDeleteAddress() {
        // deleting address
        addressRepository.deleteById(id);
        Optional<Address> listAddress = addressRepository.findById(id);
        Assertions.assertThat(listAddress).isEmpty();
    }




}
