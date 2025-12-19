package pet_adoption;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

public class InMemoryPetRepositoryTest {

    private InMemoryPetRepository repo;
    private Pet dog;
    private Pet cat;

    @BeforeEach
    void setUp() {
        repo = new InMemoryPetRepository();

        dog = new Dog();
        dog.setName("Buddy");
        dog.setAge(3);
        dog.setBreed("Labrador");

        cat = new Cat();
        cat.setName("Whiskers");
        cat.setAge(2);
        cat.setBreed("Siamese");

        repo.save(dog);
        repo.save(cat);
    }

    @Test
    void testSaveAndFindById() {
        Optional<Pet> foundDog = repo.findById(dog.getId());
        assertTrue(foundDog.isPresent());
        assertEquals("Buddy", foundDog.get().getName());
    }

    @Test
    void testFindAll() {
        List<Pet> pets = repo.findAll();
        assertEquals(2, pets.size());
    }

    @Test
    void testDelete() {
        repo.delete(dog.getId());
        Optional<Pet> found = repo.findById(dog.getId());
        assertFalse(found.isPresent());
    }

    @Test
    void testSearchByBreed() {
        List<Pet> result = repo.search(p -> p.getBreed().equalsIgnoreCase("Siamese"));
        assertEquals(1, result.size());
        assertEquals("Whiskers", result.get(0).getName());
    }
}
