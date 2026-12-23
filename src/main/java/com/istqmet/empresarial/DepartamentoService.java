package com.istqmet.empresarial;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional (readOnly = true)
public class DepartamentoService {
    private final DepartamentoRepository departamentoRepository;

    public DepartamentoService(DepartamentoRepository departamentoRepository) {
        this.departamentoRepository = departamentoRepository;
    }

    public List<DepartamentoResponse> listarTodos(){
        return departamentoRepository.findAll().stream().map(DepartamentoResponse::desdeEntidad).toList();
    }

    public DepartamentoResponse buscarPorId(Long id) {
        Departamento d = departamentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Departamento " + id + " no encontrado"));
        return DepartamentoResponse.desdeEntidad(d);
    }

    @Transactional
    public DepartamentoResponse crear(DepartamentoRequest req){
        String nombre = req.nombre().trim();
        if(departamentoRepository.existsByNombreIgnoreCase(nombre)){
            throw new ConflictoNegocioException("Ya existe un departamento con el nombre '" + nombre + "'");
        }
        return DepartamentoResponse.desdeEntidad(departamentoRepository.save(new Departamento(nombre, req.ubicacion())));
    }

    @Transactional
    public DepartamentoResponse actualizar(Long id, DepartamentoRequest req){
        Departamento d = departamentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Departamento " + id + " no encontrado"));
        String nombre = req.nombre().trim();
        if(!d.getNombre().equalsIgnoreCase(nombre)&&departamentoRepository.existsByNombreIgnoreCase(nombre)){
            throw new ConflictoNegocioException("Ya existe un departamento con el nombre '" + nombre + "'");
        }
        d.setNombre(nombre);
        d.setUbicacion(req.ubicacion());
        return DepartamentoResponse.desdeEntidad(departamentoRepository.save(d));
    }

    @Transactional
    public void eliminar(Long id){
        if(!departamentoRepository.existsById(id)){
            throw new RecursoNoEncontradoException("Departamento " + id + " no encontrado");
        }
        departamentoRepository.deleteById(id);
    }

}
