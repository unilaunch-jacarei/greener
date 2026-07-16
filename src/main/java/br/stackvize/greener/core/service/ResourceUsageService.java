package br.stackvize.greener.core.service;

import br.stackvize.greener.core.domain.ResourceUsage;
import br.stackvize.greener.core.repository.ResourceUsageRepository;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class ResourceUsageService {

    private final ResourceUsageRepository resourceUsageRepository;

    public ResourceUsageService(ResourceUsageRepository resourceUsageRepository) {
        this.resourceUsageRepository = resourceUsageRepository;
    }

    public Map<UUID, ResourceUsage> listAll() {
        return resourceUsageRepository.findAll();
    }

    public ResourceUsage getById(UUID id) {
        return resourceUsageRepository.findById(id);
    }

    public UUID create(ResourceUsage resourceUsage) {
        // Validation via record constructor
        return resourceUsageRepository.save(resourceUsage);
    }

    public ResourceUsage update(UUID id, ResourceUsage updated) {
        ResourceUsage existing = resourceUsageRepository.findById(id);
        if (existing == null) {
            throw new IllegalArgumentException("ResourceUsage not found: " + id);
        }
        ResourceUsage merged = new ResourceUsage(updated.cpuUsage(), updated.ramUsage());
        resourceUsageRepository.save(id, merged);
        return merged;
    }

    public void delete(UUID id) {
        resourceUsageRepository.deleteById(id);
    }
}