package pet_adoption;
public class AdoptionLogger implements PetObserver {

    @Override
    public void onAdoption(Pet pet) {
        System.out.println("[LOG] " + pet.getName()
                + " (" + pet.getSpeciesType() + ") was adopted.");
    }

    @Override
    public void onPetEvent(String event, Pet pet) {
        System.out.println("[LOG EVENT] " + event
                + " -> " + pet.getName());
    }
}
