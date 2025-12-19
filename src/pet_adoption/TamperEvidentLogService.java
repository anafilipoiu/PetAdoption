package pet_adoption;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class TamperEvidentLogService {
    private final List<AdoptionLogEntry> ledger = new ArrayList<>();

    public void record(String action, Pet pet) {
        PetSnapshot snap = new PetSnapshot(pet);
        String prevHash = ledger.isEmpty() ? "" : ledger.get(ledger.size() - 1).getHash();

        AdoptionLogEntry entry = new AdoptionLogEntry(
                "system", "SYSTEM", pet.getId(), null, action, snap, snap, Instant.now(), prevHash
        );

        ledger.add(entry);
    }

    public List<AdoptionLogEntry> getLedger() {
        return ledger;
    }
}
