package com.itsqmet.empresarial;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/credenciales")
public class CredencialController {

    private final CredencialService credencialService;

    public CredencialController(CredencialService credencialService) {
        this.credencialService = credencialService;
    }

    @GetMapping
    public ResponseEntity<List<CredencialResponse>> listar() {
        return ResponseEntity.ok(credencialService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CredencialResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(credencialService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<CredencialResponse> crear(@Valid @RequestBody CredencialRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(credencialService.crear(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CredencialResponse> actualizar(@PathVariable Long id, @Valid @RequestBody CredencialRequest req) {
        return ResponseEntity.ok(credencialService.actualizar(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        credencialService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
