package pet_adoption;
public interface PetObserver {
    void onAdoption(Pet pet);
    void onPetEvent(String event, Pet pet);
}
