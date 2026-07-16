package br.stackvize.greener.core.repository;

import br.stackvize.greener.core.domain.ResourceUsage;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ResourceUsageRepository {

    private final ConcurrentHashMap<UUID, ResourceUsage> store = new ConcurrentHashMap<>();

    public Map<UUID, ResourceUsage> findAll() {
        return Map.copyOf(store);
    }

    public ResourceUsage findById(UUID id) {
        return store.get(id);
    }

    public UUID save(ResourceUsage resourceUsage) {
        UUID id = UUID.randomUUID();
        store.put(id, resourceUsage);
        return id;
    }

    public void save(UUID id, ResourceUsage resourceUsage) {
        store.put(id, resourceUsage);
    }

    public void deleteById(UUID id) {
        store.remove(id);
    }
}