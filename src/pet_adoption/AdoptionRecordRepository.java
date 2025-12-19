package pet_adoption;
import java.util.List;

public interface AdoptionRecordRepository {
    void add(AdoptionRecord record);
    List<AdoptionRecord> findAll();
    List<AdoptionRecord> findByPetId(String petId);
    List<AdoptionRecord> findByAdopterId(String adopterId);
}
