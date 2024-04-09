/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.service;

import edu.iit.sat.itmd4515.dpanchputre.domain.Customer;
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
public class CustomerService extends AbstractService<Customer>{

    public CustomerService() {
        super(Customer.class);
    }
    
    public List<Customer> findAll()
    {
        return super.findAll("Customer.findAll");
    }
    
    public Customer findByUsername(String username){
        return em.createNamedQuery("Customer.findByUserName", Customer.class).setParameter("uname", username).getSingleResult();
    }

    public void createOrderForCustomer(Customer customer, Orders order) {
        em.persist(order);
        Customer customerRef = em.getReference(Customer.class, customer.getId());
        customerRef.addOrders(order);
        em.merge(customerRef);
    }
    
}
