package pet_adoption;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InMemoryAdopterRepository implements AdopterRepository {

    private final ConcurrentHashMap<String, Adopter> store = new ConcurrentHashMap<>();

    @Override
    public void save(Adopter adopter) {
        store.put(adopter.getId(), adopter);
    }

    @Override
    public Optional<Adopter> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Adopter> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void delete(String id) {
        store.remove(id);
    }

    @Override
    public List<Pet> matchAdopter(Adopter adopter, List<Pet> pets) {

        return pets.stream()
                .filter(Pet::isAvailable)
                .filter(p -> p.getSpeciesType().equalsIgnoreCase(adopter.getPreferredSpecies()))
                .filter(p -> p.getBreed().toLowerCase().contains(adopter.getPreferredTraits().toLowerCase())
                        || p.getName().toLowerCase().contains(adopter.getPreferredTraits().toLowerCase()))
                .collect(Collectors.toList());
    }
}
