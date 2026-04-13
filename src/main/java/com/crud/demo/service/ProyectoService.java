package com.crud.demo.service;

import com.crud.demo.entity.Proyecto;
import org.springframework.stereotype.Service;
import com.crud.demo.repository.ProyectoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProyectoService {

    private final ProyectoRepository repository;

    // Inyección de dependencias por constructor
    public ProyectoService(ProyectoRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Proyecto guardarProyecto(Proyecto proyecto) {
        return repository.save(proyecto);
    }

    // READ (Todos)
    public List<Proyecto> obtenerTodos() {
        return repository.findAll();
    }

    // READ (Por ID)
    public Optional<Proyecto> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    // UPDATE
    public Proyecto actualizarProyecto(Long id, Proyecto proyectoActualizado) {
        return repository.findById(id)
                .map(proyecto -> {
                    proyecto.setNombre(proyectoActualizado.getNombre());
                    proyecto.setDescripcion(proyectoActualizado.getDescripcion());
                    return repository.save(proyecto);
                })
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado con el ID: " + id));
    }

    // DELETE
    public void eliminarProyecto(Long id) {
        repository.deleteById(id);
    }
}