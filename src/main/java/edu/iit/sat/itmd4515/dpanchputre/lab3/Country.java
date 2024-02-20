/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.iit.sat.itmd4515.dpanchputre.lab3;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 *
 * @author me
 */
@Entity
public class Country {
    
    @Id
    @NotNull @Size(min = 3, max = 3, message = "Must be 3 letters and Uppercase")
    private String code;
    @NotBlank
    private String name;
    @NotBlank
    private String continent;
    @NotBlank
    private String region;
    @Positive
    private Double surfaceArea;
    @Positive
    private Integer indepYear;
    @Positive
    private Integer population;
    @Positive
    private Double lifeExpectancy;
    @Positive
    private Double gnp;
    @Positive
    private Double gnpOld;
    @NotBlank
    private String localName;
    @NotBlank
    private String govtForm;
    @NotNull
    private String headOfState;
    @Positive
    private Integer capital;
    @NotBlank @Size(min = 2, max = 2, message = "Must be 2 letters and Uppercase")
    private String code2;

    public Country(String code, String name, String continent, String region, Double surfaceArea, Integer indepYear, Integer population, Double lifeExpectancy, Double gnp, Double gnpOld, String localName, String govtForm, String headOfState, Integer capital, String code2) {
        this.code = code;
        this.name = name;
        this.continent = continent;
        this.region = region;
        this.surfaceArea = surfaceArea;
        this.indepYear = indepYear;
        this.population = population;
        this.lifeExpectancy = lifeExpectancy;
        this.gnp = gnp;
        this.gnpOld = gnpOld;
        this.localName = localName;
        this.govtForm = govtForm;
        this.headOfState = headOfState;
        this.capital = capital;
        this.code2 = code2;
    }

    public Country(){}
    
    /**
     * Get the value of code
     *
     * @return the value of code
     */
    public String getCode() {
        return code;
    }

    /**
     * Set the value of code
     *
     * @param code new value of code
     */
    public void setCode(String code) {
        this.code = code;
    }


    /**
     * Get the value of name
     *
     * @return the value of name
     */
    public String getName() {
        return name;
    }

    /**
     * Set the value of name
     *
     * @param name new value of name
     */
    public void setName(String name) {
        this.name = name;
    }


    /**
     * Get the value of continent
     *
     * @return the value of continent
     */
    public String getContinent() {
        return continent;
    }

    /**
     * Set the value of continent
     *
     * @param continent new value of continent
     */
    public void setContinent(String continent) {
        this.continent = continent;
    }


    /**
     * Get the value of region
     *
     * @return the value of region
     */
    public String getRegion() {
        return region;
    }

    /**
     * Set the value of region
     *
     * @param region new value of region
     */
    public void setRegion(String region) {
        this.region = region;
    }


    /**
     * Get the value of surfaceArea
     *
     * @return the value of surfaceArea
     */
    public Double getSurfaceArea() {
        return surfaceArea;
    }

    /**
     * Set the value of surfaceArea
     *
     * @param surfaceArea new value of surfaceArea
     */
    public void setSurfaceArea(Double surfaceArea) {
        this.surfaceArea = surfaceArea;
    }


    /**
     * Get the value of indepYear
     *
     * @return the value of indepYear
     */
    public Integer getIndepYear() {
        return indepYear;
    }

    /**
     * Set the value of indepYear
     *
     * @param indepYear new value of indepYear
     */
    public void setIndepYear(Integer indepYear) {
        this.indepYear = indepYear;
    }


    /**
     * Get the value of population
     *
     * @return the value of population
     */
    public Integer getPopulation() {
        return population;
    }

    /**
     * Set the value of population
     *
     * @param population new value of population
     */
    public void setPopulation(Integer population) {
        this.population = population;
    }


    /**
     * Get the value of lifeExpectancy
     *
     * @return the value of lifeExpectancy
     */
    public Double getLifeExpectancy() {
        return lifeExpectancy;
    }

    /**
     * Set the value of lifeExpectancy
     *
     * @param lifeExpectancy new value of lifeExpectancy
     */
    public void setLifeExpectancy(Double lifeExpectancy) {
        this.lifeExpectancy = lifeExpectancy;
    }


    /**
     * Get the value of gnp
     *
     * @return the value of gnp
     */
    public Double getGnp() {
        return gnp;
    }

    /**
     * Set the value of gnp
     *
     * @param gnp new value of gnp
     */
    public void setGnp(Double gnp) {
        this.gnp = gnp;
    }


    /**
     * Get the value of gnpOld
     *
     * @return the value of gnpOld
     */
    public Double getGnpOld() {
        return gnpOld;
    }

    /**
     * Set the value of gnpOld
     *
     * @param gnpOld new value of gnpOld
     */
    public void setGnpOld(Double gnpOld) {
        this.gnpOld = gnpOld;
    }


    /**
     * Get the value of localName
     *
     * @return the value of localName
     */
    public String getLocalName() {
        return localName;
    }

    /**
     * Set the value of localName
     *
     * @param localName new value of localName
     */
    public void setLocalName(String localName) {
        this.localName = localName;
    }


    /**
     * Get the value of govtForm
     *
     * @return the value of govtForm
     */
    public String getGovtForm() {
        return govtForm;
    }

    /**
     * Set the value of govtForm
     *
     * @param govtForm new value of govtForm
     */
    public void setGovtForm(String govtForm) {
        this.govtForm = govtForm;
    }


    /**
     * Get the value of headOfState
     *
     * @return the value of headOfState
     */
    public String getHeadOfState() {
        return headOfState;
    }

    /**
     * Set the value of headOfState
     *
     * @param headOfState new value of headOfState
     */
    public void setHeadOfState(String headOfState) {
        this.headOfState = headOfState;
    }


    /**
     * Get the value of capital
     *
     * @return the value of capital
     */
    public Integer getCapital() {
        return capital;
    }

    /**
     * Set the value of capital
     *
     * @param capital new value of capital
     */
    public void setCapital(Integer capital) {
        this.capital = capital;
    }


    /**
     * Get the value of code2
     *
     * @return the value of code2
     */
    public String getCode2() {
        return code2;
    }

    /**
     * Set the value of code2
     *
     * @param code2 new value of code2
     */
    public void setCode2(String code2) {
        this.code2 = code2;
    }

    @Override
    public String toString() {
        return "Country{" + "code=" + code + ", name=" + name + ", continent=" + continent + ", region=" + region + ", surfaceArea=" + surfaceArea + ", indepYear=" + indepYear + ", population=" + population + ", lifeExpectancy=" + lifeExpectancy + ", gnp=" + gnp + ", gnpOld=" + gnpOld + ", localName=" + localName + ", govtForm=" + govtForm + ", headOfState=" + headOfState + ", capital=" + capital + ", code2=" + code2 + '}';
    }
    
    

}
