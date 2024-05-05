package edu.iit.sat.itmd4515.dpanchputre.web;

import edu.iit.sat.itmd4515.dpanchputre.security.User;
import edu.iit.sat.itmd4515.dpanchputre.security.UserService;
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
public class AdminWelcomeController {

    private static final Logger LOG = Logger.getLogger(AdminWelcomeController.class.getName());

    @EJB
    private UserService usrSer;

    @Inject
    private LoginController loginController;

    // the model
    private User user;

    /**
     *
     */
    public AdminWelcomeController() {
    }

    @PostConstruct
    private void postConstruct() {
        LOG.info("AdminWelcomeController.postConstruct");
        // Fetch customers based on the currently authenticated user
        user = usrSer.findByUsername(loginController.getAuthenticatedUser());
        LOG.info("AdminWelcomeController.postConstruct: " + user.toString());

    }

    /**
     *
     */
    public void refreshAdminModel() {
        user = usrSer.findByUsername(loginController.getAuthenticatedUser());
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }


}
