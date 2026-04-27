package com.epw.activities.service;

import com.epw.activities.dto.MenuOptionResponse;
import java.util.List;

public interface MenuService {
    List<MenuOptionResponse> getMenuByRole(Long roleId);
}