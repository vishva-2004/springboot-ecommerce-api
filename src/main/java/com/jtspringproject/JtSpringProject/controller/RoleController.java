package com.jtspringproject.JtSpringProject.controller;

import com.jtspringproject.JtSpringProject.entity.Role;
import com.jtspringproject.JtSpringProject.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @PostMapping
    public Role save(@RequestBody Role role) {
        return roleService.save(role);
    }

    @GetMapping
    public List<Role> getAll() {
        return roleService.getAll();
    }
}
