/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.service;

import edu.iit.sat.itmd4515.dpanchputre.domain.Store;
import jakarta.ejb.Stateless;
import java.util.List;

/**
 *
 * @author me
 */
@Stateless
public class StoreService extends AbstractService<Store>{

    /**
     *
     */
    public StoreService() {
        super(Store.class);
    }
    
    /**
     *
     * @return
     */
    public List<Store> findAll()
    {
        return super.findAll("Store.findAll");
    }
    
}
