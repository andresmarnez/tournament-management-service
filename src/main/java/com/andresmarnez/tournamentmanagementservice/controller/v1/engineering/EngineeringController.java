package com.andresmarnez.tournamentmanagementservice.controller.v1.engineering;

import com.andresmarnez.tournamentmanagementserviceapi.exception.CardResourceException;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import org.springframework.stereotype.Controller;

@Controller
@Path("/engineering")
public class EngineeringController {

    @GET
    @Path("/ping")
    @Produces({"application/json"})
    public String ping() throws CardResourceException{
        return "pong";
    }

}
