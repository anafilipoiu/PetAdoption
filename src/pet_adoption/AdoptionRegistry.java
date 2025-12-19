package pet_adoption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AdoptionRegistry {
    private final List<AdoptionRecord> records = new ArrayList<>();

    public void add(AdoptionRecord record) {
        records.add(record);
    }

    public List<AdoptionRecord> all() {
        return new ArrayList<>(records);
    }

    public List<AdoptionRecord> findByPetId(String petId) {
        return records.stream()
                .filter(record -> record.getPetId().equals(petId))
                .collect(Collectors.toList());
    }

    public List<AdoptionRecord> findByAdopterId(String adopterId) {
        return records.stream()
                .filter(record -> record.getAdopterId().equals(adopterId))
                .collect(Collectors.toList());
    }

}

//this code keeps track of the pet adoptions basically like a special notebook ^^