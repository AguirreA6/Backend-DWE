package com.epw.activities.repository;

import com.epw.activities.entity.MenuOption;
import com.epw.activities.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
 
import java.util.List;
 
public interface MenuOptionRepository extends JpaRepository<MenuOption, Long> {
 
    /** Devuelve las opciones del rol ordenadas por display_order */
    List<MenuOption> findByRoleOrderByDisplayOrderAsc(Role role);
 
    /** Útil para el DataLoader: saber si ya existen datos semilla */
    boolean existsByRole(Role role);
}