package pet_adoption;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AnalyticsServiceTest {

    private AdoptionRegistry registry;
    private AnalyticsService analytics;

    @BeforeEach
    void setUp() {
        registry = new AdoptionRegistry();
        analytics = new AnalyticsService(registry);
    }

    @Test
    void testMostAdoptedSpecies() {
        // Arrange
        Pet dog = new Dog();
        dog.setName("Buddy");

        Pet cat = new Cat();
        cat.setName("Luna");

        AdoptionRecord r1 = new AdoptionRecord(
                dog.getId(),
                "A1",
                LocalDate.now(),
                120.0,
                new PetSnapshot(dog)
        );

        AdoptionRecord r2 = new AdoptionRecord(
                cat.getId(),
                "A2",
                LocalDate.now(),
                100.0,
                new PetSnapshot(cat)
        );

        AdoptionRecord r3 = new AdoptionRecord(
                dog.getId(),
                "A3",
                LocalDate.now(),
                130.0,
                new PetSnapshot(dog)
        );

        registry.add(r1);
        registry.add(r2);
        registry.add(r3);

        // Act
        Map<String, Long> result = analytics.mostAdoptedSpecies();

        // Assert
        assertEquals(2, result.get("Dog"));
        assertEquals(1, result.get("Cat"));
    }

    @Test
    void testAverageTimeToAdoption() {
        // Arrange
        Pet dog = new Dog();

        AdoptionRecord record = new AdoptionRecord(
                dog.getId(),
                "A1",
                LocalDate.now(),
                100.0,
                new PetSnapshot(dog)
        );

        registry.add(record);

        // Act
        double avg = analytics.averageTimeToAdoption();

        // Assert
        assertTrue(avg >= 0);
    }

    @Test
    void testDailyAdoptionStats() {
        // Arrange
        Pet dog = new Dog();

        AdoptionRecord record = new AdoptionRecord(
                dog.getId(),
                "A1",
                LocalDate.now(),
                100.0,
                new PetSnapshot(dog)
        );

        registry.add(record);

        // Act
        Map<LocalDate, Long> stats = analytics.dailyAdoptionStats();

        // Assert
        assertEquals(1, stats.get(LocalDate.now()));
    }

    @Test
    void testPetPopulationByCategory() {
        // Arrange
        Pet dog1 = new Dog();
        Pet dog2 = new Dog();
        Pet cat = new Cat();

        List<Pet> pets = List.of(dog1, dog2, cat);

        // Act
        Map<String, Long> result = analytics.petPopulationByCategory(pets);

        // Assert
        assertEquals(2, result.get("Dog"));
        assertEquals(1, result.get("Cat"));
    }
}
