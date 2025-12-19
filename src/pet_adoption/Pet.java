package pet_adoption;
import java.util.UUID;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Pet {
    protected String id;
    protected String name;
    protected int age;
    protected String breed;
    protected String species;
    protected AvailabilityStatus status;
    protected String arrival;
    protected boolean vaccinated;
    protected SpecialNeeds specialNeeds = null;

    private final List<PetObserver> observers = new ArrayList<>();
    private final List<MedicalRecord> medicalRecords = new ArrayList<>();

    public Pet() {
        this.id = UUID.randomUUID().toString();
        this.name = "";
        this.age = 0;
        this.breed = "";
        this.species = "";
        this.status = AvailabilityStatus.AVAILABLE;
        this.arrival = LocalDate.now().toString();
        this.vaccinated = false;
    }

    // --- Abstract methods ---
    public abstract String getSpeciesType();
    public abstract double calculateAdoptionFee();

    // --- Observer management ---
    public void addObserver(PetObserver observer) {
        observers.add(observer);
    }

    protected void notifyObservers(String event) {
        for (PetObserver ob : observers) {
            ob.onPetEvent(event, this);
        }
    }

    private void notifyAdoption() {
        for (PetObserver ob : observers) {
            ob.onAdoption(this);
        }
    }

    // --- Adoption ---
    public final void adopt() {
        if (status == AvailabilityStatus.ADOPTED) {
            throw new IllegalStateException("Pet already adopted!");
        }
        status = AvailabilityStatus.ADOPTED;
        arrival = "Adopted on: " + LocalDate.now();
        notifyAdoption();
    }

    // --- Update fields from another pet ---
    public void updateFrom(Pet updated) {
        this.name = updated.name;
        this.age = updated.age;
        this.breed = updated.breed;
        this.species = updated.species;
        this.vaccinated = updated.vaccinated;
    }

    // --- Status and medical records ---
    public void setStatus(AvailabilityStatus newStatus) {
        this.status = newStatus;
        notifyObservers("STATUS_CHANGED");
    }

    public void addMedicalRecord(MedicalRecord record) {
        medicalRecords.add(record);        // store the record
        notifyObservers("MEDICAL_UPDATE");
    }

    public List<MedicalRecord> getMedicalRecords() {
        return new ArrayList<>(medicalRecords);
    }

    public boolean isAvailable() {
        return status != AvailabilityStatus.ADOPTED;
    }
    
    // --- Setters ---
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setBreed(String breed) { this.breed = breed; }
    public void setVaccinated(boolean vaccinated) { this.vaccinated = vaccinated; }
    public void setSpecialNeeds(SpecialNeeds sn) { this.specialNeeds = sn; }



    // --- Getters ---
    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getBreed() { return breed; }
    public String getSpecies() { return species; }
    public AvailabilityStatus getStatus() { return status; }
    public String getArrival() { return arrival; }
    public boolean isVaccinated() { return vaccinated; }
    public SpecialNeeds getSpecialNeeds() {return specialNeeds;}
}
