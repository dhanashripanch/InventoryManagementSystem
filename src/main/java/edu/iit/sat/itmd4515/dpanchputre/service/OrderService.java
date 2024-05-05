/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.service;

import edu.iit.sat.itmd4515.dpanchputre.domain.Orders;
import edu.iit.sat.itmd4515.dpanchputre.domain.Product;
import jakarta.ejb.Stateless;
import jakarta.inject.Named;
import java.util.List;

/**
 *
 * @author me
 */
@Named
@Stateless
public class OrderService extends AbstractService<Orders> {

    /**
     *
     */
    public OrderService() {
        super(Orders.class);
    }

    /**
     *
     * @return
     */
    public List<Orders> findAll() {
        return super.findAll("Orders.findAll");
    }

    /**
     *
     * @param orderName
     * @return
     */
    public Orders findByOrderName(String orderName) {
        return em.createNamedQuery("Order.findByOrderName", Orders.class).setParameter("oname", orderName).getSingleResult();
    }

    /**
     *
     * @param o
     */
    public void editOrderForExistingCustomer(Orders o) {
        Orders managedRef = em.getReference(Orders.class, o.getId());

        managedRef.setName(o.getName());

        em.merge(managedRef);
    }

    // Method to delete an order by ID
    public void deleteOrder(Orders o) {
        // Implement deletion logic here, e.g., delete the order from the database
        em.remove(em.contains(o) ? o : em.merge(o));

//        // Step 1: Retrieve Products Associated with the Order
//        Orders order = em.find(Orders.class, o.getId());
//        List<Product> products = em.createQuery(
//                "SELECT p FROM Product p WHERE p.order = :order", Product.class)
//                .setParameter("order", order)
//                .getResultList();
//
//        // Step 2: Delete Products
//        em.getTransaction().begin();
//
//        for (Product product : products) {
//            em.remove(product);
//        }
//
//        em.getTransaction().commit();
//
//        // Step 3: Delete Order
//        em.getTransaction().begin();
//        em.remove(order);
//        em.getTransaction().commit();
    }

}
