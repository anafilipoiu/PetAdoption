package pet_adoption;
import java.time.LocalDate;

public class AdoptionRecord {
    private final String petId;
    private final String adopterId;
    private final LocalDate adoptionDate;
    private final double feeCharged;
    private final PetSnapshot petSnapshot;

    public AdoptionRecord(String petId, String adopterId, LocalDate adoptionDate, double feeCharged, PetSnapshot petSnapshot) {
        this.petId = petId;
        this.adopterId = adopterId;
        this.adoptionDate = adoptionDate;
        this.feeCharged = feeCharged;
        this.petSnapshot = petSnapshot;
    }

    public String getPetId() {
        return petId;
    }
    public String getAdopterId() {
        return adopterId;
    }
    public LocalDate getAdoptionDate() {
        return adoptionDate;
    }
    public double getFeeCharged() {
        return feeCharged;
    }
    public PetSnapshot getPetSnapshot() {
        return petSnapshot;
    }

    @Override
    public String toString() {
        return "AdoptionRecord{" +
                "petId='" + petId + '\'' +
                ", adopterId='" + adopterId + '\'' +
                ", adoptionDate=" + adoptionDate +
                ", feeCharged=" + feeCharged +
                ", petSnapshot=" + petSnapshot +
                '}';
    }
}
