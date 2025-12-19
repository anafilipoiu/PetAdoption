package pet_adoption;
public class MedicalRecord {
    private final String description;

    public MedicalRecord(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "MedicalRecord{" + description + "}";
    }
}
