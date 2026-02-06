package com.example.gamingplatform.controller;

import com.example.gamingplatform.model.Game;
import com.example.gamingplatform.service.GameService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    // Add a new game
    @PostMapping
    public ResponseEntity<?> addGame(@Valid @RequestBody Game game) {
        return ResponseEntity.ok(gameService.addGame(game));
    }

    // Get game by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getGameById(@PathVariable int id) {
        return ResponseEntity.ok(gameService.getGameById(id));
    }
}
