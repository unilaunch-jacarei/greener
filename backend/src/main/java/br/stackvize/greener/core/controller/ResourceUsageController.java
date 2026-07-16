package br.stackvize.greener.core.controller;

import br.stackvize.greener.core.domain.ResourceUsage;
import br.stackvize.greener.core.service.ResourceUsageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/resource-usages")
public class ResourceUsageController {

    private final ResourceUsageService resourceUsageService;

    public ResourceUsageController(ResourceUsageService resourceUsageService) {
        this.resourceUsageService = resourceUsageService;
    }

    @GetMapping
    public Map<UUID, ResourceUsage> listAll() {
        return resourceUsageService.listAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResourceUsage> getById(@PathVariable UUID id) {
        ResourceUsage resourceUsage = resourceUsageService.getById(id);
        if (resourceUsage == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(resourceUsage);
    }

    @PostMapping
    public ResponseEntity<UUID> create(@RequestBody ResourceUsage resourceUsage) {
        UUID id = resourceUsageService.create(resourceUsage);
        return ResponseEntity.status(HttpStatus.CREATED).body(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResourceUsage> update(@PathVariable UUID id, @RequestBody ResourceUsage resourceUsage) {
        try {
            ResourceUsage updated = resourceUsageService.update(id, resourceUsage);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        resourceUsageService.delete(id);
        return ResponseEntity.noContent().build();
    }
}