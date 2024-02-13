/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.domain;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import java.time.LocalDate;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test class to validate CRUD operations on Inventory using JPA.
 * This class includes tests for create, read, update, and delete operations.
 *
 * @author YourName
 */
public class InventoryJPATest {
    
    private static EntityManagerFactory emf;
    private EntityManager em;
    private EntityTransaction tx;
    
    /**
     * Initializes the EntityManagerFactory before all tests.
     */
    @BeforeAll
    public static void beforeAll(){
        emf = Persistence.createEntityManagerFactory("itmd4515testPU");
    }
    
    /**
     * Initializes the EntityManager and persists test data before each test.
     */
    @BeforeEach
    public void beforeEach(){
        em = emf.createEntityManager();
        tx = em.getTransaction();
        
        // Create and persist a sample inventory item for testing
        Inventory i1 = new Inventory("Coke",LocalDate.of(2023, 12, 10), InventoryType.DRINKS);
        tx.begin();
        em.persist(i1);
        tx.commit();
    }
    
    /**
     * Test case to validate the creation of an inventory item.
     */
    @Test
    public void createTest(){
        // Create a new inventory item
        Inventory i2 = new Inventory("Orange Juice",LocalDate.of(2023, 12, 11), InventoryType.DRINKS);
        
        // Persist the new inventory item
        tx.begin();
        em.persist(i2);
        tx.commit();
        
        // Retrieve the inventory item from the database for assertion
        Inventory readBackFromDatabaseForAssertion = em.find(Inventory.class, i2.getId());
        
        // Assert that the retrieved item matches the expected item
        assertEquals(i2.getId(), readBackFromDatabaseForAssertion.getId());
    }
    
    /**
     * Test case to validate the retrieval of an inventory item.
     */
    @Test
    public void readTest(){
        // Query and retrieve an inventory item named "Coke"
        Inventory i3 = em.createQuery("select i from Inventory i where i.name = 'Coke'", 
                Inventory.class).getSingleResult();
        Inventory readBackFromDatabaseForAssertion = em.find(Inventory.class, i3.getId());
        
        // Assert that the retrieved item matches the expected item
        assertEquals(i3.getId(), readBackFromDatabaseForAssertion.getId());
    }
    
    /**
     * Test case to validate the update of an inventory item.
     */
    @Test
    public void updateTest(){
        // Query and retrieve an inventory item named "Coke"
        Inventory i4 = em.createQuery("select i from Inventory i where i.name = 'Coke'", 
                Inventory.class).getSingleResult();
        
        // Set a new purchase date
        LocalDate purchaseDate = LocalDate.of(2023, 12, 30);
        
        // Update the purchase date of the inventory item
        tx.begin();
        i4.setDateOfPurchase(purchaseDate);
        tx.commit();
        
        // Retrieve the updated inventory item for assertion
        Inventory readBackFromDatabaseForAssertion = em.find(Inventory.class, i4.getId());
        
        // Assert that the retrieved item's purchase date matches the updated date
        assertEquals(purchaseDate, readBackFromDatabaseForAssertion.getDateOfPurchase());
    }
    
    /**
     * Test case to validate the deletion of an inventory item.
     */
    @Test
    public void deleteTest(){
        // Query and retrieve an inventory item named "Orange Juice"
        Inventory i = em.createQuery("select i from Inventory i where i.name = 'Orange Juice'", 
                Inventory.class).getSingleResult();
        // Begin a transaction to delete the item
        tx.begin();
        em.remove(i);
        tx.commit();
    }
    
    /**
     * Cleans up after each test by removing the sample inventory item.
     */
    @AfterEach
    public void afterEach(){
        // Query and retrieve the sample inventory item named "Coke"
        Inventory i = em.createQuery("select i from Inventory i where i.name = 'Coke'", 
                Inventory.class).getSingleResult();
        // Begin a transaction to remove the item
        tx.begin();
        em.remove(i);
        tx.commit();
        
        // Close the EntityManager
        em.close();
    }
    
    /**
     * Closes the EntityManagerFactory after all tests.
     */
    @AfterAll
    public static void afterAll(){
        emf.close();
    }
    
}
