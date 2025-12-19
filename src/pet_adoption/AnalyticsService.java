package pet_adoption;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

public class AnalyticsService {
    private final AdoptionRegistry registry;

    public AnalyticsService(AdoptionRegistry registry) {
        this.registry = registry;
    }

    public Map<String, Long> mostAdoptedSpecies() {
        return registry.all().stream()
                .collect(Collectors.groupingBy(r -> r.getPetSnapshot().getSpecies(), Collectors.counting()));
    }

    public double averageTimeToAdoption() {
        return registry.all().stream()
                .mapToLong(r -> ChronoUnit.DAYS.between(
                        LocalDate.parse(r.getPetSnapshot().getArrival()),
                        r.getAdoptionDate()))
                .average().orElse(0.0);
    }
    //enter if it needs medical help

    public Map<String, Long> petPopulationByCategory(List<Pet> pets) {
        return pets.stream()
                .collect(Collectors.groupingBy(Pet::getSpeciesType, Collectors.counting()));
    }

    public Map<LocalDate, Long> dailyAdoptionStats() {
        return registry.all().stream()
                .collect(Collectors.groupingBy(AdoptionRecord::getAdoptionDate, Collectors.counting()));
    }
}
