package br.stackvize.greener.core.repository;

import br.stackvize.greener.core.domain.App;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class AppRepository {

    private final ConcurrentHashMap<UUID, App> store = new ConcurrentHashMap<>();

    public List<App> findAll() {
        return List.copyOf(store.values());
    }

    public App findByInstanceId(UUID instanceId) {
        return store.get(instanceId);
    }

    public App save(App app) {
        store.put(app.instanceId(), app);
        return app;
    }

    public void deleteByInstanceId(UUID instanceId) {
        store.remove(instanceId);
    }
}
