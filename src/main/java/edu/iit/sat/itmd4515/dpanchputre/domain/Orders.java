/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.domain;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.xml.bind.annotation.XmlTransient;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author me
 */
@NamedQuery(name = "Order.findAll", query = "select o from Orders o")
@NamedQuery(name = "Order.findByOrderName", query="select o from Orders o where o.name = :oname")
@Entity
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ORDER_ID")
    private Long id;

    @NotBlank(message = "Must not be blank")
    @Column(name = "ORDERNAME")
    private String name;

    
    /*
    m:m bidirectional relationship between Customers and Orders
    */

    @ManyToMany(mappedBy = "orders")
    private List<Customer> customers = new ArrayList<>();
    
        
    /*
    1:m unidirectional relationship between order and Products
    */
    @OneToMany
    @XmlTransient
    @JsonbTransient
    @JoinColumn(name = "ORDER_ID")
    private List<Product> products = new ArrayList<>();
    
    /**
     *
     * @param name
     */
    public Orders(String name) {
        this.name = name;
    }
    
    /**
     *
     */
    public Orders() {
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
    @Override
    public String toString() {
        return "Orders{" + "id=" + id + ", name=" + name + '}';
    }

    /**
     *
     * @return
     */
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + Objects.hashCode(this.id);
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
        final Orders other = (Orders) obj;
        if (this.id == null || other.id == null) {
            return false;
        }
        return Objects.equals(this.id, other.id);
    }
    
    /**
     *
     * @return
     */
    public List<Customer> getCustomer() {
        return customers;
    }

    /**
     *
     * @param customer
     */
    public void setCustomer(List<Customer> customer) {
        this.customers = customer;
    }

    /**
     *
     * @return
     */
    public List<Product> getProducts() {
        return products;
    }

    /**
     *
     * @param products
     */
    public void setProducts(List<Product> products) {
        this.products = products;
    }
    

    public void addProduct(Product p) {

        if (!this.products.contains(p)) {
            this.products.add(p);
        }
    }

    public void removeProduct(Product p) {

        if (this.products.contains(p)) {
            this.products.remove(p);
        }
       
    }    
        
}
