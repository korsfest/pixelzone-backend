package com.pixelzone.msjuegos.service;

import com.pixelzone.msjuegos.model.Juego;
import com.pixelzone.msjuegos.repository.JuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JuegoService {

    @Autowired
    private JuegoRepository juegoRepository;

    public List<Juego> obtenerTodos() {
        return juegoRepository.findAll();
    }

    public Optional<Juego> obtenerPorId(Long id) {
        return juegoRepository.findById(id);
    }

    public Juego guardarJuego(Juego juego) {
        return juegoRepository.save(juego);
    }

    public Juego actualizarJuego(Long id, Juego juegoActualizado) {
        return juegoRepository.findById(id).map(juego -> {
            juego.setTitulo(juegoActualizado.getTitulo());
            juego.setDescripcion(juegoActualizado.getDescripcion());
            juego.setPrecio(juegoActualizado.getPrecio());
            juego.setImagenUrl(juegoActualizado.getImagenUrl());
            juego.setCategoria(juegoActualizado.getCategoria());
            juego.setStock(juegoActualizado.getStock());
            return juegoRepository.save(juego);
        }).orElseThrow(() -> new RuntimeException("Juego no encontrado con id: " + id));
    }

    public void eliminarJuego(Long id) {
        juegoRepository.deleteById(id);
    }
}