package com.itsqmet.empresarial;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProyectoService {

    private final ProyectoRepository proyectoRepository;

    public ProyectoService(ProyectoRepository proyectoRepository) {
        this.proyectoRepository = proyectoRepository;
    }

    public List<ProyectoResponse> listarTodos() {
        return proyectoRepository.findAll().stream().map(ProyectoResponse::desdeEntidad).toList();
    }

    public ProyectoResponse buscarPorId(Long id) {
        Proyecto p = proyectoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Proyecto " + id + " no encontrado"));
        return ProyectoResponse.desdeEntidad(p);
    }

    @Transactional
    public ProyectoResponse crear(ProyectoRequest req) {
        String nombre = req.nombre().trim();
        if (proyectoRepository.existsByNombreIgnoreCase(nombre)) {
            throw new ConflictoNegocioException("Ya existe un proyecto con el nombre '" + nombre + "'");
        }
        return ProyectoResponse.desdeEntidad(proyectoRepository.save(new Proyecto(nombre, req.descripcion(), req.presupuesto())));
    }

    @Transactional
    public ProyectoResponse actualizar(Long id, ProyectoRequest req) {
        Proyecto p = proyectoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Proyecto " + id + " no encontrado"));
        String nombre = req.nombre().trim();
        if (!p.getNombre().equalsIgnoreCase(nombre) && proyectoRepository.existsByNombreIgnoreCase(nombre)) {
            throw new ConflictoNegocioException("Ya existe un proyecto con el nombre '" + nombre + "'");
        }
        p.setNombre(nombre);
        p.setDescripcion(req.descripcion());
        p.setPresupuesto(req.presupuesto());
        return ProyectoResponse.desdeEntidad(proyectoRepository.save(p));
    }

    @Transactional
    public void eliminar(Long id) {
        Proyecto p = proyectoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Proyecto " + id + " no encontrado"));
        for (Empleado e : p.getEmpleados()) {
            e.getProyectos().remove(p);
        }
        proyectoRepository.delete(p);
    }
}
