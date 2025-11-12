package br.com.fiap.resource;

import br.com.fiap.bo.EmpregadoBO;
import br.com.fiap.to.EmpregadoTO;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;

@Path("/empregado")
public class EmpregadoResource {
    private EmpregadoBO empregadoBO = new EmpregadoBO();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll(){
        ArrayList<EmpregadoTO> resultado = empregadoBO.findAll();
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
    @Path("/{id_empregado}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response findByCodigo(@PathParam("id_empregado") Long id_empregado){
        EmpregadoTO resultado = empregadoBO.findById(id_empregado);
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
    public Response save(@Valid EmpregadoTO empregado){
        EmpregadoTO resultado = empregadoBO.save(empregado);
                Response.ResponseBuilder response = null;
                if(resultado != null){
                    response = Response.created(null); // 201 - CREATED
                }else{
                    response = Response.status(400); // 400 - BAD REQUEST
                }
                response.entity(resultado);
                return response.build();
    }

    @DELETE
    @Path("/{id_empregado}")
    public Response delete(@PathParam("id_empregado") Long id_empregado){
        boolean resultado = empregadoBO.delete(id_empregado);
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
    @Path("/{id_empregado}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response update(@Valid EmpregadoTO empregado, @PathParam("id_empregado") Long id_empregado){
        empregado.setId_empregado(id_empregado);
        EmpregadoTO resultado = empregadoBO.update(empregado);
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
