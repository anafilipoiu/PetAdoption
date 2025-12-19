package pet_adoption;
import java.util.List;
import java.util.Scanner;
import java.util.Optional;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    // the data layer
    private static final PetRepository petRepo = new InMemoryPetRepository();
    private static final AdopterRepository adopterRepo = new InMemoryAdopterRepository();
    private static final AdoptionRegistry adoptionRegistry = new AdoptionRegistry();

    // logging
    private static final TamperEvidentLogService logService = new TamperEvidentLogService();

    // staff chain
    private static final StaffMember counselor = new AdoptionCounselor("Alice");
    private static final StaffMember senior = new SeniorCoordinator("Bob");

    // services
    private static final AdoptionService adoptionService =
            new AdoptionService(adoptionRegistry, logService, counselor);

    static {
        counselor.setNext(senior);
    }

    public static void main(String[] args) {
        homePage();
        scanner.close();
    }

    // ================= HOME PAGE / MAIN MENU =================
    public static void homePage() {
        while (true) {
            System.out.println("\n=== ADOPTION CENTER ===");
            System.out.println("1. Pet Management");
            System.out.println("2. Adopter Management");
            System.out.println("3. Adoption Center");
            System.out.println("4. Analytics Dashboard");
            System.out.println("5. Exit");
            System.out.print("Choose page: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    petMenu();
                    break;
                case "2":
                    adopterMenu();
                    break;
                case "3":
                    adoptionCenterMenu();
                    break;
                case "4":
                    analyticsDashboard();
                    break;
                case "5":
                    System.out.println("Exiting system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // ================= PET MENU =================
    private static void petMenu() {
        while (true) {
            System.out.println("\n=== Pet Menu ===");
            System.out.println("1. Enter dog");
            System.out.println("2. Enter cat");
            System.out.println("3. Enter bird");
            System.out.println("4. Back to main menu");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    enter_new_pet(PetType.DOG);
                    break;
                case "2":
                    enter_new_pet(PetType.CAT);
                    break;
                case "3":
                    enter_new_pet(PetType.BIRD);
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ================= ADOPTER MENU =================
    private static void adopterMenu() {
        while (true) {
            System.out.println("\n=== Adopter Menu ===");
            System.out.println("1. Register new adopter");
            System.out.println("2. View all adopters");
            System.out.println("3. Back to main menu");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    registerAdopter();
                    break;
                case "2":
                    viewAllAdopters();
                    break;
                case "3":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ================= ADOPTION CENTER MENU =================
    private static void adoptionCenterMenu() {
        while (true) {
            System.out.println("\n=== Adoption Center ===");
            System.out.println("1. Process new adoption");
            System.out.println("2. View all adoption records");
            System.out.println("3. Back to main menu");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    processAdoption();
                    break;
                case "2":
                    viewAdoptionRecords();
                    break;
                case "3":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ================= ADOPTER MANAGEMENT METHODS =================
    private static void registerAdopter() {
        System.out.println("\n=== Register New Adopter ===");

        System.out.print("Enter adopter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter adopter age: ");
        int age = Integer.parseInt(scanner.nextLine());

        if (age < 18) {
            System.out.println("Adopter must be at least 18 years old.");
            return;
        }

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter email address: ");
        String email = scanner.nextLine();

        System.out.print("Enter pet preferences (e.g., dog, cat, calm, trained): ");
        String preferences = scanner.nextLine();

        Adopter adopter = new Adopter(name, age, phone, email, preferences);
        adopterRepo.save(adopter);

        System.out.println("Adopter registered successfully!");
    }

    private static void viewAllAdopters() {
        System.out.println("\n=== View All Adopters ===");

        if (adopterRepo.findAll().isEmpty()) {
            System.out.println("No adopters registered yet.");
            return;
        }

        for (Adopter adopter : adopterRepo.findAll()) {
            System.out.println("-----------------------------");
            System.out.println("ID: " + adopter.getId());
            System.out.println("Name: " + adopter.getName());
            System.out.println("Age: " + adopter.getAge());
        }
    }

    // ================= ADOPTION CENTER METHODS =================
    private static void processAdoption() {
        System.out.println("\n=== Process New Adoption ===");

        System.out.print("Enter Pet ID: ");
        String petId = scanner.nextLine();

        System.out.print("Enter Adopter ID: ");
        String adopterId = scanner.nextLine();

        Optional<Pet> petOpt = petRepo.findById(petId);
        Optional<Adopter> adopterOpt = adopterRepo.findById(adopterId);

        if (petOpt.isEmpty()) {
            System.out.println("Pet not found.");
            return;
        }

        if (adopterOpt.isEmpty()) {
            System.out.println("Adopter not found.");
            return;
        }

        try {
            AdoptionRecord record = adoptionService.adoptPet(
                    petOpt.get(),
                    adopterOpt.get()
            );

            System.out.println("\n=== Adoption Successful ===");
            System.out.println("Pet ID: " + record.getPetId());
            System.out.println("Adopter ID: " + record.getAdopterId());
            System.out.println("Date: " + record.getAdoptionDate());
            System.out.println("Adoption completed successfully.");

        } catch (Exception e) {
            System.out.println("Adoption failed: " + e.getMessage());
        }
    }

    private static void viewAdoptionRecords() {
        System.out.println("\n=== View All Adoption Records ===");

        List<AdoptionRecord> records = adoptionRegistry.all();

        if (records.isEmpty()) {
            System.out.println("No adoption records found.");
            return;
        }

        for (AdoptionRecord record : records) {
            System.out.println("\n--- Adoption Record ---");

            Optional<Pet> petOpt = petRepo.findById(record.getPetId());
            Optional<Adopter> adopterOpt = adopterRepo.findById(record.getAdopterId());

            String petInfo = petOpt.map(pet ->
                    "Pet Name: " + pet.getName() +
                            ", Age: " + pet.getAge() +
                            ", Breed: " + pet.getBreed() +
                            ", Species: " + pet.getSpecies()
            ).orElse("Pet not found");

            String adopterInfo = adopterOpt.map(adopter ->
                    "Adopter Name: " + adopter.getName() +
                            ", Age: " + adopter.getAge()
            ).orElse("Adopter not found");

            System.out.println(petInfo);
            System.out.println(adopterInfo);
            System.out.println("Adoption Date: " + record.getAdoptionDate());

            PetSnapshot snapshot = record.getPetSnapshot();
            if (snapshot.getMedicalRequirements() != null)
                System.out.println("Medical Requirements: " + snapshot.getMedicalRequirements());
            if (snapshot.getTrainingNeeds() != null)
                System.out.println("Training Needs: " + snapshot.getTrainingNeeds());
            if (snapshot.getCareInstructions() != null)
                System.out.println("Care Instructions: " + snapshot.getCareInstructions());
        }
    }

    // ================= ANALYTICS DASHBOARD =================
        private static void analyticsDashboard() {
        System.out.println("\n=== Analytics Dashboard ===");

        // Total pets
        List<Pet> allPets = petRepo.findAll();
        System.out.println("Total pets in shelter: " + allPets.size());

        // Pets by type
        long dogs = allPets.stream().filter(p -> p instanceof Dog).count();
        long cats = allPets.stream().filter(p -> p instanceof Cat).count();
        long birds = allPets.stream().filter(p -> p instanceof Bird).count();
        System.out.println("Dogs: " + dogs + ", Cats: " + cats + ", Birds: " + birds);

        // Available pets
        long availablePets = allPets.stream().filter(Pet::isAvailable).count();
        System.out.println("Available pets: " + availablePets);

        // Special needs pets
        
        int specialNeedsCount = 0;
        for (Pet p : allPets) {
        	if(p.getSpecialNeeds() != null) {
        		specialNeedsCount ++;
        	}
        }
        System.out.println("Special needs pets: " + specialNeedsCount);

        // Total adopters
        List<Adopter> allAdopters = adopterRepo.findAll();
        System.out.println("Total adopters registered: " + allAdopters.size());

        // Total adoptions
        List<AdoptionRecord> allRecords = adoptionRegistry.all();
        System.out.println("Total adoptions completed: " + allRecords.size());

        // Adoption rate
        double adoptionRate = allPets.isEmpty() ? 0 : ((double) allRecords.size() / allPets.size()) * 100;
        System.out.printf("Adoption rate: %.2f%%\n", adoptionRate);
    }

    // ================= BASIC PET INFO ONLY =================
    public static void new_pet_info(Pet p) {
        System.out.print("Enter the name of the pet: ");
        p.setName(scanner.nextLine());

        System.out.print("Enter the age of the pet: ");
        p.setAge(Integer.parseInt(scanner.nextLine()));

        System.out.print("Enter the breed of the pet: ");
        p.setBreed(scanner.nextLine());

        System.out.print("Is the pet vaccinated? [y/n]: ");
        char ch = scanner.nextLine().toLowerCase().charAt(0);
        p.setVaccinated(ch == 'y');
    }

    // ================= SPECIAL NEEDS HANDLING =================
    private static Pet new_pet_info_special(Pet p) {
        new_pet_info(p);

        System.out.print("Does this pet have special needs? [y/n]: ");
        char specialNeeds = scanner.nextLine().toLowerCase().charAt(0);

        if (specialNeeds == 'y') {
            String[] medicalOptions;
            String[] trainingOptions;
            String[] careOptions;

            if (p instanceof Dog) {
                medicalOptions = new String[]{
                        "Arthritis medication", "Allergy management", "Heartworm prevention", "Injury recovery"
                };
                trainingOptions = new String[]{
                        "Basic obedience", "Leash training", "House training", "Socialization", "Behavior modification"
                };
                careOptions = new String[]{
                        "Daily walks", "Grooming", "Dietary requirements", "Supervision"
                };
            } else if (p instanceof Cat) {
                medicalOptions = new String[]{
                        "Feline diabetes care", "Vaccination boosters", "Dental care", "Kidney monitoring"
                };
                trainingOptions = new String[]{
                        "Litter training", "Behavior modification", "Socialization"
                };
                careOptions = new String[]{
                        "Scratching posts", "Dietary requirements", "Grooming", "Quiet space"
                };
            } else if (p instanceof Bird) {
                medicalOptions = new String[]{
                        "Wing injury care", "Beak trimming", "Vaccination", "Respiratory monitoring"
                };
                trainingOptions = new String[]{
                        "Cage training", "Basic tricks", "Socialization", "Noise management"
                };
                careOptions = new String[]{
                        "Cage cleaning", "Dietary requirements", "Flight time supervision", "Temperature control"
                };
            } else {
                medicalOptions = new String[]{"None"};
                trainingOptions = new String[]{"None"};
                careOptions = new String[]{"None"};
            }

            String medicalReq = selectOption("Medical Requirement", medicalOptions);
            String trainingNeeds = selectOption("Training Needs", trainingOptions);
            String careInstructions = selectOption("Care Instructions", careOptions);

            if (!medicalReq.equalsIgnoreCase("none") ||
                    !trainingNeeds.equalsIgnoreCase("none") ||
                    !careInstructions.equalsIgnoreCase("none")) {
            	SpecialNeeds specialN = new SpecialNeeds(medicalReq, trainingNeeds, careInstructions);
            	p.setSpecialNeeds(specialN);
            }
        }

        return p;
    }

    // ================= OPTION HELPER =================
    private static String selectOption(String title, String[] options) {
        System.out.println("\nSelect " + title + " (or type 'none'):");
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        System.out.print("Your choice (number or custom text): ");
        String input = scanner.nextLine();

        try {
            int choice = Integer.parseInt(input);
            if (choice >= 1 && choice <= options.length) {
                return options[choice - 1];
            }
        } catch (NumberFormatException ignored) {}

        return input.isBlank() ? "none" : input;
    }

    // ================= ENTER PET =================
    public static void enter_new_pet(PetType pt) {
        Pet new_pet;

        if (pt == PetType.DOG) new_pet = new Dog();
        else if (pt == PetType.CAT) new_pet = new Cat();
        else if (pt == PetType.BIRD) new_pet = new Bird();
        else return;

        new_pet = new_pet_info_special(new_pet);

        new_pet.addObserver(new AdoptionLogger());
        petRepo.save(new_pet);
        logService.record("PET_ADDED", new_pet);

        PetSnapshot snapshot = new PetSnapshot(new_pet);
        System.out.println("\n--- Pet Summary ---");
        System.out.println("ID: " + snapshot.getId());
        System.out.println("Name: " + snapshot.getName());
        System.out.println("Age: " + snapshot.getAge());
        System.out.println("Breed: " + snapshot.getBreed());
        System.out.println("Species: " + snapshot.getSpecies());
        System.out.println("Status: " + snapshot.getStatus());
        System.out.println("Arrival: " + snapshot.getArrival());
        System.out.println("Vaccinated: " + (snapshot.isVaccinated() ? "Yes" : "No"));

        if (snapshot.getMedicalRequirements() != null)
            System.out.println("Medical Requirements: " + snapshot.getMedicalRequirements());
        if (snapshot.getTrainingNeeds() != null)
            System.out.println("Training Needs: " + snapshot.getTrainingNeeds());
        if (snapshot.getCareInstructions() != null)
            System.out.println("Care Instructions: " + snapshot.getCareInstructions());

        System.out.println("\nPet added successfully!");
    }
}
