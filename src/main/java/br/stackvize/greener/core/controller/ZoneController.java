package br.stackvize.greener.core.controller;

import br.stackvize.greener.core.domain.Zone;
import br.stackvize.greener.core.service.ZoneService;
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

import java.util.List;

@RestController
@RequestMapping("/zones")
public class ZoneController {

    private final ZoneService zoneService;

    public ZoneController(ZoneService zoneService) {
        this.zoneService = zoneService;
    }

    @GetMapping
    public List<Zone> listAll() {
        return zoneService.listAll();
    }

    @GetMapping("/{name}")
    public ResponseEntity<Zone> getByName(@PathVariable String name) {
        Zone zone = zoneService.getByName(name);
        if (zone == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(zone);
    }

    @PostMapping
    public ResponseEntity<Zone> create(@RequestBody Zone zone) {
        Zone created = zoneService.create(zone);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{name}")
    public ResponseEntity<Zone> update(@PathVariable String name, @RequestBody Zone zone) {
        try {
            Zone updated = zoneService.update(name, zone);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<Void> delete(@PathVariable String name) {
        zoneService.delete(name);
        return ResponseEntity.noContent().build();
    }
}