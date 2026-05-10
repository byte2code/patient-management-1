package com.example.patient_management_1.controller;

import com.example.patient_management_1.entity.Doctor;
import com.example.patient_management_1.service.DoctorService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@WebMvcTest(controllers = DoctorController.class)
@DisplayName("Testing Controller Layer for Doctor")
public class DoctorControllerTests {

    @MockBean
    private DoctorService doctorService;

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void shouldTestGetDoctor() throws Exception {
        Doctor expectedDoctor = new Doctor();
        expectedDoctor.setId(1L);
        expectedDoctor.setName("Dr. Smith");
        expectedDoctor.setSpecialty("Cardiology");

        Mockito.when(doctorService.getDoctor(1L)).thenReturn(expectedDoctor);

        mockMvc.perform(MockMvcRequestBuilders.get("/doctors/1"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void shouldTestCreateDoctor() throws Exception {
        Doctor doctorToCreate = new Doctor();
        doctorToCreate.setName("New Doctor");
        doctorToCreate.setSpecialty("New Specialty");

        Mockito.when(doctorService.createDoctor(doctorToCreate)).thenReturn(doctorToCreate);

        String request = objectMapper.writeValueAsString(doctorToCreate);

        mockMvc.perform(MockMvcRequestBuilders.post("/doctors/")
                        .contentType("application/json").content(request))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void shouldTestUpdateDoctor() throws Exception {
        Doctor doctorToUpdate = new Doctor();
        doctorToUpdate.setId(1L);
        doctorToUpdate.setName("Updated Doctor");
        doctorToUpdate.setSpecialty("Updated Specialty");

        Mockito.when(doctorService.updateDoctor(doctorToUpdate)).thenReturn(doctorToUpdate);

        String request = objectMapper.writeValueAsString(doctorToUpdate);

        mockMvc.perform(MockMvcRequestBuilders.put("/doctors/")
                        .contentType("application/json").content(request))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void shouldTestDeleteDoctor() throws Exception {
        Mockito.when(doctorService.deleteDoctor(1L)).thenReturn(true);
        mockMvc.perform(MockMvcRequestBuilders.delete("/doctors/1"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }
}
