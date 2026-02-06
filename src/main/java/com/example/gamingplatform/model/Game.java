package com.example.gamingplatform.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Game {

    @NotNull(message = "Game ID cannot be null")
    private Integer id;

    @NotBlank(message = "Game name cannot be empty")
    private String name;

    @NotBlank(message = "Game description cannot be empty")
    private String description;

    private String genre;
    private double price;

    public Game() {}

    public Game(Integer id, String name, String description, String genre, double price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.genre = genre;
        this.price = price;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
