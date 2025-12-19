package pet_adoption;
public class Bird extends Pet {
    public Bird() {
        this.species = "Bird";
    }

    @Override
    public String getSpeciesType() {
        return "Bird";
    }

    @Override
    public double calculateAdoptionFee() {
        return 50.0;
    }
}
