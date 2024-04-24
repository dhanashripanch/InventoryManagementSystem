/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.service;

import edu.iit.sat.itmd4515.dpanchputre.domain.Orders;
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
    public void editOrderForExistingCustomer(Orders o){
        Orders managedRef = em.getReference(Orders.class, o.getId());
        
        managedRef.setName(o.getName());
        
        em.merge(managedRef);
    }
    

}
