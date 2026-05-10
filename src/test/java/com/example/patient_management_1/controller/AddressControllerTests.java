package com.example.patient_management_1.controller;

import com.example.patient_management_1.entity.Address;
import com.example.patient_management_1.service.AddressService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@WebMvcTest(controllers = AddressController.class)
@DisplayName("Testing Controller Layer for Address")
public class AddressControllerTests {
   @MockBean
   private AddressService addressService;
   @Autowired
   MockMvc mockMvc;
   @Autowired
   ObjectMapper objectMapper;

   @Test
   void shouldTestGetAddress() throws Exception {
      Address expectedAddress = new Address();
      expectedAddress.setId(1L);
      expectedAddress.setCity("Qula");
      expectedAddress.setState("Sansui");
      expectedAddress.setStreet("Tuss");
      expectedAddress.setZipCode("21980");

      Mockito.when(addressService.getAddress(1L)).thenReturn(expectedAddress);

      mockMvc.perform(MockMvcRequestBuilders.get("/addresses/1"))
              .andExpect(MockMvcResultMatchers.status().isOk());
   }

   @Test
   void shouldTestCreateAddress() throws Exception {
      Address addressToCreate = new Address();
      addressToCreate.setCity("New City");
      addressToCreate.setState("New State");
      addressToCreate.setStreet("New Street");
      addressToCreate.setZipCode("12345");

      Mockito.when(addressService.createAddress(addressToCreate)).thenReturn(addressToCreate);

      String request = objectMapper.writeValueAsString(addressToCreate);

      mockMvc.perform(MockMvcRequestBuilders.post("/addresses/")
            .contentType("application/json").content(request))
              .andExpect(MockMvcResultMatchers.status().isOk());
   }

   @Test
   void shouldTestUpdateAddress() throws Exception {
      Address addressToUpdate = new Address();
      addressToUpdate.setId(1L);
      addressToUpdate.setCity("Updated City");
      addressToUpdate.setState("Updated State");
      addressToUpdate.setStreet("Updated Street");
      addressToUpdate.setZipCode("54321");

      Mockito.when(addressService.updateAddress(addressToUpdate)).thenReturn(addressToUpdate);

      String request = objectMapper.writeValueAsString(addressToUpdate);

      mockMvc.perform(MockMvcRequestBuilders.put("/addresses/")
                      .contentType("application/json").content(request))
              .andExpect(MockMvcResultMatchers.status().isOk());
   }

   @Test
   void shouldTestDeleteAddress() throws Exception {
      Mockito.when(addressService.deleteAddress(1L)).thenReturn(true);
      mockMvc.perform(MockMvcRequestBuilders.delete("/addresses/1"))
              .andExpect(MockMvcResultMatchers.status().isOk());
   }


}
