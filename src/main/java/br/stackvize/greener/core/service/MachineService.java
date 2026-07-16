package br.stackvize.greener.core.service;

import br.stackvize.greener.core.domain.Machine;
import br.stackvize.greener.core.domain.Zone;
import br.stackvize.greener.core.repository.MachineRepository;
import br.stackvize.greener.core.repository.ZoneRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MachineService {

    private final MachineRepository machineRepository;
    private final ZoneRepository zoneRepository;

    public MachineService(MachineRepository machineRepository, ZoneRepository zoneRepository) {
        this.machineRepository = machineRepository;
        this.zoneRepository = zoneRepository;
    }

    public List<Machine> listAll() {
        return machineRepository.findAll();
    }

    public Machine getByServerName(String serverName) {
        return machineRepository.findByServerName(serverName);
    }

    public Machine create(Machine machine) {
        // Verify referenced Zone exists
        Zone zone = zoneRepository.findByName(machine.zone().name());
        if (zone == null) {
            throw new IllegalArgumentException("Referenced zone not found: " + machine.zone().name());
        }
        // Rebuild with the resolved zone to ensure consistency
        Machine resolved = new Machine(machine.serverName(), zone, machine.maxWatts(), machine.idleWatts(), machine.ramWattsPerGb());
        return machineRepository.save(resolved);
    }

    public Machine update(String serverName, Machine updated) {
        Machine existing = machineRepository.findByServerName(serverName);
        if (existing == null) {
            throw new IllegalArgumentException("Machine not found: " + serverName);
        }
        Zone zone = zoneRepository.findByName(updated.zone().name());
        if (zone == null) {
            throw new IllegalArgumentException("Referenced zone not found: " + updated.zone().name());
        }
        Machine merged = new Machine(serverName, zone, updated.maxWatts(), updated.idleWatts(), updated.ramWattsPerGb());
        return machineRepository.save(merged);
    }

    public void delete(String serverName) {
        machineRepository.deleteByServerName(serverName);
    }
}