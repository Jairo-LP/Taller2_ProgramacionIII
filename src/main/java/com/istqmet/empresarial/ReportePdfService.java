package com.istqmet.empresarial;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReportePdfService {

    private final EmpleadoRepository empleadoRepository;

    public ReportePdfService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    public byte[] generarReporteEmpleadosPdf() {
        List<Empleado> empleados = empleadoRepository.findAllConRelaciones();
        StringBuilder contenido = new StringBuilder();
        contenido.append("BT /F1 14 Tf 50 790 Td (Reporte de Empleados) Tj ET\n");
        int y = 765;
        for (Empleado e : empleados) {
            String linea = e.getId() + " - " + limpiar(e.getNombre()) + " " + limpiar(e.getApellido())
                    + " | " + limpiar(e.getCargo()) + " | " + e.getSalario()
                    + " | " + limpiar(e.getDepartamento() != null ? e.getDepartamento().getNombre() : "");
            contenido.append("BT /F1 10 Tf 50 ").append(y).append(" Td (")
                    .append(escape(linea)).append(") Tj ET\n");
            y -= 18;
            if (y < 50) {
                break;
            }
        }
        return construirPdf(contenido.toString());
    }

    private String limpiar(String texto) {
        if (texto == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (char c : texto.toCharArray()) {
            sb.append(c < 128 ? c : '?');
        }
        return sb.toString();
    }

    private String escape(String texto) {
        return texto.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)");
    }

    private byte[] construirPdf(String stream) {
        byte[] streamBytes = stream.getBytes(StandardCharsets.ISO_8859_1);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int[] offsets = new int[6];

        escribir(out, "%PDF-1.4\n");
        offsets[1] = out.size();
        escribir(out, "1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n");
        offsets[2] = out.size();
        escribir(out, "2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n");
        offsets[3] = out.size();
        escribir(out, "3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 842] "
                + "/Resources << /Font << /F1 4 0 R >> >> /Contents 5 0 R >>\nendobj\n");
        offsets[4] = out.size();
        escribir(out, "4 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>\nendobj\n");
        offsets[5] = out.size();
        escribir(out, "5 0 obj\n<< /Length " + streamBytes.length + " >>\nstream\n");
        out.write(streamBytes, 0, streamBytes.length);
        escribir(out, "\nendstream\nendobj\n");

        int xref = out.size();
        escribir(out, "xref\n0 6\n0000000000 65535 f \n");
        for (int i = 1; i <= 5; i++) {
            escribir(out, String.format("%010d 00000 n \n", offsets[i]));
        }
        escribir(out, "trailer\n<< /Size 6 /Root 1 0 R >>\nstartxref\n" + xref + "\n%%EOF\n");
        return out.toByteArray();
    }

    private void escribir(ByteArrayOutputStream out, String texto) {
        byte[] bytes = texto.getBytes(StandardCharsets.ISO_8859_1);
        out.write(bytes, 0, bytes.length);
    }
}
