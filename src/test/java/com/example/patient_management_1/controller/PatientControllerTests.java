package com.example.patient_management_1.controller;

import com.example.patient_management_1.entity.Patient;
import com.example.patient_management_1.service.PatientService;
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

@WebMvcTest(controllers = PatientController.class)
@DisplayName("Testing Controller Layer for Patient")
public class PatientControllerTests {

    @MockBean
    private PatientService patientService;

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void shouldTestGetPatient() throws Exception {
        Patient expectedPatient = new Patient();
        expectedPatient.setId(1L);
        expectedPatient.setName("John Doe");

        Mockito.when(patientService.getPatient(1L)).thenReturn(expectedPatient);

        mockMvc.perform(MockMvcRequestBuilders.get("/patients/1"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void shouldTestCreatePatient() throws Exception {
        Patient patientToCreate = new Patient();
        patientToCreate.setName("New Patient");

        Mockito.when(patientService.createPatient(patientToCreate)).thenReturn(patientToCreate);

        String request = objectMapper.writeValueAsString(patientToCreate);

        mockMvc.perform(MockMvcRequestBuilders.post("/patients/")
                        .contentType("application/json").content(request))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void shouldTestUpdatePatient() throws Exception {
        Patient patientToUpdate = new Patient();
        patientToUpdate.setId(1L);
        patientToUpdate.setName("Updated Patient");

        Mockito.when(patientService.updatePatient(patientToUpdate)).thenReturn(patientToUpdate);

        String request = objectMapper.writeValueAsString(patientToUpdate);

        mockMvc.perform(MockMvcRequestBuilders.put("/patients/")
                        .contentType("application/json").content(request))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void shouldTestDeletePatient() throws Exception {
        Mockito.when(patientService.deletePatient(1L)).thenReturn(true);
        mockMvc.perform(MockMvcRequestBuilders.delete("/patients/1"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }
}
