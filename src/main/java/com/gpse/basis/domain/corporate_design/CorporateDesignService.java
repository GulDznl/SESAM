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
    CorporateDesign createDesign(final String companyName,
                                  final String street,
                                  final String city,
                                  final int streetNumber,
                                  final int postCode,
                                  final String email,
                                  final Long phoneNumber,
                                  final String websiteName,
                                  final String backgroundColor,
                                  final String foregroundColor,
                                  final String fontColor);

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
    Optional<CorporateDesign> getDesignByUsername(final String companyName)
            throws CorporateDesignNotFoundException;


    /**
     * Aktualisiert den Webseitenname.
     * @param companyName : Name des Unternehmens
     * @param websiteName : String Webseite-Name
     */
    void updateName(final String companyName,
                     final String websiteName) throws CorporateDesignNotFoundException;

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
    void updateImpressum(final String companyName,
                          final String street,
                          final String city,
                          final int streetNumber,
                          final int postCode,
                          final String email,
                          final Long phoneNumber) throws CorporateDesignNotFoundException;

    /**
     * Aktualisiert den Farben der Webseite.
     * @param companyName : Name des Unternehmens.
     * @param backgroundColor : Hintergrundfarbe der Seite.
     * @param foregroundColor : Vordergrundfarbe der Seite.
     * @param fontColor : Schriftfarbe der Seite.
     */
    void updateColors(final String companyName,
                       final String backgroundColor,
                       final String foregroundColor,
                       final String fontColor) throws CorporateDesignNotFoundException;
}
