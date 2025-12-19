package pet_adoption;
public class SpecialNeedsPetDecorator extends Pet {
    private final Pet pet;
    private final String medicalRequirements;
    private final String trainingNeeds;
    private final String careInstructions;

    public SpecialNeedsPetDecorator(Pet pet, String medicalRequirements, String trainingNeeds, String careInstructions) {
        this.pet = pet;
        this.medicalRequirements = medicalRequirements;
        this.trainingNeeds = trainingNeeds;
        this.careInstructions = careInstructions;
    }

    // --- Abstract method implemented ---
    @Override
    public String getSpeciesType() {
        return pet.getSpeciesType();
    }

    // --- Delegate core Pet data ---
    @Override
    public String getId() { return pet.getId(); }

    @Override
    public String getName() { return pet.getName(); }

    @Override
    public int getAge() { return pet.getAge(); }

    @Override
    public String getBreed() { return pet.getBreed(); }

    @Override
    public String getSpecies() { return pet.getSpecies(); }

    @Override
    public AvailabilityStatus getStatus() {
        return pet.getStatus();  // match Pet return type exactly
    }

    @Override
    public boolean isVaccinated() { return pet.isVaccinated(); }

    @Override
    public boolean isAvailable() { return pet.isAvailable(); }

    @Override
    public double calculateAdoptionFee() {
        return pet.calculateAdoptionFee() * 1.1; // +10% for special needs
    }

    // --- Observers delegation ---
    @Override
    public void addObserver(PetObserver observer) { pet.addObserver(observer); }

    @Override
    public void notifyObservers(String message) { pet.notifyObservers(message); }

    // --- Special needs getters ---
    public String getMedicalRequirements() { return medicalRequirements; }
    public String getTrainingNeeds() { return trainingNeeds; }
    public String getCareInstructions() { return careInstructions; }
}
