/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.resources;

import edu.iit.sat.itmd4515.dpanchputre.domain.Inventory;
import edu.iit.sat.itmd4515.dpanchputre.service.InventoryService;
import jakarta.ejb.EJB;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import java.util.logging.Logger;

/**
 *
 * @author me
 */
@Path("/inventory/inventories")
public class InventoryResource {

    private static final Logger LOG = Logger.getLogger(InventoryResource.class.getName());

    @EJB
    InventoryService invSer;
    
    // As I am having some circular references, it seems that XML is not supporting those.
    // So, I am using just JSON to GET and POST the required data.

    /**
     *
     * @return
     */
    
    @GET
    @Produces({MediaType.APPLICATION_JSON})
    public List<Inventory> getAllInventories() {
        return invSer.findAll();
    }
    
    /**
     *
     * @param i
     */
    @POST
    @Consumes({MediaType.APPLICATION_JSON})
    @Produces({MediaType.APPLICATION_JSON})
    public void createNewInventory(Inventory i)
    {
        invSer.create(i);
        LOG.info("Create new Inventory with " + i.getName());
    }
    
    /**
     *
     * @param id
     * @return
     */
    @GET
    @Path("id/{id}")
    public Inventory getInventory(@PathParam("id") Long id)
    {
        return invSer.read(id);
    }
            
}
