package br.stackvize.greener.core.repository;

import br.stackvize.greener.core.domain.Zone;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ZoneRepository {

    private final ConcurrentHashMap<String, Zone> store = new ConcurrentHashMap<>();

    public List<Zone> findAll() {
        return List.copyOf(store.values());
    }

    public Zone findByName(String name) {
        return store.get(name);
    }

    public Zone save(Zone zone) {
        store.put(zone.name(), zone);
        return zone;
    }

    public void deleteByName(String name) {
        store.remove(name);
    }
}
