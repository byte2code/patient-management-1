package com.example.patient_management_1.service;

import com.example.patient_management_1.entity.Address;
import com.example.patient_management_1.repository.AddressRepository;
import com.example.patient_management_1.service.AddressService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import java.util.Optional;

@SpringBootTest
@DisplayName("Testing Service Layer for Address")
public class AddressServiceTests {
    @MockBean
    AddressRepository addressRepository;
    @Autowired
    AddressService addressService;

    @Test
    @DisplayName("Testing getAddress() method")
    void shouldTestGetAddress() {
        // Patient id for searching Address
        Long patient_Id = 1L;
        // Creating a dummy Address
        Address expectedAddress = new Address();
        expectedAddress.setId(1L);
        expectedAddress.setCity("Qula");
        expectedAddress.setState("Sansui");
        expectedAddress.setStreet("Tuss");
        expectedAddress.setZipCode("21980");
        // Mocking AddressRepository as we only want to test the service layer.
        Mockito.when(addressRepository.findById(patient_Id)).thenReturn(Optional.of(expectedAddress));
        // Service getAddress() method call
        Address result = addressService.getAddress(1L);
        // Doing Assertions
        Assertions.assertEquals(expectedAddress, result);
        Assertions.assertEquals(expectedAddress.getCity(), result.getCity());
    }

    @Test
    @DisplayName("Testing createAddress() method")
    void shouldTestCreateAddress() {
        // Creating a dummy Address
        Address addressToCreate = new Address();
        addressToCreate.setCity("New City");
        addressToCreate.setState("New State");
        addressToCreate.setStreet("New Street");
        addressToCreate.setZipCode("12345");
        // Mocking AddressRepository as we only want to test the service layer.
        Mockito.when(addressRepository.save(addressToCreate)).thenReturn(addressToCreate);
        // Service createAddress() method call
        Address createdAddress = addressService.createAddress(addressToCreate);
        // Doing Assertions
        Assertions.assertNotNull(createdAddress);
        Assertions.assertEquals(addressToCreate.getState(),createdAddress.getState());
        Assertions.assertEquals(addressToCreate.getCity(), createdAddress.getCity());
    }

    @Test
    @DisplayName("Testing updateAddress() method")
    void shouldTestUpdateAddress() {
        // Creating a dummy Address
        Address addressToUpdate = new Address();
        addressToUpdate.setId(1L);
        addressToUpdate.setCity("Updated City");
        addressToUpdate.setState("Updated State");
        addressToUpdate.setStreet("Updated Street");
        addressToUpdate.setZipCode("54321");
        // Mocking AddressRepository as we only want to test the service layer.
        Mockito.when(addressRepository.save(addressToUpdate)).thenReturn(addressToUpdate);
        // Service updatedAddress() method call
        Address updatedAddress = addressService.updateAddress(addressToUpdate);
        // Doing Assertions
        Assertions.assertNotNull(updatedAddress);
        Assertions.assertEquals(addressToUpdate.getState(),updatedAddress.getState());
        Assertions.assertEquals(addressToUpdate.getCity(), updatedAddress.getCity());
    }

    @Test
    @DisplayName("Testing deleteAddress() method")
    void shouldTestDeleteAddress() {
        // Address id for deleting Address
        Long addressIdToDelete = 1L;
        // Mocking Address Repository
        Mockito.doNothing().when(addressRepository).deleteById(addressIdToDelete);
        Mockito.when(addressRepository.existsById(addressIdToDelete)).thenReturn(true);
        // Service deleteAddress() method call
        boolean status = addressService.deleteAddress(addressIdToDelete);
        Assertions.assertTrue(status);
    }
}
