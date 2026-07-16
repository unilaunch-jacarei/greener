package br.stackvize.greener.core.service;

import br.stackvize.greener.core.domain.App;
import br.stackvize.greener.core.domain.Machine;
import br.stackvize.greener.core.repository.AppRepository;
import br.stackvize.greener.core.repository.MachineRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AppService {

    private final AppRepository appRepository;
    private final MachineRepository machineRepository;

    public AppService(AppRepository appRepository, MachineRepository machineRepository) {
        this.appRepository = appRepository;
        this.machineRepository = machineRepository;
    }

    public List<App> listAll() {
        return appRepository.findAll();
    }

    public App getByInstanceId(UUID instanceId) {
        return appRepository.findByInstanceId(instanceId);
    }

    public App create(App app) {
        // Verify referenced Machine exists
        Machine machine = machineRepository.findByServerName(app.machine().serverName());
        if (machine == null) {
            throw new IllegalArgumentException("Referenced machine not found: " + app.machine().serverName());
        }
        App resolved = new App(app.appName(), machine, app.instanceId());
        return appRepository.save(resolved);
    }

    public App update(UUID instanceId, App updated) {
        App existing = appRepository.findByInstanceId(instanceId);
        if (existing == null) {
            throw new IllegalArgumentException("App not found: " + instanceId);
        }
        Machine machine = machineRepository.findByServerName(updated.machine().serverName());
        if (machine == null) {
            throw new IllegalArgumentException("Referenced machine not found: " + updated.machine().serverName());
        }
        App merged = new App(updated.appName(), machine, instanceId);
        return appRepository.save(merged);
    }

    public void delete(UUID instanceId) {
        appRepository.deleteByInstanceId(instanceId);
    }
}