package pet_adoption;
public class Cat extends Pet {
    public Cat() {
        this.species = "Cat";
    }

    @Override
    public String getSpeciesType() {
        return "Cat";
    }

    @Override
    public double calculateAdoptionFee() {
        return 100.0;
    }
}
