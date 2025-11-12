package br.com.fiap.resource;

import br.com.fiap.bo.RegistroHumorBO;
import br.com.fiap.to.RegistroHumorTO;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;

@Path("/humor")
public class RegistroHumorResource {
    private RegistroHumorBO registroHumorBO = new RegistroHumorBO();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll(){
        ArrayList<RegistroHumorTO> resultado = registroHumorBO.findAll();
        Response.ResponseBuilder response = null;
        if(resultado != null){
            response = Response.ok();
        }else{
            response = Response.status(404);
        }
        response.entity(resultado);
        return response.build();
    }

    @GET
    @Path("/{id_registro}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response findById(@PathParam("id_registro") Long id_registro){
        RegistroHumorTO resultado = registroHumorBO.findById(id_registro);
        Response.ResponseBuilder response = null;
        if(resultado != null){
            response = Response.ok();
        }else{
            response = Response.status(404);
        }
        response.entity(resultado);
        return response.build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response save(@Valid RegistroHumorTO registro){
        RegistroHumorTO resultado = registroHumorBO.save(registro);
        Response.ResponseBuilder response = null;
        if(resultado != null){
            response = Response.created(null);
        }else{
            response = Response.status(400);
        }
        response.entity(resultado);
        return response.build();
    }

    @DELETE
    @Path("/{id_registro}")
    public Response delete(@PathParam("id_registro") Long id_registro){
        boolean resultado = registroHumorBO.delete(id_registro);
        Response.ResponseBuilder response = null;
        if(resultado){
            response = Response.status(204);
        }else{
            response = Response.status(404);
        }
        response.entity(resultado);
        return response.build();
    }

    @PUT
    @Path("/{id_registro}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response update(@Valid RegistroHumorTO registro, @PathParam("id_registro") Long id_registro){
        registro.setId_registro(id_registro);
        RegistroHumorTO resultado = registroHumorBO.update(registro);
        Response.ResponseBuilder response = null;
        if(resultado != null){
            response = Response.created(null);
        }else{
            response = Response.status(400);
        }
        response.entity(resultado);
        return response.build();
    }
}
