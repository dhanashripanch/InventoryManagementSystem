/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.service;

import edu.iit.sat.itmd4515.dpanchputre.domain.Customer;
import edu.iit.sat.itmd4515.dpanchputre.domain.Inventory;
import edu.iit.sat.itmd4515.dpanchputre.domain.InventoryType;
import edu.iit.sat.itmd4515.dpanchputre.domain.Orders;
import edu.iit.sat.itmd4515.dpanchputre.domain.Product;
import edu.iit.sat.itmd4515.dpanchputre.domain.Store;
import edu.iit.sat.itmd4515.dpanchputre.security.Group;
import edu.iit.sat.itmd4515.dpanchputre.security.GroupService;
import edu.iit.sat.itmd4515.dpanchputre.security.User;
import edu.iit.sat.itmd4515.dpanchputre.security.UserService;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 *
 * @author me
 */

@Startup
@Singleton
public class StartupDbInitializer {

    private static final Logger LOG = Logger.getLogger(StartupDbInitializer.class.getName());

    //Without relationship
    @EJB ProductService prodSer;
    //With relationships
    @EJB CustomerService custSer;
    @EJB InventoryService invSer;
    @EJB OrderService ordSer;
    @EJB StoreService storeSer;
    
    //Security realm services
    @EJB UserService usrSer;
    @EJB GroupService grpSer;
    
    public StartupDbInitializer() {
    }
   
    @PostConstruct
    private void postContruct()
    {
        LOG.info("StartupDbInitializer.PostConstruct");
        
        //Security realm Initialization
        Group invGroup = new Group("INV_GROUP","Security realm Inventory Group");
        Group ownerGroup = new Group("OWNER_GROUP","Security realm Owner Group");
        Group adminGroup = new Group("ADMIN_GROUP","Security realm Admin Group");
        
        grpSer.create(invGroup);
        grpSer.create(ownerGroup);
        grpSer.create(adminGroup);
        
        User inv_user1 = new User("Dhanashri","dhanashri");
        inv_user1.addGroup(invGroup);
        inv_user1.addGroup(ownerGroup);
        inv_user1.addGroup(adminGroup);
        usrSer.create(inv_user1);
        
        User inv_user2 = new User("Abhishek","abhishek");
        inv_user2.addGroup(ownerGroup);
        inv_user2.addGroup(adminGroup);
        usrSer.create(inv_user2);
        
        User inv_user3 = new User("Antho","antho");
        inv_user3.addGroup(invGroup);
        usrSer.create(inv_user3);
        
        User owner1 = new User("Vishu","vishu");
        owner1.addGroup(ownerGroup);
        usrSer.create(owner1);
        
        User owner2 = new User("Piyu","piyu");
        owner2.addGroup(ownerGroup);
        usrSer.create(owner2);
        
        User admin = new User("Jeremy","jeremy");
        admin.addGroup(adminGroup);
        usrSer.create(admin);
        
        
        List<Orders> ordersList = new ArrayList<>();
        List<Customer> customerList = new ArrayList<>();
        List<Product> productsListForUser = new ArrayList<>();
        List<Product> productsListForUser1 = new ArrayList<>();
        List<Product> productsListForUser2 = new ArrayList<>();
        
        Product p1 = new Product("Coke",100);
        Product p2 = new Product("Coca Cola",50);
        Product p3 = new Product("Speaker",10);
        Product p4 = new Product("Laptop",5);
        Product p5 = new Product("Lays",100);
        
        productsListForUser.add(p1);
        productsListForUser.add(p5);
        
        productsListForUser1.add(p2);
        productsListForUser1.add(p4);
        
        productsListForUser2.add(p3);
        
        prodSer.create(p1);
        prodSer.create(p2);
        prodSer.create(p3);
        prodSer.create(p4);
        prodSer.create(p5);
        
        Orders o1 = new Orders("Order by Test User");
        o1.setProducts(productsListForUser);
        Orders o2 = new Orders("Order by Test User1");
        o2.setProducts(productsListForUser1);
        Orders o3 = new Orders("Order by Test User2");
        o3.setProducts(productsListForUser2);
        Orders o4 = new Orders("Order by Test User3");
        
        ordersList.add(o1);
        ordersList.add(o2);
        ordersList.add(o3);
        ordersList.add(o4);
        
        ordSer.create(o1);
        ordSer.create(o2);
        ordSer.create(o3);
        ordSer.create(o4);
        
        Customer c1 = new Customer("Test","User","testuser@gmail.com",LocalDate.of(2000, 12, 10));
        c1.addOrders(o1);
        c1.addOrders(o2);
        c1.setUser(inv_user1);
        Customer c2 = new Customer("Test","User1","testuser1@gmail.com",LocalDate.of(1999, 12, 11));
        c2.addOrders(o3);
        c2.setUser(inv_user2);
        Customer c3 = new Customer("Test","User2","testuser2@gmail.com",LocalDate.of(1997, 12, 12));
        c3.addOrders(o4);
        c3.setUser(inv_user3);
        
        customerList.add(c1);
        customerList.add(c2);
        customerList.add(c3);
        
        custSer.create(c1);
        custSer.create(c2);
        custSer.create(c3);
        
        Store s1 = new Store("Jewel");
        s1.setCustomers(customerList);
        Store s2 = new Store("Costco");
        Store s3 = new Store("Dollar Tree");
        
        storeSer.create(s1);
        storeSer.create(s2);
        storeSer.create(s3);
        
        Inventory i1 = new Inventory("Jewel Inventory", LocalDate.of(2023, 12, 10), InventoryType.DRINKS);
        i1.setStore(s1);
        i1.setOrders(ordersList);
        Inventory i2 = new Inventory("Dollar Tree Inventory", LocalDate.of(2023, 12, 11), InventoryType.SNACKS);
        i2.setStore(s3);
        Inventory i3 = new Inventory("Costco Inventory", LocalDate.of(2023, 12, 12), InventoryType.GADGETS);
        i3.setStore(s2);
        
        invSer.create(i1);
        invSer.create(i2);
        invSer.create(i3);
        
        // outputs for Lab 6 verification
        LOG.info("\n\n====================== Inventory Entities and their JPA Relationships =====================\n");
        
        for( Inventory i : invSer.findAll() ){
            LOG.info(i.toString() + "\n");
            
            LOG.info("\t============= Unidirectional 1:1 with Store =============== ");
            LOG.info("\t" + i.getStore().toString() + "\n");
            
            LOG.info("\t============= Unidirectional 1:M with Orders ===============");
            for( Orders o : i.getOrders() ){
                LOG.info("\t" + o.toString());
            }
            LOG.info("\n\n");
            LOG.info("=====================================================================\n");
        }
        
    }
}
