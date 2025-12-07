package com.app.GameVerse_games.controller;

import com.app.GameVerse_games.model.Juego;
import com.app.GameVerse_games.service.JuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/juegos")
public class JuegoController {

    @Autowired
    private JuegoService service;

    @GetMapping
    public List<Juego> listar() {
        return service.obtenerTodos();
    }

    @PostMapping
    public Juego guardar(@RequestBody Juego juego) {
        return service.guardarJuego(juego);
    }
}
