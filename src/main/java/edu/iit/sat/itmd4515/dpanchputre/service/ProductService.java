/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.service;

import edu.iit.sat.itmd4515.dpanchputre.domain.Customer;
import edu.iit.sat.itmd4515.dpanchputre.domain.Orders;
import edu.iit.sat.itmd4515.dpanchputre.domain.Product;
import jakarta.ejb.Stateless;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 *
 * @author me
 */
@Named
@Stateless
public class ProductService extends AbstractService<Product>{

    private static final Logger LOG = Logger.getLogger(ProductService.class.getName());

    @PersistenceContext(name = "itmd4515PU")
    private EntityManager em;

    /**
     *
     */
    public ProductService() {
        super(Product.class);
    }

    /**
     *
     * @param p
     */
    public void create(Product p) {
        em.persist(p);
    }

    /**
     *
     * @param id
     * @return
     */
    public Product read(Long id) {
        return em.find(Product.class, id);
    }

    /**
     *
     * @param p
     */
    public void update(Product p) {
        em.merge(p);
    }

    /**
     *
     * @param p
     */
    public void delete(Product p) {
        em.remove(p);
    }

   /**
     *
     * @return
     */
    public List<Product> findAll(){
        return super.findAll("Product.findAll");
    }

    public List<Product> findProductsByCustomerId(Long customerId) {
        Customer customer = em.find(Customer.class, customerId);
        List<Product> products = new ArrayList<>();
        if (customer != null) {
            for (Orders order : customer.getOrders()) {
                products.addAll(order.getProducts());
            }
        }
        return products;
    }
    
    public void editProduct(Product p){
        Product managedRef = em.getReference(Product.class, p.getId());
        
        managedRef.setName(p.getName());
        managedRef.setQuantity(p.getQuantity());
        
        em.merge(managedRef);
    }
    
    public void deleteProduct(Product p) {
        // Implement deletion logic here, e.g., delete the product from the database
        em.remove(em.contains(p) ? p : em.merge(p));
//        em.remove(p);
    }
    
    public void createProductforOrder(Product product){
//        public void createProductforOrder(Product product){
        Product newPrd = new Product(product.getName(),product.getQuantity());
        
        newPrd.addProduct(em.getReference(Orders.class, product.getOrder().getId()));
     
        em.persist(newPrd);
        
    }

}
