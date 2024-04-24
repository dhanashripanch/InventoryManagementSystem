
import edu.iit.sat.itmd4515.dpanchputre.domain.Inventory;
import edu.iit.sat.itmd4515.dpanchputre.domain.InventoryType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import java.time.LocalDate;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author me
 */
public class Lab4Demo {
    
    /**
     *
     * @param args
     */
    public static void main(String ... args)
    {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("itmd4515testPU");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        
        Inventory i1 = new Inventory("Coke",LocalDate.of(2023, 12, 31), InventoryType.DRINKS);
        
        System.out.println("Example, Inventory.toString() Before transaction: " + i1.toString());
        
        tx.begin();
        em.persist(i1);
        tx.commit();
        
        System.out.println("Example, Inventory.toString() After transaction: " + i1.toString());
        
        em.close();
        emf.close();
    }
    
}
