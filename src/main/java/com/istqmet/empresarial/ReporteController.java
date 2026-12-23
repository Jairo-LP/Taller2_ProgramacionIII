package com.itsqmet.empresarial;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ReportePdfService reportePdfService;

    public ReporteController(ReportePdfService reportePdfService) {
        this.reportePdfService = reportePdfService;
    }

    @GetMapping("/empleados-pdf")
    public ResponseEntity<byte[]> descargarReporteEmpleados() {
        byte[] pdf = reportePdfService.generarReporteEmpleadosPdf();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=reporte_empleados.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
