/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.security;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;
import jakarta.security.enterprise.identitystore.DatabaseIdentityStoreDefinition;

/**
 *
 * @author me
 */
@Named
@ApplicationScoped
@DatabaseIdentityStoreDefinition(dataSourceLookup = "java:app/jdbc/itmd4515DS",
        callerQuery = "SELECT PASSWORD from SEC_USER where USERNAME=?",
        groupsQuery = "SELECT GROUPNAME from SEC_USER_GROUPS where USERNAME=?")
public class SecurityRealmConfig {
    
}
