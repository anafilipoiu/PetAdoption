package pet_adoption;
public sealed abstract class StaffMember
        permits AdoptionCounselor, SeniorCoordinator {

    protected StaffMember next;
    protected String name;

    public StaffMember(String name) {
        this.name = name;
    }
    public void   setNext(StaffMember next) {
        this.next = next;
    }
    public void registerPet(Pet pet) {
        System.out.println(name + " update records for: " + pet.getName());
    }

    public void updatePetRecord(Pet pet) {
        System.out.println(pet.getName() + " update records for: " + pet.getName());
    }
    public abstract boolean approveAdoption(AdoptionRequest request);
}
