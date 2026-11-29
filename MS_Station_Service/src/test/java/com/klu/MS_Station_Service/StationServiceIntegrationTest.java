
package com.klu.MS_Station_Service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class StationServiceIntegrationTest {

    @Autowired
    private StationService stationService;

    @Autowired
    private StationRepository stationRepository;

    @BeforeEach
    void setUp() {
        stationRepository.deleteAll();
    }

    @Test
    void testSaveStation() {
        Station station = new Station(
            "EV Station A", "Vijayawada", 10, 7, "Available"
        );

        Station saved = stationService.saveStation(station);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("EV Station A");
    }

    @Test
    void testGetAllStations() {
        stationService.saveStation(
            new Station("Station A", "Vijayawada", 10, 7, "Available")
        );

        stationService.saveStation(
            new Station("Station B", "Guntur", 8, 5, "Busy")
        );

        List<Station> stations = stationService.getAllStations();

        assertThat(stations).hasSize(2);
    }

    @Test
    void testGetStationById() {
        Station saved = stationService.saveStation(
            new Station("Station C", "Hyderabad", 12, 9, "Available")
        );

        Station result = stationService.getStationById(saved.getId());

        assertThat(result.getName()).isEqualTo("Station C");
        assertThat(result.getLocation()).isEqualTo("Hyderabad");
    }

    @Test
    void testUpdateStation() {
        Station saved = stationService.saveStation(
            new Station("Station D", "Chennai", 10, 6, "Available")
        );

        Station updatedDetails = new Station(
            "Station D Updated", "Bangalore", 15, 12, "Busy"
        );

        Station updated = stationService.updateStation(
            saved.getId(), updatedDetails
        );

        assertThat(updated.getName()).isEqualTo("Station D Updated");
        assertThat(updated.getLocation()).isEqualTo("Bangalore");
        assertThat(updated.getTotalSlots()).isEqualTo(15);
        assertThat(updated.getAvailableSlots()).isEqualTo(12);
        assertThat(updated.getStatus()).isEqualTo("Busy");
    }

    @Test
    void testDeleteStation() {
        Station saved = stationService.saveStation(
            new Station("Station E", "Delhi", 8, 4, "Available")
        );

        String result = stationService.deleteStation(saved.getId());

        assertThat(result).isEqualTo("Station deleted successfully");
        assertThat(stationRepository.findById(saved.getId())).isEmpty();
    }

    @Test
    void testGetStationByInvalidId() {
        assertThrows(
            RuntimeException.class,
            () -> stationService.getStationById(999L)
        );
    }
}
