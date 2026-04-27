package com.epw.activities.dto;

public class AuthResponse {

    private String token;
    private String username;
    private String role;    // "USER" | "ADMIN"
    private Long   roleId;  // 1 = USER, 2 = ADMIN  (se usa en /api/menu/{roleId})

    public AuthResponse(String token, String username, String role, Long roleId) {
        this.token    = token;
        this.username = username;
        this.role     = role;
        this.roleId   = roleId;
    }

    public String getToken()    { return token;    }
    public String getUsername() { return username; }
    public String getRole()     { return role;     }
    public Long   getRoleId()   { return roleId;   }
}
