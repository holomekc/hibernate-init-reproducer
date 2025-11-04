package org.quarkus;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import io.quarkus.hibernate.reactive.panache.common.WithTransaction;
import io.smallrye.mutiny.Uni;

@Path("/fruit")
@WithTransaction
public class FruitResource {

    @Inject
    FruitRepository repository;

    @POST
    @Produces(MediaType.TEXT_PLAIN)
    public Uni<String> createFruit() {
        return repository.persist(new Fruit().setId(0).setName("Apple")) //
                .onItem().transform(Fruit::getName);
    }

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public Uni<String> getFruit() {
        return repository.findById(0) //
                .onItem().transform(Fruit::getName);
    }
}
