package com.app.GameVerse_games.service;

import com.app.GameVerse_games.model.Juego;
import com.app.GameVerse_games.repository.JuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JuegoService {

    @Autowired
    private JuegoRepository repository;

    public List<Juego> obtenerTodos() {
        return repository.findAll();
    }

    public Juego guardarJuego(Juego juego) {
        return repository.save(juego);
    }
}