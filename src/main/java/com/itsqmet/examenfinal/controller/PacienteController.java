package com.itsqmet.examenfinal.controller;

import com.itsqmet.examenfinal.model.Paciente;
import com.itsqmet.examenfinal.service.PacienteService;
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
@RequestMapping("/api/pacientes")
@CrossOrigin("*")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<List<Paciente>> obtenerTodos(){
        List<Paciente> pacientes = pacienteService.obtenerTodo();
        return ResponseEntity.ok(pacientes);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return pacienteService.buscarporId(id)
                .map(paciente -> ResponseEntity.ok((Object) paciente))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Paciente con id " + id + " no encontrado")));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<?> crear(@Valid @RequestBody Paciente paciente, BindingResult result) {

        if (result.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage())
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
        }

        Paciente nuevo = pacienteService.crearPaciente(paciente);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensaje", "Paciente creado correctamente", "paciente", nuevo));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (pacienteService.eliminar(id)) {
            return ResponseEntity.ok(Map.of("mensaje", "Paciente eliminado correctamente")); // 200
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Paciente con id " + id + " no encontrado")); // 404
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Paciente paciente,
            BindingResult result) {

        if (result.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            result.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage())
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
        }

        return pacienteService.actualizar(id, paciente)
                .map(actualizado -> ResponseEntity.ok(
                        Map.of("mensaje", "Paciente actualizado correctamente", "Paciente", actualizado)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Paciente con id " + id + " no encontrada")));
    }

    ///////////////////////

    @GetMapping("/buscar")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<List<Paciente>> buscarPorNombre(@RequestParam String nombre){

        return ResponseEntity.ok(pacienteService.buscarPorNombre(nombre));
    }

}
