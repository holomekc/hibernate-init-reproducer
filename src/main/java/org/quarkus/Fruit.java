package org.quarkus;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Fruit implements Serializable {
    @Id
    private int id;

    private String name = "Banana";

    public int getId() {
        return id;
    }

    public Fruit setId(final int id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public Fruit setName(final String name) {
        this.name = name;
        return this;
    }
}
