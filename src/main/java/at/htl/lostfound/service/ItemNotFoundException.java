package at.htl.lostfound.service;

public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(long id) {
        super("Item " + id + " not found");
    }
}