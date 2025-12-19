package pet_adoption;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;

public class AdoptionLogEntry {

    private final String staffId;
    private final String staffRole;
    private final String petId;
    private final String adopterId;
    private final String action;
    private final PetSnapshot beforeSnapshot;
    private final PetSnapshot afterSnapshot;
    private final Instant timestamp;
    private final String prevHash;
    private final String hash;

    public AdoptionLogEntry(
            String staffId,
            String staffRole,
            String petId,
            String adopterId,
            String action,
            PetSnapshot beforeSnapshot,
            PetSnapshot afterSnapshot,
            Instant timestamp,
            String prevHash
    ) {
        this.staffId = staffId;
        this.staffRole = staffRole;
        this.petId = petId;
        this.adopterId = adopterId;
        this.action = action;
        this.beforeSnapshot = beforeSnapshot;
        this.afterSnapshot = afterSnapshot;
        this.timestamp = timestamp;
        this.prevHash = prevHash == null ? "" : prevHash;
        this.hash = computeHash();
    }

    private String canonical() {
        return staffId + "|" + staffRole + "|" + petId + "|" + (adopterId == null ? "" : adopterId) + "|" +
                action + "|" + beforeSnapshot + "|" + afterSnapshot + "|" + timestamp + "|" + prevHash;
    }

    private String computeHash() {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] encoded = md.digest(canonical().getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : encoded) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean verify(String expectedPrevHash) {
        if (!this.prevHash.equals(expectedPrevHash)) return false;
        String recomputed = computeHash();
        return this.hash.equals(recomputed);
    }

    public String getHash() { return hash; }
    public String getPrevHash() { return prevHash; }
}