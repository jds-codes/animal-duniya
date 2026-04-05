package com.animalduniya.animalduniya.model;

public class Animal {
    private final int id;
    private final String name;
    private final String species;
    private final String description;
    private final String habitat;
    private final String imagePath;

    public Animal(final int id, final String name, final String species, final String description, final String habitat, final String imagePath) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.description = description;
        this.habitat = habitat;
        this.imagePath = imagePath;
    }

    // নিচের এই Getters গুলো অবশ্যই লাগবে
    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecies() { return species; }
    public String getDescription() { return description; }
    public String getHabitat() { return habitat; }
    public String getImagePath() { return imagePath; }
}