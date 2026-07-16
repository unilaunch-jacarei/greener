package br.stackvize.greener.core.controller;

import br.stackvize.greener.core.domain.Machine;
import br.stackvize.greener.core.service.MachineService;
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
@RequestMapping("/machines")
public class MachineController {

    private final MachineService machineService;

    public MachineController(MachineService machineService) {
        this.machineService = machineService;
    }

    @GetMapping
    public List<Machine> listAll() {
        return machineService.listAll();
    }

    @GetMapping("/{serverName}")
    public ResponseEntity<Machine> getByServerName(@PathVariable String serverName) {
        Machine machine = machineService.getByServerName(serverName);
        if (machine == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(machine);
    }

    @PostMapping
    public ResponseEntity<Machine> create(@RequestBody Machine machine) {
        try {
            Machine created = machineService.create(machine);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{serverName}")
    public ResponseEntity<Machine> update(@PathVariable String serverName, @RequestBody Machine machine) {
        try {
            Machine updated = machineService.update(serverName, machine);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{serverName}")
    public ResponseEntity<Void> delete(@PathVariable String serverName) {
        machineService.delete(serverName);
        return ResponseEntity.noContent().build();
    }
}