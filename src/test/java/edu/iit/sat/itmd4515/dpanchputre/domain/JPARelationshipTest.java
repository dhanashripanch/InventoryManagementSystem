package edu.iit.sat.itmd4515.dpanchputre.domain;

import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author me
 */
public class JPARelationshipTest extends AbstractJPATest {

    /**
     *
     */
    @Test
    public void uniDirectionalRelationshipTest() {

        Store s = new Store("Jewel");
        Inventory i = new Inventory("Coca Cola", LocalDate.of(2023, 12, 11), InventoryType.DRINKS);

        i.setStore(s);

        tx.begin();
        // first, persist the entity that doesn't own the relationship
        em.persist(s);
        // after persisting the non-owning entity, persist the owning one
        em.persist(i);
        tx.commit();

        // read back from the database into a new instance, and assert
        Inventory readBackFromDatabase = em.find(Inventory.class, i.getId());
        assertNotNull(readBackFromDatabase.getInventoryName());
        assertEquals("Jewel", readBackFromDatabase.getStore().getName());

        // remember to clean up your test data
        tx.begin();

        // then, remove the non-owning entity first
        em.remove(s);
        em.remove(i);

        tx.commit();
    }

    /**
     *
     */
    @Test
    public void biDirectionalRelationshipTest() {

        Customer c = new Customer("Test","User","testuser@gmail.com",LocalDate.of(2023, 12, 11));
        Orders o = new Orders("Test Order");
        
       
        // Scenario #1
        // We create object instances and persist them, but we do not set the
        // relationships.  In other words, we fail to manage both side (or even
        // one side in this case) of the relationship
        // What happens?  The database is unaware of the relationship.  No
        // data is inserted into the join table.

//        tx.begin();
//        em.persist(o);
//        em.persist(c);
//        tx.commit();
        
        
        // Scenario #2
        // We set the non-owning side, and we do not set the owning side.  
        // What happens?  Nothing ws set in the owning side, therefore 
        // no data was inserted into the join table despite being added to the
        // inverse side.
        
//        o.getCustomer().add(c);
//        tx.begin();
//        em.persist(o);
//        em.persist(c);
//        tx.commit();
        
        // Scenario #3
        // Let's the opposite. Set the owning side, but not the inverse side.
        // What happens?  I set the owning side of the relationship, and
        // the database was updated.  HOWEVER... when we explore some 
        // application level navigation, what happens then?  The owning entity
        // collection is populated, but the inverse is not.  I have failed to 
        // satisfy the JPA requirement to manage BOTH sides of my rel.
        
//        c.getOrders().add(o);
//        tx.begin();
//        em.persist(o);
//        em.persist(c);
//        tx.commit();
//        
//        System.out.println("Navigating relationship from the owning side: " + c.getOrders().toString());
//        System.out.println("Navigating relationship from the inverse side: " + o.getCustomer().toString());
        
        // Scenario #4
        // Finally, let's do things right - manage both sides.
        // What happens?  Works as expected.  Data exists in the join table
        // and collections are populated on both sides of the relationship

//        c.getOrders().add(o);
//        o.getCustomer().add(c);

        c.addOrders(o);
        
        tx.begin();
        em.persist(c);
        em.persist(o);
        tx.commit();

        System.out.println("Navigating relationship from the owning side: " + o.getCustomer().toString());
        System.out.println("Navigating relationship from the inverse side: " + c.getOrders().toString());

        // we can assert based on the collections representing the rel's
        assertFalse(o.getCustomer().isEmpty());
        assertTrue(c.getOrders().size() == 1);

        // remember to clean up your test data
        tx.begin();
        // first, un-set the relationships from the owning side
        c.removeOrder(o);

        // then, remove the non-owning entity first
        em.remove(o);
        em.remove(c);

        tx.commit();
    }
}
