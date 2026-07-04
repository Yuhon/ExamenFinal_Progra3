package com.itsqmet.examenfinal.controller;

import com.itsqmet.examenfinal.model.Consulta;
import com.itsqmet.examenfinal.service.ConsultaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/consultas")
@CrossOrigin("*")
public class ConsultaController {

    @Autowired
    private ConsultaService consultaService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<List<Consulta>> obtenerTodos(){
        List<Consulta> consultas = consultaService.obtenerTodo();
        return ResponseEntity.ok(consultas);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return consultaService.buscarporId(id)
                .map(consulta -> ResponseEntity.ok((Object) consulta))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Consulta con id " + id + " no encontrado")));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<?> crear(@Valid @RequestBody Consulta consulta, BindingResult result) {

        if (result.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage())
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
        }

        Consulta nuevo = consultaService.crearConsulta(consulta);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Consulta creada correctamente", "consulta", nuevo));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (consultaService.eliminar(id)) {
            return ResponseEntity.ok(Map.of("mensaje", "Consulta eliminada correctamente")); // 200
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Consulta con id " + id + " no encontrado")); // 404
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Consulta consulta,
            BindingResult result) {

        if (result.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage())
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
        }

        return consultaService.actualizar(id, consulta)
                .map(actualizado -> ResponseEntity.ok(
                        Map.of("mensaje", "Consulta actualizada correctamente", "venta", actualizado)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Consulta con id " + id + " no encontrada")));
    }


}
