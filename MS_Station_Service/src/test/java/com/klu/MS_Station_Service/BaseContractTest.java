
package com.klu.MS_Station_Service;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;

import io.restassured.module.mockmvc.RestAssuredMockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public abstract class BaseContractTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StationService stationService;

    @BeforeEach
    public void setup() {

        Station station = new Station(
                "EV Station A",
                "Vijayawada",
                10,
                7,
                "Available"
        );
        station.setId(1L);

        when(stationService.getStationById(1L)).thenReturn(station);

        RestAssuredMockMvc.mockMvc(mockMvc);
    }
}
