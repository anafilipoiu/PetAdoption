package pet_adoption;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AdoptionLog {
    private final List<AdoptionLogEntry> entries =  new ArrayList<>();

    public synchronized AdoptionLogEntry appendEntry(
            String staffId,
            String staffRole,
            String petId,
            String adopterId,
            String action,
            PetSnapshot beforeSnapshot,
            PetSnapshot afterSnapshot
    ){
        String prevHash = entries.isEmpty() ? "" : entries.get(entries.size()-1).getHash();
        AdoptionLogEntry entry = new AdoptionLogEntry(
                staffId,
                staffRole,
                petId,
                adopterId,
                action,
                beforeSnapshot,
                afterSnapshot,
                Instant.now(),
                prevHash
        );
        entries.add(entry);
        return entry;
    }
    public synchronized List<AdoptionLogEntry> all(){
        return Collections.unmodifiableList(entries);
    }
    public synchronized boolean verifyChain() {
        String expectedPrev = "";
        for (AdoptionLogEntry e : entries) {
            if (!e.verify(expectedPrev)) {
                return false;
            }
            expectedPrev = e.getHash();
        }
        return true;
    }

    public synchronized String lastHash() {
        return entries.isEmpty() ? "" : entries.get(entries.size() - 1).getHash();
    }
}
