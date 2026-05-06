package com.epw.activities.service.impl;

import com.epw.activities.dto.MenuOptionResponse;
import com.epw.activities.entity.Role;
import com.epw.activities.exception.ResourceNotFoundException;
import com.epw.activities.repository.MenuOptionRepository;
import com.epw.activities.service.MenuService;
import org.springframework.stereotype.Service;
 
import java.util.List;
 

@Service
public class MenuServiceImpl implements MenuService {
 
    private final MenuOptionRepository menuRepo;
 
    public MenuServiceImpl(MenuOptionRepository menuRepo) {
        this.menuRepo = menuRepo;
    }
 
    @Override
    public List<MenuOptionResponse> getMenuByRole(Long roleId) {
        Role role = toRole(roleId);
        return menuRepo.findByRoleOrderByDisplayOrderAsc(role)
                .stream()
                .map(opt -> new MenuOptionResponse(opt.getName(), opt.getLabel()))
                .toList();
    }
 
    // ── Helper ─────────────────────────────────────────────────────────────
 
    private static Role toRole(Long roleId) {
        return switch (roleId.intValue()) {
            case 1 -> Role.USER;
            case 2 -> Role.ADMIN;
            default -> throw new ResourceNotFoundException(
                    "Rol con id " + roleId + " no encontrado");
        };
    }
}
