package com.istqmet.empresarial;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional(readOnly = true)
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;
    private final DepartamentoRepository departamentoRepository;
    private final ProyectoRepository proyectoRepository;

    public EmpleadoService(EmpleadoRepository empleadoRepository,
                           DepartamentoRepository departamentoRepository,
                           ProyectoRepository proyectoRepository) {
        this.empleadoRepository = empleadoRepository;
        this.departamentoRepository = departamentoRepository;
        this.proyectoRepository = proyectoRepository;
    }

    public List<EmpleadoResponse> listarTodos() {
        return empleadoRepository.findAllConRelaciones().stream().map(EmpleadoResponse::desdeEntidad).toList();
    }

    public EmpleadoResponse buscarPorId(Long id) {
        Empleado e = empleadoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Empleado " + id + " no encontrado"));
        return EmpleadoResponse.desdeEntidad(e);
    }

    @Transactional
    public EmpleadoResponse crear(EmpleadoRequest req) {
        Departamento dep = departamentoRepository.findById(req.departamentoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Departamento " + req.departamentoId() + " no encontrado"));
        Empleado emp = new Empleado(req.nombre().trim(), req.apellido().trim(), req.cargo().trim(), req.salario(), dep);
        emp.setProyectos(resolverProyectos(req.proyectoIds()));
        return EmpleadoResponse.desdeEntidad(empleadoRepository.save(emp));
    }

    @Transactional
    public EmpleadoResponse actualizar(Long id, EmpleadoRequest req) {
        Empleado e = empleadoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Empleado " + id + " no encontrado"));
        Departamento dep = departamentoRepository.findById(req.departamentoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Departamento " + req.departamentoId() + " no encontrado"));
        e.setNombre(req.nombre().trim());
        e.setApellido(req.apellido().trim());
        e.setCargo(req.cargo().trim());
        e.setSalario(req.salario());
        e.setDepartamento(dep);
        e.setProyectos(resolverProyectos(req.proyectoIds()));
        return EmpleadoResponse.desdeEntidad(empleadoRepository.save(e));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!empleadoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Empleado " + id + " no encontrado");
        }
        empleadoRepository.deleteById(id);
    }

    private Set<Proyecto> resolverProyectos(List<Long> ids) {
        Set<Proyecto> res = new HashSet<>();
        if (ids != null) {
            for (Long pId : ids) {
                Proyecto p = proyectoRepository.findById(pId)
                        .orElseThrow(() -> new RecursoNoEncontradoException("Proyecto " + pId + " no encontrado"));
                res.add(p);
            }
        }
        return res;
    }
}
