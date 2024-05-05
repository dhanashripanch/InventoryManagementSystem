/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.web;

import edu.iit.sat.itmd4515.dpanchputre.security.Group;
import edu.iit.sat.itmd4515.dpanchputre.security.GroupService;
import jakarta.ejb.EJB;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import java.util.logging.Logger;

/**
 *
 * @author sas
 */
@FacesConverter(value = "groupConverter", managed = true)
public class GroupConverter implements Converter<Group> {

    private static final Logger LOG = Logger.getLogger(GroupConverter.class.getName());

    @EJB
    GroupService grpSer;

//    private EntityManager em;
    @Override
    public Group getAsObject(FacesContext context, UIComponent component, String value) {
//        return grpSer.read(Long.valueOf(value));
//        return em.find(Group.class, value);
//        LOG.info("Value:" + value + "grpSer.findByGroupName" + grpSer.findByGroupName(value));
//        return grpSer.findByGroupName(value);
        
        Group group = grpSer.findByGroupName(value);
    if (group != null) {
        LOG.info("Group object found: " + group.toString());
    } else {
        LOG.info("Group object not found for value: " + value);
    }
    return group;
        
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Group value) {
//        return String.valueOf(value.getGroupName());
//        Group group = (Group) value;
        LOG.info("value.getGroupName:" + value.getGroupName());
//        return String.valueOf(value);
        return value.getGroupName();
    }

}
