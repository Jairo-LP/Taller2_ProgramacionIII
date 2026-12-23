package com.istqmet.empresarial;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departamentos")
public class DepartamentoController {
    private final DepartamentoService departamentoService;
    public DepartamentoController(DepartamentoService departamentoService){
        this.departamentoService = departamentoService;
    }

    @GetMapping
    public ResponseEntity<List<DepartamentoResponse>> listar(){
        return ResponseEntity.ok(departamentoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartamentoResponse> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(departamentoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<DepartamentoResponse> crear(@Valid @RequestBody DepartamentoRequest req){
        return ResponseEntity.status(HttpStatus.CREATED).body(departamentoService.crear(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartamentoResponse> actualizar(@PathVariable Long id, @Valid @RequestBody DepartamentoRequest req){
        return ResponseEntity.ok(departamentoService.actualizar(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        departamentoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
