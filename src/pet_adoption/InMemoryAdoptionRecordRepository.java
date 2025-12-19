package pet_adoption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class InMemoryAdoptionRecordRepository implements AdoptionRecordRepository {

    private final List<AdoptionRecord> store = new ArrayList<>();

    @Override
    public synchronized void add(AdoptionRecord record) {
        store.add(record);
    }

    @Override
    public List<AdoptionRecord> findAll() {
        return new ArrayList<>(store);
    }

    @Override
    public List<AdoptionRecord> findByPetId(String petId) {
        return store.stream()
                .filter(r -> r.getPetId().equals(petId))
                .collect(Collectors.toList());
    }

    @Override
    public List<AdoptionRecord> findByAdopterId(String adopterId) {
        return store.stream()
                .filter(r -> r.getAdopterId().equals(adopterId))
                .collect(Collectors.toList());
    }
}
