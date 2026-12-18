package com.ob.bachatgat.controllers;

import com.ob.bachatgat.entitys.Roles;
import com.ob.bachatgat.services.RolesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RolesController {

    private final RolesService rolesService;

    public RolesController(RolesService rolesService) {
        this.rolesService = rolesService;
    }

    @GetMapping
    public ResponseEntity<List<Roles>> findAll() {
        return ResponseEntity.ok(rolesService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Roles> findById(@PathVariable Long id) {
        return rolesService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Roles> create(@RequestBody Roles roles) {
        return ResponseEntity.status(HttpStatus.CREATED).body(rolesService.create(roles));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Roles> update(@PathVariable Long id, @RequestBody Roles roles) {
        if (rolesService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(rolesService.update(id, roles));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (rolesService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        rolesService.delete(id);
        return ResponseEntity.noContent().build();
    }
}