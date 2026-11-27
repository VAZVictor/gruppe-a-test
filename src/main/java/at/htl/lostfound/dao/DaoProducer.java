package at.htl.lostfound.dao;

import at.htl.lostfound.model.FoundItem;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;

@ApplicationScoped
public class DaoProducer {

    @Produces
    @ApplicationScoped
    Dao<FoundItem> foundItemDao() {
        return new InMemoryDao<>();
    }
}