package org.acme;

<<<<<<< HEAD

import jakarta.ws.rs.Path;

import jakarta.transaction.Transactional;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import javax.xml.transform.Result;
=======
import com.arjuna.ats.internal.jdbc.drivers.modifiers.list;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

>>>>>>> c910baf22e0015e2c8761bccf802e27725a2d46b
import java.util.List;

@Path("/hello")
public class GreetingResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public MyEntity hello() {
<<<<<<< HEAD
        return new MyEntity("Hello from Quarkus REST");
=======
        return new MyEntity("Hello RESTEasy");
>>>>>>> c910baf22e0015e2c8761bccf802e27725a2d46b
    }

    @GET
    @Path("/GetAll")
    @Produces(MediaType.APPLICATION_JSON)
<<<<<<< HEAD
    public List<MyEntity> GetAll(){
        return MyEntity.listAll();
    }

    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response GetById(@PathParam("id") int id){

        var entity = MyEntity.findById(id);
        if(entity == null)
            return Response
                    .status(Response.Status.NOT_FOUND).build();

        return Response.ok(entity).build();
    }

    @POST
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    public Response insertEntity(MyEntity entity){
        MyEntity.persist(entity);
        return Response.status(Response.Status.CREATED)
                .entity(entity).build();
    }

    @DELETE
    @Path("{id}")
    @Transactional
    public void delete(@PathParam("id") int id){
        MyEntity.deleteById(id);
    }


}
=======
    public List <MyEntity> GetAll(){
        return MyEntity.listAll();
    }
    @POST
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    public void insertEntity(MyEntity entity){
        MyEntity.persist(entity);
    }
@DELETE
    @Path("{ID}")
    @Transactional
    public void Delete(@PathParam("ID")int ID){
        MyEntity.deleteById(ID);
}
    @GET
    @Path("{ID}")
    @Produces(MediaType.APPLICATION_JSON)
    public MyEntity getById(@PathParam("ID") int ID ){
        return MyEntity.findById(ID);
    }
}
>>>>>>> c910baf22e0015e2c8761bccf802e27725a2d46b
