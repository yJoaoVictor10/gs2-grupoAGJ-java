package br.com.fiap.resource;

import br.com.fiap.bo.AlertaBemEstarBO;
import br.com.fiap.to.AlertaBemEstarTO;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;

@Path("/alerta")
public class AlertaBemEstarResource {
    private AlertaBemEstarBO alertaBemEstarBO = new AlertaBemEstarBO();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll(){
        ArrayList<AlertaBemEstarTO> resultado = alertaBemEstarBO.findAll();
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
    @Path("/{id_alerta}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response findById(@PathParam("id_alerta") Long id_alerta){
        AlertaBemEstarTO resultado = alertaBemEstarBO.findById(id_alerta);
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
    public Response save(@Valid AlertaBemEstarTO alerta){
        AlertaBemEstarTO resultado = alertaBemEstarBO.save(alerta);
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
    @Path("/{id_alerta}")
    public Response delete(@PathParam("id_alerta") Long id_alerta){
        boolean resultado = alertaBemEstarBO.delete(id_alerta);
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
    @Path("/{id_alerta}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response update(@Valid AlertaBemEstarTO alerta, @PathParam("id_alerta")Long id_alerta){
        alerta.setId_alerta(id_alerta);
        AlertaBemEstarTO resultado = alertaBemEstarBO.update(alerta);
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
