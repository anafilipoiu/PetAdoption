package pet_adoption;
import java.util.List;
import java.util.Optional;

public interface AdopterRepository {
    void save(Adopter adopter);
    Optional<Adopter> findById(String id);
    List<Adopter> findAll();
    void delete(String id);

    List<Pet> matchAdopter(Adopter adopter, List<Pet> pets);

}
