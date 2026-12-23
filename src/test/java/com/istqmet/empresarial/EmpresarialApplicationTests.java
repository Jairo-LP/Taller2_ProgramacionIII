package com.istqmet.empresarial;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmpresarialApplicationTests {

    @Mock
    private DepartamentoRepository departamentoRepository;

    @InjectMocks
    private DepartamentoService departamentoService;

    @Test
    void crearDepartamentoRetornaRespuesta() {
        DepartamentoRequest req = new DepartamentoRequest("Tecnologia", "Piso 3");
        Departamento saved = new Departamento("Tecnologia", "Piso 3");
        saved.setId(1L);
        when(departamentoRepository.existsByNombreIgnoreCase("Tecnologia")).thenReturn(false);
        when(departamentoRepository.save(any(Departamento.class))).thenReturn(saved);

        DepartamentoResponse res = departamentoService.crear(req);
        assertEquals(1L, res.id());
        assertEquals("Tecnologia", res.nombre());
    }

    @Test
    void buscarPorIdNoExistenteLanzaExcepcion() {
        when(departamentoRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RecursoNoEncontradoException.class, () -> departamentoService.buscarPorId(99L));
    }
}
