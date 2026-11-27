package at.htl.lostfound.service;

import at.htl.lostfound.model.FoundItem;
import at.htl.lostfound.repository.FoundItemRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class FoundItemService {

    private final FoundItemRepository repository;

    @Inject
    public FoundItemService(FoundItemRepository repository) {
        this.repository = repository;
    }

    public List<FoundItem> list(String category) {
        return category == null || category.isBlank()
                ? repository.findAll()
                : repository.findByCategory(category);
    }

    public FoundItem get(long id) {
        return repository.findById(id).orElseThrow(() -> new ItemNotFoundException(id));
    }

    public FoundItem create(FoundItem item) {
        FoundItem newItem = new FoundItem(null, item.description(), item.category(), item.floor(), null);
        return repository.save(newItem).orElseThrow();
    }

    public FoundItem claim(long id, String owner) {
        FoundItem item = get(id);
        if (item.claimedBy() != null) {
            throw new AlreadyClaimedException(id);
        }
        return repository.save(item.withClaimedBy(owner)).orElseThrow();
    }
}