package com.epw.activities.config;

import com.epw.activities.entity.MenuOption;
import com.epw.activities.entity.Role;
import com.epw.activities.repository.MenuOptionRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
 
@Component
public class MenuDataLoader implements ApplicationRunner {
 
    private final MenuOptionRepository menuRepo;
 
    public MenuDataLoader(MenuOptionRepository menuRepo) {
        this.menuRepo = menuRepo;
    }
 
    @Override
    public void run(ApplicationArguments args) {
        seedIfEmpty(Role.USER, userMenuOptions());
        seedIfEmpty(Role.ADMIN, adminMenuOptions());
    }
 
    private void seedIfEmpty(Role role, MenuOption[] options) {
        if (!menuRepo.existsByRole(role)) {
            for (MenuOption opt : options) {
                menuRepo.save(opt);
            }
            System.out.printf("[MenuDataLoader] Opciones de %s insertadas en BD%n", role);
        }
    }
 
    // ── Opciones por rol ──────────────────────────────────────────────────
 
    private MenuOption[] userMenuOptions() {
        return new MenuOption[]{
                new MenuOption(Role.USER, "activities",  "Actividades",    1),
                new MenuOption(Role.USER, "reminders",   "Recordatorios",  2),
                new MenuOption(Role.USER, "tags",        "Etiquetas",      3),
                new MenuOption(Role.USER, "about",       "Acerca de",      4),
        };
    }
 
    private MenuOption[] adminMenuOptions() {
        return new MenuOption[]{
                new MenuOption(Role.ADMIN, "activities",  "Actividades",    1),
                new MenuOption(Role.ADMIN, "reminders",   "Recordatorios",  2),
                new MenuOption(Role.ADMIN, "tags",        "Etiquetas",      3),
                new MenuOption(Role.ADMIN, "categories",  "Categorías",     4),
                new MenuOption(Role.ADMIN, "users",       "Usuarios",       5),
                new MenuOption(Role.ADMIN, "about",       "Acerca de",      6),
        };
    }
}
