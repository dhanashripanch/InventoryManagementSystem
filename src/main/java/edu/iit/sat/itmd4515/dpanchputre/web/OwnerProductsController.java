/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.web;

import edu.iit.sat.itmd4515.dpanchputre.domain.Orders;
import edu.iit.sat.itmd4515.dpanchputre.domain.Product;
import edu.iit.sat.itmd4515.dpanchputre.service.ProductService;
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
public class OwnerProductsController {

    private static final Logger LOG = Logger.getLogger(OwnerProductsController.class.getName());

    private Product product;

    @EJB
    ProductService prodSer;

    @Inject
    OwnerWelcomeController owc;

    public OwnerProductsController() {
    }

    @PostConstruct
    private void postConstruct() {
        
        LOG.info("Inside CustomerOrderedProductsController postConstruct");
        product = new Product();
        product.setOrder(new Orders());
    }
    

    public String displayViewProductPage(Product product) {
        this.product = product;
        LOG.info("Inside CustomerOrderedProductsController displayViewProductPage: " + product.toString());
        return "/owner/viewProduct.xhtml";
    }

    public String displayEditProductPage(Product product) {
        this.product = product;
        LOG.info("Inside CustomerOrderedProductsController displayEditProductPage: " + product.toString());
        return "/owner/editProduct.xhtml";
    }

    public String displayDeleteProductPage(Product product) {
        this.product = product;
        LOG.info("Inside CustomerOrderedProductsController displayDeleteProductPage: " + product.toString());
        return "/owner/deleteProduct.xhtml";
    }

    public String displayCreateProductPage(Orders o) {
        product.setOrder(o);
        LOG.info("Inside CustomerProductsController displayCreateProductPage: " + product.toString());
        return "/owner/addProduct.xhtml";
    }

    public String addProduct() {
        
        LOG.info("Inside CustomerProductsController addProduct: " + product.toString());
        prodSer.createProductforOrder(product);

        owc.refreshCustomerModel();
        return "/owner/welcome.xhtml";
    }
    
     public String editProduct() {
        LOG.info("editProduct has been invoked with model - " + this.product.toString());

        prodSer.editProduct(product);

        owc.refreshCustomerModel();

        return "/owner/welcome.xhtml";
    }

    public String deleteProduct() {
        LOG.info("deleteProduct has been invoked with model - " + this.product.toString());
        prodSer.deleteProduct(product);
        owc.refreshCustomerModel();
        return "/owner/welcome.xhtml";
    }


    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

}
