package pet_adoption;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class InMemoryPetRepository implements PetRepository {
    private final ConcurrentHashMap<String, Pet> store = new ConcurrentHashMap<>();

    @Override
    public void save(Pet pet) {
        store.put(pet.getId(), pet);
    }

    @Override
    public Optional<Pet> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Pet getById(String id) {
        Pet pet = store.get(id);
        if (pet == null) throw new NoSuchElementException("Pet not found: " + id);
        return pet;
    }

    @Override
    public List<Pet> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void delete(String id) {
        store.remove(id);
    }

    @Override
    public List<Pet> search(Predicate<Pet> filter) {
        return store.values().stream().filter(filter).collect(Collectors.toList());
    }
}
