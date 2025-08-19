package com.academy.identity.api;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.security.Principal;
import java.util.Map;

@Path("/")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    @GET @Path("api/hello")
    public String helloWorld(){
        return "hello World!";
    }

}
