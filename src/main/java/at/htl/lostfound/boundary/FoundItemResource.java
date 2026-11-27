package at.htl.lostfound.boundary;

import at.htl.lostfound.model.ClaimRequest;
import at.htl.lostfound.model.FoundItem;
import at.htl.lostfound.service.FoundItemService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.net.URI;

@Path("/items")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@ApplicationScoped
public class FoundItemResource {

    private final FoundItemService service;

    @Inject
    public FoundItemResource(FoundItemService service) {
        this.service = service;
    }

    @GET
    public List<FoundItem> list(@QueryParam("category") String category) {
        return service.list(category);
    }

    @GET
    @Path("/{id}")
    public FoundItem get(@PathParam("id") long id) {
        return service.get(id);
    }

    @POST
    public Response create(@Valid FoundItem item) {
        FoundItem created = service.create(item);
        return Response.created(URI.create("/items/" + created.id()))
                .entity(created)
                .build();
    }

    @POST
    @Path("/{id}/claim")
    public FoundItem claim(@PathParam("id") long id, @Valid ClaimRequest request) {
        return service.claim(id, request.owner());
    }

}