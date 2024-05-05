package edu.iit.sat.itmd4515.dpanchputre.web;

import edu.iit.sat.itmd4515.dpanchputre.domain.Customer;
import edu.iit.sat.itmd4515.dpanchputre.domain.Product;
import edu.iit.sat.itmd4515.dpanchputre.security.UserService;
import edu.iit.sat.itmd4515.dpanchputre.service.CustomerService;
import edu.iit.sat.itmd4515.dpanchputre.service.OrderService;
import edu.iit.sat.itmd4515.dpanchputre.service.ProductService;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.util.List;
import java.util.logging.Logger;

/**
 *
 * @author me
 */
@Named
@RequestScoped
public class OwnerWelcomeController {

    private static final Logger LOG = Logger.getLogger(OwnerWelcomeController.class.getName());

    @EJB
    private CustomerService custSer;
    
    @EJB
    private UserService usrSer;

    @Inject
    private LoginController loginController;

    @EJB
    private ProductService productSer;

    @EJB
    private OrderService orderSer;

    // the model
    private Customer customer;
    

    private List<Product> products;

    /**
     *
     */
    public OwnerWelcomeController() {
    }

    @PostConstruct
    private void postConstruct() {
        LOG.info("OwnerWelcomeController.postConstruct");
        // Fetch customers based on the currently authenticated user
        customer = custSer.findByUsername(loginController.getAuthenticatedUser());
        LOG.info("OwnerWelcomeController.postConstruct: " + customer.toString());

        // Fetch products associated with the customer
        products = productSer.findProductsByCustomerId(customer.getId());

    }

    /**
     *
     */
    public void refreshCustomerModel() {
        customer = custSer.findByUsername(loginController.getAuthenticatedUser());
    }

    /**
     *
     * @return
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     *
     * @param customer
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }


}
