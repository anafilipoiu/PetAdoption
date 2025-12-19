package pet_adoption;
public class Dog extends Pet {
    public Dog() {
        this.species = "Dog";
    }

    @Override
    public String getSpeciesType() {
        return "Dog";
    }

    @Override
    public double calculateAdoptionFee() {
        return 150.0;
    }
}
