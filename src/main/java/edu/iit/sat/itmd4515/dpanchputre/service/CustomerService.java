/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.service;

import edu.iit.sat.itmd4515.dpanchputre.domain.Customer;
import jakarta.ejb.Stateless;
import java.util.List;

/**
 *
 * @author me
 */
@Stateless
public class CustomerService extends AbstractService<Customer>{

    public CustomerService() {
        super(Customer.class);
    }
    
    public List<Customer> findAll()
    {
        return super.findAll("Customer.findAll");
    }
    
}
