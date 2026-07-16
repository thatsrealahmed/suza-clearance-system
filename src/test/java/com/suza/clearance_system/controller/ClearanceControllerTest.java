package com.suza.clearance_system.controller;

import com.suza.clearance_system.entity.ClearanceRequest;
import com.suza.clearance_system.service.ClearanceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ClearanceController.class)
class ClearanceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ClearanceService clearanceService;

    @Test
    void shouldTrackStatusUsingQueryParameterForRegistrationNumbersWithSlashes() throws Exception {
        String registrationNo = "BITAM/11/23/038/TZ";
        ClearanceRequest request = new ClearanceRequest();
        request.setStudentName("Amina Yusuf");
        request.setRegistrationNo(registrationNo);
        request.setProgramme("BITAM");

        when(clearanceService.getRequestByRegNo(registrationNo)).thenReturn(Optional.of(request));

        mockMvc.perform(get("/api/clearance/track")
                        .param("registrationNo", registrationNo))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.registrationNo").value(registrationNo));
    }
}
