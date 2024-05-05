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
public class OwnerOrderController {

    private static final Logger LOG = Logger.getLogger(OwnerOrderController.class.getName());
    
    @EJB
    OrderService ordSer;
    @EJB
    CustomerService custSer;
    @Inject
    OwnerWelcomeController owc;
    
    // Model
    private Orders order;

    /**
     *
     */
    public OwnerOrderController() {
    }

    /**
     *
     */
    @PostConstruct
    public void postContruct() {
        order = new Orders();
//        LOG.info("CustomerWelcomeController.postConstruct order.getName(): " + ordSer.findByOrderName(getOrder().getName()));
//        order = ordSer.findByOrderName(getOrder().getName());

        LOG.info("CustomerCreateOrderController.postConstruct");
    }

    //Action method
    /**
     *
     * @return
     */
    public String demoAction() {
        LOG.info("demoAction has been invoked with model - " + this.order.toString());
        return "confirmation.xhtml";
    }

    /**
     *
     * @param o
     * @return
     */
    public String demoAction(Orders o) {
        LOG.info("demoAction has been invoked with model - " + o.toString());
        return "confirmation.xhtml";
    }

    /**
     *
     * @param o
     * @return
     */
    public String displayViewOrdersPage(Orders o) {
        this.order = o;
        LOG.info("Inside displayViewOrdersPage with model" + o.toString());
        return "/owner/viewOrder.xhtml";
    }

    /**
     *
     * @param o
     * @return
     */
    public String displayEditOrdersPage(Orders o) {
        this.order = o;
        LOG.info("Inside displayEditOrdersPage with model" + o.toString());
        return "/owner/editOrder.xhtml";
    }

    /**
     *
     * @param o
     * @return
     */
    public String displayDeleteOrdersPage(Orders o) {
        this.order = o;
        LOG.info("Inside displayDeleteOrdersPage with model" + o.toString());
        return "/owner/deleteOrder.xhtml";
    }

    /**
     *
     * @return
     */
    public String saveOrder() {
        LOG.info("saveOrder has been invoked with model - " + this.order.toString());
//        ordSer.create(order);

        custSer.createOrderForCustomer(owc.getCustomer(), order);

        LOG.info("saveOrder after calling Service layer - " + this.order.toString());

        owc.refreshCustomerModel();

        return "welcome.xhtml";
    }

    /**
     *
     * @return
     */
    public String editOrder() {
        LOG.info("editOrder has been invoked with model - " + this.order.toString());

        ordSer.editOrderForExistingCustomer(order);

        owc.refreshCustomerModel();

        return "/owner/welcome.xhtml";
    }

    /**
     *
     * @return
     */
    public String deleteOrder() {
        LOG.info("deleteOrder has been invoked with model - " + this.order.toString());
        ordSer.deleteOrder(order);
        owc.refreshCustomerModel();
        return "/owner/welcome.xhtml";
    }

    /**
     *
     * @return
     */
    public Orders getOrder() {
        LOG.info("getOrder" + order.toString());
        return order;
    }

    /**
     *
     * @param order
     */
    public void setOrder(Orders order) {
        this.order = order;
    }

}
