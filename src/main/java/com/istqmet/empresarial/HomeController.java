package com.itsqmet.empresarial;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/api/status")
    public Map<String, String> estado() {
        return Map.of(
                "aplicacion", "empresarial",
                "estado", "activo",
                "apiDepartamentos", "/api/departamentos",
                "apiEmpleados", "/api/empleados",
                "apiCredenciales", "/api/credenciales",
                "apiProyectos", "/api/proyectos",
                "reportePdf", "/api/reportes/empleados-pdf"
        );
    }
}
