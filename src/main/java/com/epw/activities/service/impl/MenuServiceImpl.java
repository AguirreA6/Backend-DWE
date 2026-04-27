package com.epw.activities.service.impl;

import com.epw.activities.dto.MenuOptionResponse;
import com.epw.activities.exception.ResourceNotFoundException;
import com.epw.activities.service.MenuService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuServiceImpl implements MenuService {

    // Opciones disponibles para el rol USER
    private static final List<MenuOptionResponse> USER_MENU = List.of(
            new MenuOptionResponse("activities",  "Actividades"),
            new MenuOptionResponse("reminders",   "Recordatorios"),
            new MenuOptionResponse("tags",         "Etiquetas"),
            new MenuOptionResponse("about",        "Acerca de")
    );

    // Opciones disponibles para el rol ADMIN
    private static final List<MenuOptionResponse> ADMIN_MENU = List.of(
            new MenuOptionResponse("activities",  "Actividades"),
            new MenuOptionResponse("reminders",   "Recordatorios"),
            new MenuOptionResponse("tags",         "Etiquetas"),
            new MenuOptionResponse("categories",   "Categorías"),
            new MenuOptionResponse("users",        "Usuarios"),
            new MenuOptionResponse("about",        "Acerca de")
    );

    @Override
    public List<MenuOptionResponse> getMenuByRole(Long roleId) {
        return switch (roleId.intValue()) {
            case 1 -> USER_MENU;
            case 2 -> ADMIN_MENU;
            default -> throw new ResourceNotFoundException("Rol con id " + roleId + " no encontrado");
        };
    }
}
