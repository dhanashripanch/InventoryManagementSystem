/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.domain;

import edu.iit.sat.itmd4515.dpanchputre.security.User;
import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.xml.bind.annotation.XmlTransient;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author me
 */
@NamedQuery(name = "Customer.findAll", query = "select c from Customer c")
@NamedQuery(name = "Customer.findByUserName", query="select c from Customer c where c.user.userName = :uname")
@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CUSTOMER_ID")
    private Long id;
    @NotBlank
    @Column(name = "CUSTOMER_FIRST_NAME")
    private String firstName;
    @NotBlank
    @Column(name = "CUSTOMER_LAST_NAME")
    private String lastName;

    @Email
    @Column(name = "CUSTOMER_EMAIL")
    private String email;

    @PastOrPresent
    @Column(name = "CUSTOMER_BIRTH_DATE")
    private LocalDate birth_date;

    /*
    m:m bidirectional relationship between Customers and Orders
     */
    @ManyToMany
    @XmlTransient
    @JsonbTransient
    @JoinTable(name = "CUSTOMER_ORDERS",
            joinColumns = @JoinColumn(name = "CUSTOMER_ID"),
            inverseJoinColumns = @JoinColumn(name = "ORDER_ID"))
    private List<Orders> orders = new ArrayList<>();

    @OneToOne
    @JoinColumn(name="USERNAME")
    private User user;

    /**
     *
     * @param firstName
     * @param lastName
     * @param email
     * @param birth_date
     */
    public Customer(String firstName, String lastName, String email, LocalDate birth_date) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.birth_date = birth_date;
    }

    /**
     *
     */
    public Customer() {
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
    public String getFirstName() {
        return firstName;
    }

    /**
     *
     * @param firstName
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     *
     * @return
     */
    public String getLastName() {
        return lastName;
    }

    /**
     *
     * @param lastName
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     *
     * @return
     */
    public String getEmail() {
        return email;
    }

    /**
     *
     * @param email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     *
     * @return
     */
    public LocalDate getBirth_date() {
        return birth_date;
    }

    /**
     *
     * @param birth_date
     */
    public void setBirth_date(LocalDate birth_date) {
        this.birth_date = birth_date;
    }

    /**
     *
     * @return
     */
    @Override
    public String toString() {
        return "Customer{" + "id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", email=" + email + ", birth_date=" + birth_date + '}';
    }

    /**
     *
     * @return
     */
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 61 * hash + Objects.hashCode(this.id);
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
        final Customer other = (Customer) obj;
        if (this.id == null || other.id == null) {
            return false;
        }
        return Objects.equals(this.id, other.id);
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
     * @param o
     */
    public void addOrders(Orders o) {

        if (!this.orders.contains(o)) {
            this.orders.add(o);
        }
        if (!o.getCustomer().contains(this)) {
            o.getCustomer().add(this);
        }
    }

    /**
     *
     * @param o
     */
    public void removeOrder(Orders o) {

        if (this.orders.contains(o)) {
            this.orders.remove(o);
        }
        if (o.getCustomer().contains(this)) {
            o.getCustomer().remove(this);
        }
    }

    /**
     *
     * @return
     */
    public User getUser() {
        return user;
    }

    /**
     *
     * @param user
     */
    public void setUser(User user) {
        this.user = user;
    }

}
