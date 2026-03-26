package com.andresmarnez.tournamentmanagementservice.exception.mapper;

import com.andresmarnez.tournamentmanagementservice.exception.service.NotFoundServiceException;
import com.andresmarnez.tournamentmanagementserviceapi.exception.AuthResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.exception.CardResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.exception.DeckResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.exception.PodResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.exception.RoundResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.exception.StandingsResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.exception.TournamentResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.exception.TournamentManagementServiceException;
import com.andresmarnez.tournamentmanagementserviceapi.exception.UserResourceException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.Map;

@Provider
public class ResourceExceptionMapper implements ExceptionMapper<TournamentManagementServiceException> {

    @Override
    public Response toResponse(TournamentManagementServiceException exception) {
        Response.Status status = resolveStatus(exception);
        Map<String, String> body = Map.of(
                "errorType", exception.getErrorType().name(),
                "message", exception.getCause() != null ? exception.getCause().getMessage() : "An error occurred"
        );
        return Response.status(status)
                .type(MediaType.APPLICATION_JSON)
                .entity(body)
                .build();
    }

    private Response.Status resolveStatus(TournamentManagementServiceException ex) {
        Throwable cause = ex.getCause();
        if (cause instanceof NotFoundServiceException) {
            return Response.Status.NOT_FOUND;
        }
        return switch (ex.getErrorType()) {
            case VALIDATION_ERROR -> Response.Status.BAD_REQUEST;
            case INTEGRITY_ERROR  -> Response.Status.CONFLICT;
            default               -> Response.Status.INTERNAL_SERVER_ERROR;
        };
    }
}
