package com.gpse.basis.web.cmd;

import jakarta.persistence.Column;

public class CorporateDesignCmd {

    /*
   Name des Unternehmens.
   @Id: username des User ist eindeutig.
   @Column: bedeutet eine Spalte in der Datenbank.
   */
    private String companyName;

    /*
     Staße des Unternehmens.
     */
    private String street;

    /*
    Staße des Unternehmens.
     */
    private String city;

    /*
    Staßennummer des Unternehmens.
     */
    private int streetNumber;

    /*
    PLZ Staße des Unternehmens.
     */
    private int postCode;

    /* email des Unternehmens. */
    private String email;

    /* phoneNumber des Unternehmens. */
    private Long phoneNumber;

    /* Name der Seite. */
    private String websiteName;

    /* Hintergrundfarbe der Seite. */
    private String backgroundColor;

    /* Vordergrundfarbe der Seite. */
    private String foregroundColor;

    /* Schriftfarbe der Seite. */
    private String fontColor;


    /**
     * Get-Method für companyName des Unternehmens.
     * @return : String companyName
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Set-Method für companyName des Unternehmens.
     * @param companyName : String companyName
     */
    public void setCompanyName(final String companyName) {
        this.companyName = companyName;
    }

    /**
     * Get-Method für street des Unternehmens.
     * @return : String street
     */
    public String getStreet() {
        return street;
    }

    /**
     * Set-Method für street des Unternehmens.
     * @param street : String street
     */
    public void setStreet(final String street) {
        this.street = street;
    }

    /**
     * Get-Method für city des Unternehmens.
     * @return : String city
     */
    public String getCity() {
        return city;
    }

    /**
     * Set-Method für city des Unternehmens.
     * @param city : String city
     */
    public void setCity(final String city) {
        this.city = city;
    }

    /**
     * Get-Method für streetNumber des Unternehmens.
     * @return : Integer streetNumber
     */
    public int getStreetNumber() {
        return streetNumber;
    }

    /**
     * Set-Method für streetNumber des Unternehmens.
     * @param streetNumber : Integer streetNumber
     */
    public void setStreetNumber(final int streetNumber) {
        this.streetNumber = streetNumber;
    }

    /**
     * Get-Method für postCode des Unternehmens.
     * @return : Integer postCode
     */
    public int getPostCode() {
        return postCode;
    }

    /**
     * Set-Method für postCode des Unternehmens.
     * @param postCode : Integer postCode
     */
    public void setPostCode(final int postCode) {
        this.postCode = postCode;
    }

    /**
     * Get-Method für Email des Unternehmens.
     * @return : String Email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Get-Method für Email des Unternehmens.
     * @param email : String Email
     */
    public void setEmail(final String email) {
        this.email = email;
    }

    /**
     * Get-Method für phoneNumber des Unternehmens.
     * @return : Long phoneNumber
     */
    public Long getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Set-Method für phoneNumber des Unternehmens.
     * @param phoneNumber : Long phoneNumber
     */
    public void setPhoneNumber(final Long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Get-Method für den websiteName der Seite.
     * @return : String websiteName
     */
    public String getWebsiteName() {
        return websiteName;
    }

    /**
     * Set-Method für den websiteName der Seite.
     * @param websiteName : String websiteName
     */
    public void setWebsiteName(final String websiteName) {
        this.websiteName = websiteName;
    }

    /**
     * Get-Method für die backgroundColor der Seite.
     * @return : String backgroundColor
     */
    public String getBackgroundColor() {
        return backgroundColor;
    }

    /**
     * Set-Method für die backgroundColor der Seite.
     * @param backgroundColor : String backgroundColor
     */
    public void setBackgroundColor(final String backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    /**
     * Get-Method für die foregroundColor der Seite.
     * @return : String foregroundColor
     */
    public String getForegroundColor() {
        return foregroundColor;
    }

    /**
     * Set-Method für die foregroundColor der Seite.
     * @param foregroundColor : String foregroundColor
     */
    public void setForegroundColor(final String foregroundColor) {
        this.foregroundColor = foregroundColor;
    }

    /**
     * Get-Method für die fontColor der Seite.
     * @return : String fontColor
     */
    public String getFontColor() {
        return fontColor;
    }

    /**
     * Set-Method für die fontColor der Seite.
     * @param fontColor : String fontColor
     */
    public void setFontColor(final String fontColor) {
        this.fontColor = fontColor;
    }
}
