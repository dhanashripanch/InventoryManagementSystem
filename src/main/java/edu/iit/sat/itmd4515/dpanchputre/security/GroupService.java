/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.security;

import edu.iit.sat.itmd4515.dpanchputre.service.AbstractService;
import jakarta.ejb.Stateless;
import jakarta.inject.Named;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 *
 * @author me
 */
@Named
@Stateless
public class GroupService extends AbstractService<Group> {

    private static final Logger LOG = Logger.getLogger(GroupService.class.getName());

    /**
     *
     */
    public GroupService() {
        super(Group.class);
    }

    /**
     *
     * @return
     */
    public List<Group> findAll() {
        return super.findAll("Group.findAll");
    }

    public Group findByGroupName(String groupName) {
        return em.createNamedQuery("Group.findByGroupName", Group.class).setParameter("gName", groupName).getSingleResult();
//        return em.find(Group.class, groupName);
    }
    

    /**
     * Retrieves all group names from the database.
     *
     * @return a list of group names
     */
    public List<String> getAllGroupNames() {
        List<Group> allGroups = super.findAll("Group.findAll");
        List<String> groupNames = new ArrayList<>();

        for (Group group : allGroups) {
            groupNames.add(group.getGroupName());
        }
        LOG.info("Group Names: " + groupNames);

        return groupNames;
    }
    
    

}
