package pet_adoption;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class PetIntakeService {
    private final PetRepository petRepository;
    private final TamperEvidentLogService logService;

    private final List<PetObserver> observers = new ArrayList<>();
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    public PetIntakeService(PetRepository repo, TamperEvidentLogService logService) {
        this.petRepository = repo;
        this.logService = logService;
    }

    public void addObserver(PetObserver obs) {
        observers.add(obs);
    }

    private void notifyObservers(String message, Pet pet) {
        for (PetObserver o : observers) {
            o.onPetEvent(message, pet);
        }
    }

    public void registerNewPet(Pet pet) {
        lock.writeLock().lock();
        try {
            petRepository.save(pet);
            logService.record("REGISTER", pet);
            notifyObservers("New pet registered: " + pet.getName(), pet);
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void updatePetProfile(String id, Pet updatedData) {
        lock.writeLock().lock();
        try {
            Pet existing = petRepository.getById(id);
            existing.updateFrom(updatedData);
            logService.record("UPDATE_PROFILE", existing);
            notifyObservers("Pet profile updated for: " + existing.getName(), existing);
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void updateAvailability(String id, AvailabilityStatus status) {
        lock.writeLock().lock();
        try {
            Pet pet = petRepository.getById(id);
            pet.setStatus(status);
            logService.record("STATUS_CHANGE", pet);
            notifyObservers("Availability updated for: " + pet.getName(), pet);
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void addMedicalRecord(String id, MedicalRecord record) {
        lock.writeLock().lock();
        try {
            Pet pet = petRepository.getById(id);
            pet.addMedicalRecord(record);
            logService.record("MEDICAL_UPDATE", pet);
            notifyObservers("Medical record added for: " + pet.getName(), pet);
        } finally {
            lock.writeLock().unlock();
        }
    }
}
