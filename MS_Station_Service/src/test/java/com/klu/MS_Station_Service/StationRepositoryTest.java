
package com.klu.MS_Station_Service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

@DataJpaTest
class StationRepositoryTest {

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

        Station saved = stationRepository.save(station);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("EV Station A");
    }

    @Test
    void testFindStationById() {
        Station station = new Station(
            "EV Station B", "Guntur", 8, 5, "Available"
        );

        Station saved = stationRepository.save(station);

        Optional<Station> result =
            stationRepository.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getLocation()).isEqualTo("Guntur");
    }

    @Test
    void testUpdateStation() {
        Station station = new Station(
            "EV Station C", "Hyderabad", 10, 6, "Available"
        );

        Station saved = stationRepository.save(station);

        saved.setAvailableSlots(4);
        saved.setStatus("Busy");

        Station updated = stationRepository.save(saved);

        assertThat(updated.getAvailableSlots()).isEqualTo(4);
        assertThat(updated.getStatus()).isEqualTo("Busy");
    }

    @Test
    void testDeleteStation() {
        Station station = new Station(
            "EV Station D", "Chennai", 6, 3, "Available"
        );

        Station saved = stationRepository.save(station);

        stationRepository.deleteById(saved.getId());

        assertThat(stationRepository.findById(saved.getId())).isEmpty();
    }

    @Test
    void testCountStations() {
        stationRepository.save(
            new Station("Station 1", "Vijayawada", 10, 5, "Available")
        );

        stationRepository.save(
            new Station("Station 2", "Guntur", 8, 4, "Busy")
        );

        assertThat(stationRepository.count()).isEqualTo(2);
    }
}
