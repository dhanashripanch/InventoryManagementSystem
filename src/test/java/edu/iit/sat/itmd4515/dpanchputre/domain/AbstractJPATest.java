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
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

/**
 *
 * @author me
 */
public class AbstractJPATest {

    private static EntityManagerFactory emf;

    /**
     *
     */
    protected EntityManager em;

    /**
     *
     */
    protected EntityTransaction tx;

    /**
     * Initializes the EntityManagerFactory before all tests.
     */
    @BeforeAll
    public static void beforeAll() {
        emf = Persistence.createEntityManagerFactory("itmd4515testPU");
    }

    /**
     * Initializes the EntityManager and persists test data before each test.
     */
    @BeforeEach
    public void beforeEach() {
        em = emf.createEntityManager();
        tx = em.getTransaction();

        // Create and persist a sample inventory item for testing
        Inventory i1 = new Inventory("Coke", LocalDate.of(2023, 12, 10), InventoryType.DRINKS);
        tx.begin();
        em.persist(i1);
        tx.commit();
    }

    /**
     * Cleans up after each test by removing the sample inventory item.
     */
    @AfterEach
    public void afterEach() {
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
    public static void afterAll() {
        emf.close();
    }

}
