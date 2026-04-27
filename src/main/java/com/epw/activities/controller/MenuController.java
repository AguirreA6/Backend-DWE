package com.epw.activities.controller;

import com.epw.activities.dto.MenuOptionResponse;
import com.epw.activities.service.MenuService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/{roleId}")
    public List<MenuOptionResponse> getMenu(@PathVariable Long roleId) {
        return menuService.getMenuByRole(roleId);
    }
}
