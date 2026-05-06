package com.epw.activities.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "menu_option")
public class MenuOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Rol al que pertenece esta opción */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    /** Clave técnica usada por el frontend para navegar (ej. "activities") */
    @Column(nullable = false, length = 60)
    private String name;

    /** Texto visible en el sidebar (ej. "Actividades") */
    @Column(nullable = false, length = 80)
    private String label;

    /** Orden de aparición en el menú */
    @Column(name = "display_order", nullable = false)
    private int displayOrder;

    public MenuOption() {}

    public MenuOption(Role role, String name, String label, int displayOrder) {
        this.role         = role;
        this.name         = name;
        this.label        = label;
        this.displayOrder = displayOrder;
    }

    // ── Getters / Setters ──────────────────────────────────────────────────

    public Long getId()             { return id; }
    public Role getRole()           { return role; }
    public String getName()         { return name; }
    public String getLabel()        { return label; }
    public int getDisplayOrder()    { return displayOrder; }

    public void setId(Long id)                  { this.id = id; }
    public void setRole(Role role)              { this.role = role; }
    public void setName(String name)            { this.name = name; }
    public void setLabel(String label)          { this.label = label; }
    public void setDisplayOrder(int order)      { this.displayOrder = order; }
}