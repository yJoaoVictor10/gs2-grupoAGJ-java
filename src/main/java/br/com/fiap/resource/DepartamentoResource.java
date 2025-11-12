package br.com.fiap.resource;

import br.com.fiap.bo.DepartamentoBO;
import br.com.fiap.to.DepartamentoTO;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;

@Path("/departamento")
public class DepartamentoResource {
    private DepartamentoBO departamentoBO = new DepartamentoBO();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll(){
        ArrayList<DepartamentoTO> resultado = departamentoBO.findAll();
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
    @Path("/{id_departamento}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response findById(@PathParam("id_departamento") Long id_departamento){
        DepartamentoTO resultado = departamentoBO.findById(id_departamento);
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
    public Response save(@Valid DepartamentoTO departamento){
        DepartamentoTO resultado = departamentoBO.save(departamento);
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
    @Path("/{id_departamento}")
    public Response delete(@PathParam("id_departamento") Long id_departamento){
        boolean resultado = departamentoBO.delete(id_departamento);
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
    @Path("/{id_departamento}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response update(@Valid DepartamentoTO departamento, @PathParam("id_departamento") Long id_departamento){
        departamento.setId_departamento(id_departamento);
        DepartamentoTO resultado = departamentoBO.update(departamento);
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
