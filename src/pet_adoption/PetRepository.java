package pet_adoption;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public interface PetRepository {
    void save(Pet pet);
    Optional<Pet> findById(String id);
    Pet getById(String id);           // NEW: direct getter used by PetIntakeService
    List<Pet> findAll();
    void delete(String id);

    List<Pet> search(Predicate<Pet> filter);
}
