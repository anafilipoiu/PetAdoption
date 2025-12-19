package pet_adoption;
import java.io.Serializable;

public class PetSnapshot implements Serializable {
    private final String id, name, breed, species, arrival;
    private final AvailabilityStatus status;
    private final int age;
    private final boolean vaccinated;
    private final String medicalRequirements, trainingNeeds, careInstructions;

    public PetSnapshot(Pet pet) {
        this.id = pet.getId();
        this.name = pet.getName();
        this.age = pet.getAge();
        this.breed = pet.getBreed();
        this.species = pet.getSpecies();
        this.status = pet.getStatus();
        this.arrival = pet.getArrival();
        this.vaccinated = pet.isVaccinated();

        String med = null, train = null, care = null;
        
        SpecialNeeds sn = pet.getSpecialNeeds();
        if(sn != null) {
        	med = sn.getMedicalRequirements();
            train = sn.getTrainingNeeds();
            care = sn.getCareInstructions();
        }
        
        this.medicalRequirements = med;
        this.trainingNeeds = train;
        this.careInstructions = care;
    }

    // ===== GETTERS =====
    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getBreed() { return breed; }
    public String getSpecies() { return species; }      // <- needed by AnalyticsService
    public AvailabilityStatus getStatus() { return status; }
    public String getArrival() { return arrival; }      // <- needed by AnalyticsService
    public boolean isVaccinated() { return vaccinated; }
    public String getMedicalRequirements() { return medicalRequirements; }
    public String getTrainingNeeds() { return trainingNeeds; }
    public String getCareInstructions() { return careInstructions; }

    @Override
    public String toString() {
        return "PetSnapshot{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", breed='" + breed + '\'' +
                ", species='" + species + '\'' +
                ", status='" + (status == null ? null : status.name()) + '\'' +
                ", arrival='" + arrival + '\'' +
                ", vaccinated=" + vaccinated +
                ", medicalRequirements='" + medicalRequirements + '\'' +
                ", trainingNeeds='" + trainingNeeds + '\'' +
                ", careInstructions='" + careInstructions + '\'' +
                '}';
    }
}
