/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.security;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author me
 */
@Entity
@Table(name = "SEC_USER")
@EntityListeners(UserPasswordHash.class)
@NamedQuery(name="User.findAll", query="select u from User u")
@NamedQuery(name = "User.findByUserName", query="select c from User c where c.userName = :uname")
public class User {

    @Id
    @NotBlank(message = "Please enter a username")
    private String userName;
    @NotBlank(message = "Please enter a password")
    private String password;
    
    @ManyToMany
    @JoinTable(name="SEC_USER_GROUPS", 
            joinColumns=@JoinColumn(name="USERNAME"),
            inverseJoinColumns=@JoinColumn(name="GROUPNAME"))
    private List<Group> groups = new ArrayList<>();

    /**
     *
     */
    public User() {
    }

    /**
     *
     * @param userName
     * @param password
     */
    public User(String userName, String password) {
        this.userName = userName;
        this.password = password;
    }
    
    
    
    //Helper Methods

    /**
     *
     * @param g
     */
    public void addGroup(Group g)
    {
        this.groups.add(g);
        g.getUsers().add(this);
    }
    
    /**
     *
     * @param g
     */
    public void removeGroup(Group g)
    {
        this.groups.remove(g);
        g.getUsers().remove(this);
    }

    /**
     * Get the value of userName
     *
     * @return the value of userName
     */
    public String getUserName() {
        return userName;
    }

    /**
     * Set the value of userName
     *
     * @param userName new value of userName
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     *
     * @return
     */
    public String getPassword() {
        return password;
    }

    /**
     *
     * @param password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     *
     * @return
     */
    public List<Group> getGroups() {
        return groups;
    }

    /**
     *
     * @param groups
     */
    public void setGroups(List<Group> groups) {
        this.groups = groups;
    }

}
