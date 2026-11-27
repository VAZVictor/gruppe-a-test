package at.htl.lostfound.boundary;

import at.htl.lostfound.service.AlreadyClaimedException;
import at.htl.lostfound.service.ItemNotFoundException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.RestResponse;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

@ApplicationScoped
public class ErrorHandlers {

    @ServerExceptionMapper
    RestResponse<ErrorDto> mapItemNotFound(ItemNotFoundException exception) {
        return RestResponse.status(Response.Status.NOT_FOUND, new ErrorDto(exception.getMessage()));
    }

    @ServerExceptionMapper
    RestResponse<ErrorDto> mapAlreadyClaimed(AlreadyClaimedException exception) {
        return RestResponse.status(Response.Status.CONFLICT, new ErrorDto(exception.getMessage()));
    }
}