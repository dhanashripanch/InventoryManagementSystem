/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.web;

import edu.iit.sat.itmd4515.dpanchputre.domain.Orders;
import edu.iit.sat.itmd4515.dpanchputre.service.CustomerService;
import edu.iit.sat.itmd4515.dpanchputre.service.OrderService;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.util.logging.Logger;

/**
 *
 * @author me
 */

@Named
@RequestScoped
public class CustomerCreateOrderController {

    private static final Logger LOG = Logger.getLogger(CustomerCreateOrderController.class.getName());
    private Orders order;
    @EJB
    OrderService ordSer;
    @EJB
    CustomerService custSer;
    @Inject
    CustomerWelcomeController cwc;
    
    public CustomerCreateOrderController() {
    }
    
    @PostConstruct
    public void postContruct()
    {
        order = new Orders();
        LOG.info("CustomerCreateOrderController.postConstruct");
    }
    
    //Action method
    public String demoAction()
    {
        LOG.info("demoAction has been invoked with model - " + this.order.toString());
        return "confirmation.xhtml";
    }
    
    public String saveOrder()
    {
        LOG.info("saveOrder has been invoked with model - " + this.order.toString());
//        ordSer.create(order);

        custSer.createOrderForCustomer(cwc.getCustomer(), order);

        LOG.info("saveOrder after calling Service layer - " + this.order.toString());
        return "confirmation.xhtml";
    }

    public Orders getOrder() {
        return order;
    }

    public void setOrder(Orders order) {
        this.order = order;
    }
    
    
}
