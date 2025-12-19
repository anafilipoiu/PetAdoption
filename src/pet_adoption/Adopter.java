 package pet_adoption;
import java.util.UUID;

public class Adopter {
    private final String id;
    private String name;
    private int age;
    private String preferredSpecies;
    private String preferredTraits;
    private String contactInfo;

    public Adopter(String name, int age, String preferredSpecies, String preferredTraits, String contactInfo) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.age = age;
        this.preferredSpecies = preferredSpecies;
        this.preferredTraits = preferredTraits;
        this.contactInfo = contactInfo;
    }

    // Getters

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getPreferredSpecies() {
        return preferredSpecies;
    }
    public String getPreferredTraits() {
        return preferredTraits;
    }
    public String getContactInfo() {
        return contactInfo;
    }

    // Setters

    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setPreferredSpecies(String preferredSpecies) {
        this.preferredSpecies = preferredSpecies;
    }
    public void setPreferredTraits(String preferredTraits) {
        this.preferredTraits = preferredTraits;
    }
    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }
}
