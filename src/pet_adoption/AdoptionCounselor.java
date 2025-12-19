package pet_adoption;
public final class AdoptionCounselor extends StaffMember {
    public AdoptionCounselor(String name) {
        super(name);
    }

    @Override
    public boolean approveAdoption(AdoptionRequest request) {
        if (!request.isSpecialNeeds()) {
            System.out.println(name + " approved by adoption for " + request.getPet().getName());
        return true;
        }

        System.out.println(name + " CANNOT approve special needs. Forwarding...");
        if (next != null) {
            return next.approveAdoption(request);
        }
        return false;
    }
}
