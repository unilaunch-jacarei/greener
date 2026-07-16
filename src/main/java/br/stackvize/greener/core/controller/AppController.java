package br.stackvize.greener.core.controller;

import br.stackvize.greener.core.domain.App;
import br.stackvize.greener.core.service.AppService;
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
import java.util.UUID;

@RestController
@RequestMapping("/apps")
public class AppController {

    private final AppService appService;

    public AppController(AppService appService) {
        this.appService = appService;
    }

    @GetMapping
    public List<App> listAll() {
        return appService.listAll();
    }

    @GetMapping("/{instanceId}")
    public ResponseEntity<App> getByInstanceId(@PathVariable UUID instanceId) {
        App app = appService.getByInstanceId(instanceId);
        if (app == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(app);
    }

    @PostMapping
    public ResponseEntity<App> create(@RequestBody App app) {
        try {
            App created = appService.create(app);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{instanceId}")
    public ResponseEntity<App> update(@PathVariable UUID instanceId, @RequestBody App app) {
        try {
            App updated = appService.update(instanceId, app);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{instanceId}")
    public ResponseEntity<Void> delete(@PathVariable UUID instanceId) {
        appService.delete(instanceId);
        return ResponseEntity.noContent().build();
    }
}