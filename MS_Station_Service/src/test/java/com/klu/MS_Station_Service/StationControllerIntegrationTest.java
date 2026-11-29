
package com.klu.MS_Station_Service;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class StationControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testCreateStation() throws Exception {
        String stationJson = """
            {
                "name": "EV Station A",
                "location": "Vijayawada",
                "totalSlots": 10,
                "availableSlots": 7,
                "status": "Available"
            }
            """;

        mockMvc.perform(post("/stations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(stationJson))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllStations() throws Exception {
        mockMvc.perform(get("/stations"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetStationById() throws Exception {
        String stationJson = """
            {
                "name": "Station B",
                "location": "Guntur",
                "totalSlots": 8,
                "availableSlots": 5,
                "status": "Available"
            }
            """;

        String response = mockMvc.perform(post("/stations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(stationJson))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = com.fasterxml.jackson.databind.json.JsonMapper
                .builder().build()
                .readTree(response).get("id").asLong();

        mockMvc.perform(get("/stations/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Station B"));
    }

    @Test
    void testUpdateStation() throws Exception {
        String stationJson = """
            {
                "name": "Station C",
                "location": "Hyderabad",
                "totalSlots": 10,
                "availableSlots": 6,
                "status": "Available"
            }
            """;

        String response = mockMvc.perform(post("/stations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(stationJson))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = com.fasterxml.jackson.databind.json.JsonMapper
                .builder().build()
                .readTree(response).get("id").asLong();

        String updatedJson = """
            {
                "name": "Station C Updated",
                "location": "Bangalore",
                "totalSlots": 15,
                "availableSlots": 12,
                "status": "Busy"
            }
            """;

        mockMvc.perform(put("/stations/" + id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(updatedJson))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteStation() throws Exception {
        String stationJson = """
            {
                "name": "Station D",
                "location": "Chennai",
                "totalSlots": 6,
                "availableSlots": 3,
                "status": "Available"
            }
            """;

        String response = mockMvc.perform(post("/stations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(stationJson))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = com.fasterxml.jackson.databind.json.JsonMapper
                .builder().build()
                .readTree(response).get("id").asLong();

        mockMvc.perform(delete("/stations/" + id))
                .andExpect(status().isOk());
    }

    @Test
    void testGetInvalidStation() throws Exception {
        mockMvc.perform(get("/stations/99999"))
                .andExpect(status().isNotFound());
    }
}
