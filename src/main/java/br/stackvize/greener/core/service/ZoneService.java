package br.stackvize.greener.core.service;

import br.stackvize.greener.core.domain.Zone;
import br.stackvize.greener.core.repository.ZoneRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZoneService {

    private final ZoneRepository zoneRepository;

    public ZoneService(ZoneRepository zoneRepository) {
        this.zoneRepository = zoneRepository;
    }

    public List<Zone> listAll() {
        return zoneRepository.findAll();
    }

    public Zone getByName(String name) {
        return zoneRepository.findByName(name);
    }

    public Zone create(Zone zone) {
        // Validation via record constructor
        return zoneRepository.save(zone);
    }

    public Zone update(String name, Zone updated) {
        Zone existing = zoneRepository.findByName(name);
        if (existing == null) {
            throw new IllegalArgumentException("Zone not found: " + name);
        }
        // Keep the original name from the path, use updated values
        Zone merged = new Zone(name, updated.carbonIntensity());
        return zoneRepository.save(merged);
    }

    public void delete(String name) {
        zoneRepository.deleteByName(name);
    }
}