package com.pixelzone.msjuegos.controller;

import com.pixelzone.msjuegos.model.Juego;
import com.pixelzone.msjuegos.service.JuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/juegos")
@CrossOrigin(origins = "*")
public class JuegoController {

    @Autowired
    private JuegoService juegoService;

    @GetMapping
    public ResponseEntity<List<Juego>> listarJuegos() {
        return new ResponseEntity<>(juegoService.obtenerTodos(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Juego> obtenerJuego(@PathVariable Long id) {
        return juegoService.obtenerPorId(id)
                .map(juego -> new ResponseEntity<>(juego, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Juego> crearJuego(@RequestBody Juego juego) {
        Juego nuevoJuego = juegoService.guardarJuego(juego);
        return new ResponseEntity<>(nuevoJuego, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Juego> actualizarJuego(@PathVariable Long id, @RequestBody Juego juego) {
        try {
            Juego actualizado = juegoService.actualizarJuego(id, juego);
            return new ResponseEntity<>(actualizado, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarJuego(@PathVariable Long id) {
        if (juegoService.obtenerPorId(id).isPresent()) {
            juegoService.eliminarJuego(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}