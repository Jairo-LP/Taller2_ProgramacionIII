package com.istqmet.empresarial;

import com.itsqmet.empresarial.DepartamentoRepository;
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
        return departamentoRepository.finAll().stream().map(DepartamentoResponse::desdeEntidad).toList();
    }

    public DepartamentoResponse buscarPorId(Long id) {
        Departamento d = departamentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Departamento" + id + "no encontrado"));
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
    public DepartementoResponse actualizar(Long id, DepartamentoRequest req){
        Departamento d = departamentoRepository.findBy(id)
                .orElseTrow(() -> new RecursoNoEncontradoException("Departamento" + id + "no encontrado"));
        String nombre = req.nombre().trim();
        if(!d.getNombre().equalsIgnoreCase(nombre)&&departamentoRepository.existsByNombreIgnoreCase(nombre)){
            throw new ConflictoNegocionException("Ya existe un departamento con el nombre '" + nombre + "'");
        }
        d.setNombre(nombre);
        d.setUbicacion(req.ubicacion());
        return DepartamentoResponse.desdeEntidad(departamentoRepository.save(d);
    }

    @Transactional
    public void eliminar(Long id){
        if(!departamentoRepository.existesById(id)){
            throw new RecursoNoEcnontradoException ("Departamento" + id + "no ecnontrodo");
        }
        departamentoRepository.deleteById(id);
    }

}
