package pet_adoption;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

public class InMemoryAdopterRepositoryTest {

    private InMemoryAdopterRepository repo;
    private Adopter john;
    private Adopter ana;
    private List<Pet> pets;

    @BeforeEach
    void setUp() {
        repo = new InMemoryAdopterRepository();

        john = new Adopter("John Doe", 25, "Dog", "Friendly", "john@example.com");
        ana = new Adopter("Ana Filip", 20, "Cat", "Playful", "ana@example.com");

        repo.save(john);
        repo.save(ana);

        // Sample pet list for matching
        Dog buddy = new Dog();
        buddy.setName("Buddy");
        buddy.setBreed("Labrador");

        Cat whiskers = new Cat();
        whiskers.setName("Whiskers");
        whiskers.setBreed("Siamese");

        pets = List.of(buddy, whiskers);
    }

    @Test
    void testSaveAndFindById() {
        Optional<Adopter> found = repo.findById(john.getId());
        assertTrue(found.isPresent());
        assertEquals("John Doe", found.get().getName());
    }

    @Test
    void testFindAll() {
        List<Adopter> adopters = repo.findAll();
        assertEquals(2, adopters.size());
    }

    @Test
    void testDelete() {
        repo.delete(ana.getId());
        Optional<Adopter> found = repo.findById(ana.getId());
        assertFalse(found.isPresent());
    }

    @Test
    void testMatchAdopter() {
        List<Pet> matches = repo.matchAdopter(john, pets);
        assertEquals(1, matches.size());
        assertEquals("Buddy", matches.get(0).getName());
    }
}
