package com.gpse.basis.domain.corporate_design;

import java.util.*;

/**
 * Interface für CorporateDesignService.
 */
public interface CorporateDesignService {

    /**
     * Erstellt ein neues Coropate Design.
     * @param companyName : Name des Unternehmens.
     * @param street : Staße des Unternehmens.
     * @param city : Stadt des Unternehmens.
     * @param streetNumber : Straßennummer des Unternehmens.
     * @param postCode : PLZ des Unternehmens.
     * @param email : Email des Unternehmens.
     * @param phoneNumber : Handynummer des Unternehmens.
     * @param websiteName : Name der Seite
     * @param backgroundColor : Hintergrundfarbe der Seite.
     * @param foregroundColor : Vordergrundfarbe der Seite.
     * @param fontColor : Schriftfarbe der Seite.
     * @return : CorporateDesign
     */
    CorporateDesign createDesign(String companyName,
                                 String street,
                                 String city,
                                 int streetNumber,
                                 int postCode,
                                 String email,
                                 Long phoneNumber,
                                 String websiteName,
                                 String backgroundColor,
                                 String foregroundColor,
                                 String fontColor,
                                 String logo);

    /**
     * Gibt die Lister der Designs zurück.
     * @return : CorporateDesign-Liste
     */
    List<CorporateDesign> getDesigns();

    /**
     * Gibt den Corporate Design.
     * @param companyName : String Firmenname
     * @return : Corporate Design
     * @throws CorporateDesignNotFoundException
     */
    Optional<CorporateDesign> getDesignByUsername(String companyName)
            throws CorporateDesignNotFoundException;


    /**
     * Aktualisiert den Webseitenname.
     * @param companyName : Name des Unternehmens
     * @param websiteName : String Webseite-Name
     */
    void updateName(String companyName,
                    String websiteName) throws CorporateDesignNotFoundException;

    /**
     * Aktualisiert das Impressum.
     * @param companyName : Name des Unternehmens.
     * @param street : Staße des Unternehmens.
     * @param city : Stadt des Unternehmens.
     * @param streetNumber : Straßennummer des Unternehmens.
     * @param postCode : PLZ des Unternehmens.
     * @param email : Email des Unternehmens.
     * @param phoneNumber : Handynummer des Unternehmens.
     */
    void updateImpressum(String companyName,
                         String street,
                         String city,
                         int streetNumber,
                         int postCode,
                         String email,
                         Long phoneNumber) throws CorporateDesignNotFoundException;

    /**
     * Aktualisiert den Farben der Webseite.
     * @param companyName : Name des Unternehmens.
     * @param backgroundColor : Hintergrundfarbe der Seite.
     * @param foregroundColor : Vordergrundfarbe der Seite.
     * @param fontColor : Schriftfarbe der Seite.
     */
    void updateColors(String companyName,
                      String backgroundColor,
                      String foregroundColor,
                      String fontColor) throws CorporateDesignNotFoundException;

    /**
     * Aktualisiert das Logo der Website.
     * @param companyName : Name des Unternehmens.
     * @param logo : Logo der Website.
     * @throws CorporateDesignNotFoundException
     */
    void updateLogo(String companyName,
                    String logo) throws CorporateDesignNotFoundException;
}
