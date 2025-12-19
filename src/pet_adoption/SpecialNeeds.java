package pet_adoption;

public class SpecialNeeds {
    private final String medicalRequirements;
    private final String trainingNeeds;
    private final String careInstructions;

    public SpecialNeeds(String medicalRequirements, String trainingNeeds, String careInstructions) {
        this.medicalRequirements = medicalRequirements;
        this.trainingNeeds = trainingNeeds;
        this.careInstructions = careInstructions;
    }

    public String getMedicalRequirements() { return medicalRequirements; }
    public String getTrainingNeeds() { return trainingNeeds; }
    public String getCareInstructions() { return careInstructions; }
}
