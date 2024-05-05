/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.web;

import edu.iit.sat.itmd4515.dpanchputre.security.User;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.security.enterprise.AuthenticationStatus;
import static jakarta.security.enterprise.AuthenticationStatus.NOT_DONE;
import static jakarta.security.enterprise.AuthenticationStatus.SEND_CONTINUE;
import static jakarta.security.enterprise.AuthenticationStatus.SEND_FAILURE;
import static jakarta.security.enterprise.AuthenticationStatus.SUCCESS;
import jakarta.security.enterprise.SecurityContext;
import jakarta.security.enterprise.authentication.mechanism.http.AuthenticationParameters;
import jakarta.security.enterprise.credential.Credential;
import jakarta.security.enterprise.credential.Password;
import jakarta.security.enterprise.credential.UsernamePasswordCredential;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author me
 */
@Named
@RequestScoped
public class LoginController {

    private static final Logger LOG = Logger.getLogger(LoginController.class.getName());

    @Inject
    SecurityContext securityContext;
    @Inject
    FacesContext facesContext;

    //Model
    private User user;

    public LoginController() {
    }

    @PostConstruct
    public void postContruct() {
        LOG.info("LoginContoller.postConstruct");

        //Initialize
        user = new User();
    }
    
    //helper methods
    public String getAuthenticatedUser(){
        return securityContext.getCallerPrincipal().getName();
    }
    
    /**
     *
     * @return
     */
    public boolean isOwner(){
        return securityContext.isCallerInRole("OWNER_ROLE");
    }

    /**
     *
     * @return
     */
    public boolean isInv(){
        return securityContext.isCallerInRole("INV_ROLE");
    }

    /**
     *
     * @return
     */
    public boolean isAdmin(){
        return securityContext.isCallerInRole("ADMIN_ROLE");
    }
    

    //Action method
    public String doLogin() {

        LOG.info("LoginContoller.doLogin");
        
        HttpServletRequest request = (HttpServletRequest) facesContext.getExternalContext().getRequest();
        HttpServletResponse response = (HttpServletResponse) facesContext.getExternalContext().getResponse();

        Credential cred = new UsernamePasswordCredential(this.user.getUserName(), new Password(this.user.getPassword()));
        AuthenticationStatus status = securityContext.authenticate(
                request,
                response,
                AuthenticationParameters.withParams().credential(cred)
        );
        
        switch(status)
        {
            case SUCCESS:
                LOG.info(status.toString());
                break;
                
            case SEND_FAILURE:
                LOG.info("Login failed!" + status.toString());
                return "/error.xhtml";
                
            case NOT_DONE:
                LOG.info("Not Done!" + status.toString());
                return "/error.xhtml";
                
            case SEND_CONTINUE:
                LOG.info(status.toString());
                break;
        }
        return "/welcome.xhtml?faces-redirect=true";
    }

    public String doLogout() {

        LOG.info("LoginContoller.doLogout");
        
         try {
            HttpServletRequest request = (HttpServletRequest) facesContext.getExternalContext().getRequest();
            request.logout();

        } catch (ServletException ex) {
            LOG.log(Level.SEVERE, null, ex);
        }

        return "/login.xhtml?faces-redirect=true";
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}