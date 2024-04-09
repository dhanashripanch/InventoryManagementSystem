package edu.iit.sat.itmd4515.dpanchputre.web;

import edu.iit.sat.itmd4515.dpanchputre.domain.Customer;
import edu.iit.sat.itmd4515.dpanchputre.service.CustomerService;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.util.logging.Logger;


@Named
@RequestScoped
public class CustomerWelcomeController {
    
    private static final Logger LOG = Logger.getLogger(CustomerWelcomeController.class.getName());

    @EJB 
    private CustomerService custSer;
    
    @Inject 
    private LoginController loginController;
    
    // the model
    private Customer customer;

    public CustomerWelcomeController() {
    }

    @PostConstruct
    private void postConstruct() {
        LOG.info("CustomerWelcomeController.postConstruct");
        // Fetch customers based on the currently authenticated user
        customer = custSer.findByUsername(loginController.getAuthenticatedUser());
        LOG.info("CustomerWelcomeController.postConstruct: " + customer.toString());
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
    
}
