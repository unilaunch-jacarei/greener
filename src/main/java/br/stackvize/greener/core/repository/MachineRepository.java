package br.stackvize.greener.core.repository;

import br.stackvize.greener.core.domain.Machine;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class MachineRepository {

    private final ConcurrentHashMap<String, Machine> store = new ConcurrentHashMap<>();

    public List<Machine> findAll() {
        return List.copyOf(store.values());
    }

    public Machine findByServerName(String serverName) {
        return store.get(serverName);
    }

    public Machine save(Machine machine) {
        store.put(machine.serverName(), machine);
        return machine;
    }

    public void deleteByServerName(String serverName) {
        store.remove(serverName);
    }
}
