/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.domain;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author me
 */

@Entity
@XmlRootElement
@NamedQuery(name = "Inv.findAll", query = "select i from Inventory i")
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
    
    /*
    1:1 unidirectional relationship between Inventory and Store
     */
    @OneToOne
    @XmlTransient
    @JsonbTransient
    @JoinColumn(name = "STORE_ID")
    private Store store;

    /*
    1:m unidirectional relationship between Inventory and Orders
     */
    @OneToMany
    @JoinColumn(name = "INV_ID")
    private List<Orders> orders = new ArrayList<>();

    /**
     *
     */
    public Inventory() {
    }
    
    /**
     *
     * @param name
     * @param dateOfPurchase
     * @param type
     */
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

    /**
     *
     * @return
     */
    public String getName() {
        return name;
    }

    /**
     *
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     *
     * @return
     */
    public LocalDate getDateOfPurchase() {
        return dateOfPurchase;
    }

    /**
     *
     * @param dateOfPurchase
     */
    public void setDateOfPurchase(LocalDate dateOfPurchase) {
        this.dateOfPurchase = dateOfPurchase;
    }

    /**
     *
     * @return
     */
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 43 * hash + Objects.hashCode(this.id);
        return hash;
    }

    /**
     *
     * @param obj
     * @return
     */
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
        if (this.id == null || other.id == null) {
            return false;
        }
        return Objects.equals(this.id, other.id);
    }

    /**
     *
     * @return
     */
    public InventoryType getType() {
        return type;
    }

    /**
     *
     * @param type
     */
    public void setType(InventoryType type) {
        this.type = type;
    }

    /**
     *
     * @return
     */
    @Override
    public String toString() {
        return "Inventory{" + "id=" + id + ", name=" + name + ", dateOfPurchase=" + dateOfPurchase + ", type=" + type + '}';
    }

    /**
     *
     * @return
     */
    public List<Orders> getOrders() {
        return orders;
    }

    /**
     *
     * @param orders
     */
    public void setOrders(List<Orders> orders) {
        this.orders = orders;
    }

    /**
     *
     * @return
     */
    public Store getStore() {
        return store;
    }

    /**
     *
     * @param store
     */
    public void setStore(Store store) {
        this.store = store;
    }
    
    /**
     *
     * @return
     */
    public String getInventoryName() {
        return name;
    }

    /**
     *
     * @param inventoryName
     */
    public void setInventoryName(String inventoryName) {
        this.name = name;
    }
}
