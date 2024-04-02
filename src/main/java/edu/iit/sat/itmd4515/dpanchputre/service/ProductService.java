/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.service;

import edu.iit.sat.itmd4515.dpanchputre.domain.Product;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

/**
 *
 * @author me
 */
@Stateless
public class ProductService {
    
    @PersistenceContext(name = "itmd4515PU")
    private EntityManager em;

    public ProductService() {
    }
    
    public void create(Product p){
        em.persist(p);
    }
    
    public Product read(Long id){
        return em.find(Product.class, id);
    }
    
    public void update(Product p){
        em.merge(p);
    }
    
    public void delete(Product p){
        em.remove(p);
    }
    
    public List<Product> findAll()
    {
//        return em.createQuery("select p from Product p", Product.class).getResultList();
        return em.createNamedQuery("Product.findAll", Product.class).getResultList();
    }
    
}
