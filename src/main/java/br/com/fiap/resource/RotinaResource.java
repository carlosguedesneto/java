package br.com.fiap.resource;

import br.com.fiap.service.RotinaService;
import br.com.fiap.model.Rotina;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/rotinas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RotinaResource {

    @Inject
    RotinaService service;

    @GET
    public List<Rotina> listar(){
        return service.listar();
    }
}
