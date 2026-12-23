package com.itsqmet.empresarial;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CredencialService {

    private final CredencialRepository credencialRepository;
    private final EmpleadoRepository empleadoRepository;

    public CredencialService(CredencialRepository credencialRepository, EmpleadoRepository empleadoRepository) {
        this.credencialRepository = credencialRepository;
        this.empleadoRepository = empleadoRepository;
    }

    public List<CredencialResponse> listarTodas() {
        return credencialRepository.findAll().stream().map(CredencialResponse::desdeEntidad).toList();
    }

    public CredencialResponse buscarPorId(Long id) {
        Credencial c = credencialRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Credencial " + id + " no encontrada"));
        return CredencialResponse.desdeEntidad(c);
    }

    @Transactional
    public CredencialResponse crear(CredencialRequest req) {
        String codigo = req.codigoTarjeta().trim();
        if (credencialRepository.existsByCodigoTarjetaIgnoreCase(codigo)) {
            throw new ConflictoNegocioException("Ya existe una credencial con el codigo '" + codigo + "'");
        }
        Empleado emp = empleadoRepository.findById(req.empleadoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Empleado " + req.empleadoId() + " no encontrado"));
        if (credencialRepository.existsByEmpleadoId(emp.getId())) {
            throw new ConflictoNegocioException("El empleado " + emp.getId() + " ya tiene una credencial asignada");
        }
        return CredencialResponse.desdeEntidad(
                credencialRepository.save(new Credencial(codigo, req.nivelAcceso().trim(), req.activa(), emp))
        );
    }

    @Transactional
    public CredencialResponse actualizar(Long id, CredencialRequest req) {
        Credencial c = credencialRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Credencial " + id + " no encontrada"));
        String codigo = req.codigoTarjeta().trim();
        if (!c.getCodigoTarjeta().equalsIgnoreCase(codigo) && credencialRepository.existsByCodigoTarjetaIgnoreCase(codigo)) {
            throw new ConflictoNegocioException("Ya existe una credencial con el codigo '" + codigo + "'");
        }
        Empleado emp = empleadoRepository.findById(req.empleadoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Empleado " + req.empleadoId() + " no encontrado"));
        if (!c.getEmpleado().getId().equals(emp.getId()) && credencialRepository.existsByEmpleadoId(emp.getId())) {
            throw new ConflictoNegocioException("El empleado " + emp.getId() + " ya tiene una credencial asignada");
        }
        c.setCodigoTarjeta(codigo);
        c.setNivelAcceso(req.nivelAcceso().trim());
        c.setActiva(req.activa() != null ? req.activa() : true);
        c.setEmpleado(emp);
        return CredencialResponse.desdeEntidad(credencialRepository.save(c));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!credencialRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Credencial " + id + " no encontrada");
        }
        credencialRepository.deleteById(id);
    }
}
