package com.example.gamingplatform.service;

import com.example.gamingplatform.model.Game;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GameService {

    private List<Game> games = new ArrayList<>();

    // Add new game
    public Game addGame(Game game) {
        for (Game g : games) {
            if (g.getId().equals(game.getId())) {
                throw new RuntimeException("Game with this ID already exists");
            }
        }
        games.add(game);
        return game;
    }

    // Get game by ID
    public Game getGameById(int id) {
        return games.stream()
                .filter(game -> game.getId() == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Game not found"));
    }
}
