package pet_adoption;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AdoptionRegistryTest {

    private AdoptionRegistry registry;

    @BeforeEach
    void setUp() {
        registry = new AdoptionRegistry();
    }

    @Test
    void testAddAndRetrieveRecord() {
        // Arrange
        Pet pet = new Dog();
        pet.setName("Buddy");

        Adopter adopter = new Adopter(
                "Ana Filip",
                22,
                "Dog",
                "Friendly",
                "ana@gmail.com"
        );

        AdoptionRecord record = new AdoptionRecord(
                pet.getId(),
                adopter.getId(),
                LocalDate.now(),
                150.0,
                new PetSnapshot(pet)
        );

        // Act
        registry.add(record);

        // Assert
        assertEquals(1, registry.all().size());
        assertNotNull(registry.all().get(0));
    }

    @Test
    void testRegistryInitiallyEmpty() {
        assertTrue(registry.all().isEmpty());
    }
}
