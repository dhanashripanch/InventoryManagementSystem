/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.lab3;

import jakarta.annotation.Resource;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.HeuristicMixedException;
import jakarta.transaction.HeuristicRollbackException;
import jakarta.transaction.NotSupportedException;
import jakarta.transaction.RollbackException;
import jakarta.transaction.SystemException;
import jakarta.transaction.UserTransaction;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sql.DataSource;

/**
 *
 * @author me
 */
@WebServlet(name = "CountryServlet", urlPatterns = {"/country"})
public class CountryServlet extends HttpServlet {

    @Resource(name = "java:app/jdbc/itmd4515DS")
    DataSource ds;

    @Resource
    Validator validator;

    @PersistenceContext(name = "itmd4515PU")
    EntityManager em;

    @Resource
    UserTransaction tx;

    private static final Logger LOG = Logger.getLogger(CountryServlet.class.getName());

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("CountryServlet Inside doPost");

        String codeParam = req.getParameter("code");
        String nameParam = req.getParameter("name");
        String continentParam = req.getParameter("continent");
        String regionParam = req.getParameter("region");
        String surfaceAreaParam = req.getParameter("surfaceArea");
        String indepYearParam = req.getParameter("indepYear");
        String populationParam = req.getParameter("population");
        String lifeExParam = req.getParameter("lifeExpectancy");
        String gnpParam = req.getParameter("gnp");
        String gnpOldParam = req.getParameter("gnpOld");
        String localNameParam = req.getParameter("localName");
        String govtFormParam = req.getParameter("govtForm");
        String headOfStateParam = req.getParameter("headOfState");
        String capitalParam = req.getParameter("capital");
        String code2Param = req.getParameter("code2");

        LOG.info("Code Param: " + codeParam);
        LOG.info("Name Param: " + nameParam);
        LOG.info("Continent Param: " + continentParam);
        LOG.info("Region Param: " + regionParam);
        LOG.info("Surface Area Param: " + surfaceAreaParam);
        LOG.info("Independence Year Param: " + indepYearParam);
        LOG.info("Population Param: " + populationParam);
        LOG.info("Life Expectancy Param: " + lifeExParam);
        LOG.info("GNP Param: " + gnpParam);
        LOG.info("GNP2 Param: " + gnpOldParam);
        LOG.info("Local Name Param: " + localNameParam);
        LOG.info("Govt Form Param: " + govtFormParam);
        LOG.info("Head of State Param: " + headOfStateParam);
        LOG.info("Capital Param: " + capitalParam);
        LOG.info("Code2 Param: " + code2Param);

        //Conversion of String/text data type from http to java data types. 
        Double area = null;
        if (surfaceAreaParam != null && !surfaceAreaParam.isBlank()) {
            area = Double.parseDouble(surfaceAreaParam);
        }
        Integer year = null;
        if (indepYearParam != null && !indepYearParam.isBlank()) {
            year = Integer.parseInt(indepYearParam);
        }
        Integer population = null;
        if (populationParam != null && !populationParam.isBlank()) {
            population = Integer.parseInt(populationParam);
        }
        Double lifeEx = null;
        if (lifeExParam != null && !lifeExParam.isBlank()) {
            lifeEx = Double.parseDouble(lifeExParam);
        }
        Double gnp = null;
        if (gnpParam != null && !gnpParam.isBlank()) {
            gnp = Double.parseDouble(gnpParam);
        }
        Double gnpOld = null;
        if (gnpOldParam != null && !gnpOldParam.isBlank()) {
            gnpOld = Double.parseDouble(gnpOldParam);
        }
        Integer capit = null;
        if (capitalParam != null && !capitalParam.isBlank()) {
            capit = Integer.parseInt(capitalParam);
        }

        //Building a POJO, i.e. a Country
        Country c = new Country(codeParam, nameParam, continentParam, regionParam, area, year, population, lifeEx, gnp, gnpOld, localNameParam, govtFormParam, headOfStateParam, capit, code2Param);

        Set<ConstraintViolation<Country>> violations = validator.validate(c);

        if (violations.size() > 0) {
            //invalid

            LOG.info("Customer has FAILED Validation. These are the violations: ");

            for (ConstraintViolation<Country> violation : violations) {
                LOG.info(violation.toString());
            }
            req.setAttribute("country", c);
            req.setAttribute("violations", violations);
            RequestDispatcher rd = req.getRequestDispatcher("country.jsp");
            rd.forward(req, resp);
        } else {
            //valid
            LOG.info("Customer has PASSED Validation.");

            //createAJDBCCountry(c);
            createAJPACountry(c);

            req.setAttribute("country", c);
            RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/confirmation.jsp");
            rd.forward(req, resp);
        }

        LOG.info("POJO Post Conversion values: " + c.toString());

    }

    private void createAJPACountry(Country c) {
        try {
            tx.begin();
            em.persist(c);
            try {
                tx.commit();
            } catch (RollbackException ex) {
                Logger.getLogger(CountryServlet.class.getName()).log(Level.SEVERE, null, ex);
            } catch (HeuristicMixedException ex) {
                Logger.getLogger(CountryServlet.class.getName()).log(Level.SEVERE, null, ex);
            } catch (HeuristicRollbackException ex) {
                Logger.getLogger(CountryServlet.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SecurityException ex) {
                Logger.getLogger(CountryServlet.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IllegalStateException ex) {
                Logger.getLogger(CountryServlet.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (NotSupportedException ex) {
            Logger.getLogger(CountryServlet.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SystemException ex) {
            Logger.getLogger(CountryServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void createAJDBCCountry(Country c) {
        String query = "insert into country" + "(Code,Name,Continent,Region,SurfaceArea,IndepYear,Population,LifeExpectancy,GNP,GNPOld,LocalName,GovernmentForm,HeadOfState,Capital,Code2)" + "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection con = ds.getConnection(); PreparedStatement ps = con.prepareStatement(query);) {
            ps.setString(1, c.getCode());
            ps.setString(2, c.getName());
            ps.setString(3, c.getContinent());
            ps.setString(4, c.getRegion());
            ps.setDouble(5, c.getSurfaceArea());
            ps.setInt(6, c.getIndepYear());
            ps.setInt(7, c.getPopulation());
            ps.setDouble(8, c.getLifeExpectancy());
            ps.setDouble(9, c.getGnp());
            ps.setDouble(10, c.getGnpOld());
            ps.setString(11, c.getLocalName());
            ps.setString(12, c.getGovtForm());
            ps.setString(13, c.getHeadOfState());
            ps.setInt(14, c.getCapital());
            ps.setString(15, c.getCode2());

            ps.executeUpdate();
        } catch (SQLException ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOG.info("CountryServlet Inside doGet");
        resp.sendRedirect(req.getContextPath() + "/customer.jsp");
    }

}
