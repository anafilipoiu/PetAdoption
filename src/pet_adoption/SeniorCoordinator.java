package pet_adoption;
public final class SeniorCoordinator extends StaffMember {
    public SeniorCoordinator(String name) {
        super(name);
    }

    @Override
    public boolean approveAdoption(AdoptionRequest request) {
        System.out.println(name + " (Senior Coordinator) approved adoption for " + request.getPet().getName());
        return true;
    }
}
