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
    private EmpresarialResponsitory empresarialResponsitory;

    @InjectMocks
    private EmpresarialService empresarialService;

    @Test
    void crearDepartamentoRetornaRespuesta() {
        DepartamentoRequest req = new DepartamentoRequest("Tecnologia", "Piso 3");
        Departamento saved = new Departamento("Tecnologia", "Piso 3");
        saved.setId(1L);
        when(EmpresarialRepository.existsByNombreIgnoreCase("Tecnologia")).thenReturn(false);
        when(EmpresarialRepository.save(any(Departamento.class))).thenReturn(saved);

        DepartamentoResponse res = EmpresarialService.crear(req);
        assertEquals(1L, res.id());
        assertEquals("Tecnologia", res.nombre());
    }

    @Test
    void buscarPorIdNoExistenteLanzaExcepcion() {
        when(EmpresarialRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RecursoNoEncontradoException.class, () -> EmpresarialService.buscarPorId(99L));
    }
}
