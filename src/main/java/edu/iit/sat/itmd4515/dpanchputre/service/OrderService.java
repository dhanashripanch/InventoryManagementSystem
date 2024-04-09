/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.service;

import edu.iit.sat.itmd4515.dpanchputre.domain.Customer;
import edu.iit.sat.itmd4515.dpanchputre.domain.Orders;
import jakarta.ejb.Stateless;
import java.util.List;

/**
 *
 * @author me
 */
@Stateless
public class OrderService extends AbstractService<Orders> {

    public OrderService() {
        super(Orders.class);
    }

    public List<Orders> findAll() {
        return super.findAll("Orders.findAll");
    }

    public Orders findByOrderName(String orderName) {
        return em.createNamedQuery("Orders.findByOrderName", Orders.class).setParameter("name", orderName).getSingleResult();
    }

}
