/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;
import java.util.Objects;

/**
 *
 * @author me
 */
@Entity
public class Inventory {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "INV_ID")
    private Long id;
    
    @NotBlank
    @Column(name = "INV_NAME", nullable = false, unique = true)
    private String name;
    
    @PastOrPresent
    @Column(name = "INV_PURCHASE_DATE")
    private LocalDate dateOfPurchase;
    
    @Column(name = "INV_TYPE")
    @Enumerated(EnumType.STRING)
    private InventoryType type;
    
    public Inventory() {
    }

    public Inventory(String name, LocalDate dateOfPurchase, InventoryType type) {
        this.name = name;
        this.dateOfPurchase = dateOfPurchase;
        this.type = type;
    }

    /**
     * Get the value of id
     *
     * @return the value of id
     */
    public Long getId() {
        return id;
    }

    /**
     * Set the value of id
     *
     * @param id new value of id
     */
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public LocalDate getDateOfPurchase() {
        return dateOfPurchase;
    }
    public void setDateOfPurchase(LocalDate dateOfPurchase) {
        this.dateOfPurchase = dateOfPurchase;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 43 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Inventory other = (Inventory) obj;
        if(this.id == null || other.id == null)
        {
            return false;
        }
        return Objects.equals(this.id, other.id);
    }
    public InventoryType getType() {
        return type;
    }
    public void setType(InventoryType type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Inventory{" + "id=" + id + ", name=" + name + ", dateOfPurchase=" + dateOfPurchase + ", type=" + type + '}';
    }

}
