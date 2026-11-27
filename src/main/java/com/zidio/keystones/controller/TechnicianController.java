
package com.zidio.keystones.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.zidio.keystones.entity.Technician;
import com.zidio.keystones.service.TechnicianService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/technician")
@RequiredArgsConstructor
public class TechnicianController {

    private final TechnicianService technicianService;

    @PostMapping("/create")
    public ResponseEntity<Technician> createTechnician(
            @RequestBody Technician technician) {
        return ResponseEntity.ok(
            technicianService.createTechnician(technician));
    }
@GetMapping("/getTechnician/{id}")
public ResponseEntity<Technician> getTechnician(@PathVariable Long id) {
    return ResponseEntity.ok(technicianService.getTechnician(id));
}

    @GetMapping("/all")
    public ResponseEntity<List<Technician>> getAllTechnician() {
        return ResponseEntity.ok(
            technicianService.getAllTechnician());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Technician> update(
            @PathVariable Long id,
            @RequestBody Technician technician) {
        return ResponseEntity.ok(
            technicianService.updateTechnician(id, technician));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        technicianService.deleteTechnician(id);
        return ResponseEntity.ok("Technician deleted successfully");
    }
}
