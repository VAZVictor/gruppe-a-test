package at.htl.lostfound.service;

public class AlreadyClaimedException extends RuntimeException {
    public AlreadyClaimedException(long id) {
        super("Item " + id + " is already claimed");
    }
}