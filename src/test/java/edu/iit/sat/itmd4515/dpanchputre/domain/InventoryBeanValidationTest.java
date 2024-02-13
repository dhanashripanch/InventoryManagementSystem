/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.domain;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import java.time.LocalDate;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test class to validate Inventory bean using Bean Validation API.
 * This class tests various validation constraints such as valid inventory,
 * blank inventory name, and ensuring purchase date is not in the future.
 * It uses JUnit 5 for testing.
 *
 * @author YourName
 */
public class InventoryBeanValidationTest {

    private static Validator validator;

    /**
     * Initializes the validator factory before all tests.
     */
    @BeforeAll
    public static void beforeAll() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    /**
     * This method runs before each test case.
     */
    @BeforeEach
    public void beforeEach() {
        // Any setup before each test case can be done here.
    }

    /**
     * Test case to validate that a valid inventory object passes validation.
     */
    @Test
    public void validInventory() {
        Inventory i = new Inventory("Coke", LocalDate.of(2023, 12, 11), InventoryType.DRINKS);
        Set<ConstraintViolation<Inventory>> constraintViolations = validator.validate(i);

        // Assert that there are no constraint violations
        assertEquals(0, constraintViolations.size());
    }

    /**
     * Test case to validate that an inventory object with a blank name fails validation.
     */
    @Test
    public void InventoryIsBlank() {
        Inventory i = new Inventory("", LocalDate.of(2023, 12, 11), InventoryType.DRINKS);
        Set<ConstraintViolation<Inventory>> constraintViolations = validator.validate(i);

        // Assert that there is one constraint violation
        assertEquals(1, constraintViolations.size());
    }

    /**
     * Test case to validate that an inventory object with a purchase date in the future fails validation.
     */
    @Test
    public void PurchaseDateNotInFuture() {
        // Create an inventory object with a future date
        Inventory inventory = new Inventory("Coke", LocalDate.of(2025, 12, 10), InventoryType.DRINKS);

        // Validate the inventory object
        Set<ConstraintViolation<Inventory>> constraintViolations = validator.validate(inventory);

        // Assert that there is one constraint violation
        assertEquals(1, constraintViolations.size());
    }
}
