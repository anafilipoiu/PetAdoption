package pet_adoption;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdoptionServiceTest {

    private AdoptionService adoptionService;
    private AdoptionRegistry registry;
    private TamperEvidentLogService logService;
    private StaffMember counselor;

    @BeforeEach
    void setUp() {
        registry = new AdoptionRegistry();
        logService = new TamperEvidentLogService();
        counselor = new AdoptionCounselor("Mari");
        StaffMember senior = new SeniorCoordinator("Costi");
        counselor.setNext(senior);

        adoptionService = new AdoptionService(registry, logService, counselor);
    }

    @Test
    void testAdoptPet_success() {
        Pet dog = new Dog();
        dog.setName("Buddy");
        Adopter adopter = new Adopter("Ana Filip", 20, "Dog", "Friendly", "anafilip@gmail.com");

        AdoptionRecord record = adoptionService.adoptPet(dog, adopter);

        assertNotNull(record); // ✅ Now works
        assertEquals("Buddy", record.getPetSnapshot().getName());
        assertEquals(adopter.getId(), record.getAdopterId());
    }

    @Test
    void testAdoptPet_underageAdopter() {
        Pet cat = new Cat();
        Adopter adopter = new Adopter("Tommy", 16, "Cat", "Playful", "tommy@gmail.com");

        assertThrows(IllegalArgumentException.class, () -> {
            adoptionService.adoptPet(cat, adopter);
        });
    }
}
