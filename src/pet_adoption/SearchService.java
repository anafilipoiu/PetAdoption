package pet_adoption;
import java.util.*;
import java.util.stream.Collectors;

public class SearchService {
    private final Trie trie = new Trie();
    private final Map<String, List<String>> cache = new LinkedHashMap<>(16, 0.75f, true) {

        @Override
        protected boolean removeEldestEntry(Map.Entry<String, List<String>> eldest) {
            return size() > 50; // LRU max size
        }
    };
    private final Map<String, Pet> petMap;

    public SearchService(List<Pet> pets) {
        petMap = pets.stream().collect(Collectors.toMap(Pet::getId, p -> p));
        for (Pet pet : pets) {
            trie.insert(pet.getName(), pet.getId());
            trie.insert(pet.getBreed(), pet.getId());
        }
    }

    public List<Pet> search(String query, Optional<String> species, Optional<Integer> minAge, Optional<Boolean> specialNeeds) {
        // Check cache
        if (cache.containsKey(query)) {
            return cache.get(query).stream().map(petMap::get).collect(Collectors.toList());
        }

        List<String> petIds = trie.search(query);

        // Apply filters
        List<Pet> results = petIds.stream()
                .map(petMap::get)
                .filter(p -> species.map(s -> s.equalsIgnoreCase(p.getSpeciesType())).orElse(true))
                .filter(p -> minAge.map(age -> p.getAge() >= age).orElse(true))
                .filter(p -> specialNeeds.map(sn -> (p instanceof SpecialNeedsPetDecorator) == sn).orElse(true))
                .collect(Collectors.toList());

        cache.put(query, results.stream().map(Pet::getId).collect(Collectors.toList()));
        return results;
    }

    // --- Trie inner classes ---
    private static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        Set<String> petIds = new HashSet<>();
    }

    private static class Trie {
        private final TrieNode root = new TrieNode();

        void insert(String key, String petId) {
            TrieNode node = root;
            for (char c : key.toLowerCase().toCharArray()) {
                node = node.children.computeIfAbsent(c, k -> new TrieNode());
                node.petIds.add(petId);
            }
        }

        List<String> search(String prefix) {
            TrieNode node = root;
            for (char c : prefix.toLowerCase().toCharArray()) {
                node = node.children.get(c);
                if (node == null) return Collections.emptyList();
            }
            return new ArrayList<>(node.petIds);
        }
    }
}
