/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.web;

import edu.iit.sat.itmd4515.dpanchputre.domain.Customer;
import edu.iit.sat.itmd4515.dpanchputre.service.CustomerService;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.util.logging.Logger;

/**
 *
 * @author me
 */

@Named
@RequestScoped
public class CustomerController {

    private static final Logger LOG = Logger.getLogger(CustomerController.class.getName());
    private Customer customer;
    @EJB
    CustomerService custSer;
    
    public CustomerController() {
    }
    
    @PostConstruct
    public void postContruct()
    {
        customer = new Customer();
        LOG.info("CustomerContoller.postConstruct");
    }
    
    //Action method
    public String demoAction()
    {
        LOG.info("demoAction has been invoked with model - " + this.customer.toString());
        return "confirmation.xhtml";
    }
    
    public String saveCustomer()
    {
        LOG.info("saveCustomer has been invoked with model - " + this.customer.toString());
        custSer.create(customer);
        LOG.info("saveCustomer after calling Service layer - " + this.customer.toString());
        return "confirmation.xhtml";
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
    
}
