package pet_adoption;
import java.time.LocalDate;

public class AdoptionService {

    private final AdoptionRegistry registry;
    private final TamperEvidentLogService logService;
    private final StaffMember approvalChain;

    public AdoptionService(AdoptionRegistry registry,
                           TamperEvidentLogService logService,
                           StaffMember approvalChain) {
        this.registry = registry;
        this.logService = logService;
        this.approvalChain = approvalChain;
    }

    public AdoptionRecord adoptPet(Pet pet, Adopter adopter) {
        //  Validate pet availability
        if (!pet.isAvailable()) {
            throw new IllegalArgumentException("Pet is not available");
        }

        //  Validate adopter eligibility
        if (adopter.getAge() < 18) {
            throw new IllegalArgumentException("Adopter must be at least 18 years old");
        }

        //  Create adoption request
        AdoptionRequest request = new AdoptionRequest(pet, adopter);

        //  Execute approval workflow
        boolean approved = approvalChain.approveAdoption(request);
        if (!approved) {
            throw new IllegalStateException("Adoption request not approved by staff");
        }

        //  Change pet status to ADOPTED
        pet.adopt();

        //  Take snapshot AFTER adoption
        PetSnapshot afterSnapshot = new PetSnapshot(pet);

        //  Calculate fee and create adoption record
        double fee = pet.calculateAdoptionFee();
        AdoptionRecord record = new AdoptionRecord(
                pet.getId(),
                adopter.getId(),
                LocalDate.now(),
                fee,
                afterSnapshot
        );

        //  Add record to registry
        registry.add(record);

        // Append tamper-evident log entry
        logService.record("PET_ADOPTED", pet);

        // Notify observers
        pet.notifyObservers("Adopted by " + adopter.getName());

        // Return adoption receipt
        return record;
    }
}
