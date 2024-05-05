/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.web;

import edu.iit.sat.itmd4515.dpanchputre.security.Group;
import edu.iit.sat.itmd4515.dpanchputre.security.GroupService;
import edu.iit.sat.itmd4515.dpanchputre.security.User;
import edu.iit.sat.itmd4515.dpanchputre.security.UserService;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 *
 * @author me
 */
@Named
@RequestScoped
public class AdminUserController {

    private static final Logger LOG = Logger.getLogger(AdminUserController.class.getName());

    private User user;

    @EJB
    @Inject
    private GroupService groupService;

    private List<Group> groups;

    private Group group;

    private List<String> groupNames = new ArrayList<>();

    @EJB
    private UserService usrSer;
    
    @Inject
    AdminWelcomeController awc;

    public AdminUserController() {
    }

    @PostConstruct
    private void postConstruct() {

        LOG.info("Inside AdminUserController postConstruct");
        user = new User();
    }

    public String displayCreateUserPage(User user) {
        this.user = user;
        LOG.info("Inside AdminUserController displayCreateUserPage: " + user.toString());
        return "/admin/createUser.xhtml";
    }

    public String addUser() {

        LOG.info("Inside AdminUserController addUser: " + user.toString());
        usrSer.create(user);
        awc.refreshAdminModel();
        return "/admin/welcome.xhtml";
    }


    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public List<String> getGroupNames() {
        return groupNames;
    }

    public void setGroupNames(List<String> groupNames) {
        this.groupNames = groupNames;
    }

    public List<Group> getGroups() {
        return groups;
    }

    public void setGroups(List<Group> groups) {
        this.groups = groups;
    }

}
