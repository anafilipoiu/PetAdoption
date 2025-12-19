package pet_adoption;
public class AdoptionRequest {
    public final Pet pet;
    private final Adopter adopter;

    public AdoptionRequest(Pet pet, Adopter adopter) {
        this.pet = pet;
        this.adopter = adopter;

    }
    public Pet getPet() {
        return pet;
    }
    public Adopter getAdopter() {
        return adopter;
    }
    public boolean isSpecialNeeds() {
        return pet instanceof SpecialNeedsPetDecorator;
    }
}
