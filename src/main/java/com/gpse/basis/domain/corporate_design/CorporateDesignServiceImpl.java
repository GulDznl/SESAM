package com.gpse.basis.domain.corporate_design;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service für Corporate Design.
 */
@Service
public class CorporateDesignServiceImpl implements CorporateDesignService {

    private final CorporateDesignRepository corporateDesignRepository;

    @Autowired
    public CorporateDesignServiceImpl(CorporateDesignRepository corporateDesignRepository) {
        this.corporateDesignRepository = corporateDesignRepository;
    }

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
     * @param logo : Logo der Website
     */
    @Override
    public CorporateDesign createDesign(final String companyName,
                                        final String street,
                                        final String city,
                                        final int streetNumber,
                                        final int postCode,
                                        final String email,
                                        final Long phoneNumber,
                                        final String websiteName,
                                        final String backgroundColor,
                                        final String foregroundColor,
                                        final String fontColor,
                                        final String logo) {

        final CorporateDesign corporateDesign = new CorporateDesign(companyName,
                street,
                city,
                streetNumber,
                postCode,
                email,
                phoneNumber,
                websiteName,
                backgroundColor,
                foregroundColor,
                fontColor,
                logo);

        return corporateDesignRepository.save(corporateDesign);
    }

    /**
     * Gibt die Lister der Designs zurück.
     * @return : CorporateDesign-Liste
     */
    @Override
    public List<CorporateDesign> getDesigns() {
        final List<CorporateDesign> designs = new ArrayList<>();

        corporateDesignRepository.findAll().forEach(designs::add);

        return designs;
    }

    /**
     * Gibt den Corporate Design.
     * @param companyName : String Firmenname
     * @return : Corporate Design
     */
    @Override
    public Optional<CorporateDesign> getDesignByUsername(final String companyName) {
        return corporateDesignRepository.findById(companyName);
    }

    /**
     * Aktualisiert den Webseitenname.
     * @param websiteName : String Webseite-Name
     */
    @Override
    public void updateName(final String companyName,
                           final String websiteName) {

        final CorporateDesign corporateDesign = corporateDesignRepository.findById(companyName)
                .orElseThrow();

        corporateDesign.setWebsiteName(websiteName);

        corporateDesignRepository.save(corporateDesign);
    }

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
    @Override
    public void updateImpressum(final String companyName,
                                final String street,
                                final String city,
                                final int streetNumber,
                                final int postCode,
                                final String email,
                                final Long phoneNumber) {

        final CorporateDesign corporateDesign = corporateDesignRepository.findById(companyName)
                .orElseThrow();

        corporateDesign.setCompanyName(companyName);
        corporateDesign.setStreet(street);
        corporateDesign.setCity(city);
        corporateDesign.setStreetNumber(streetNumber);
        corporateDesign.setPostCode(postCode);
        corporateDesign.setEmail(email);
        corporateDesign.setPhoneNumber(phoneNumber);

        corporateDesignRepository.save(corporateDesign);

    }

    /**
     * Aktualisiert den Farben der Webseite.
     * @param backgroundColor : Hintergrundfarbe der Seite.
     * @param foregroundColor : Vordergrundfarbe der Seite.
     * @param fontColor : Schriftfarbe der Seite.
     */
    @Override
    public void updateColors(final String companyName,
                             final String backgroundColor,
                             final String foregroundColor,
                             final String fontColor) {

        final CorporateDesign corporateDesign = corporateDesignRepository.findById(companyName)
                .orElseThrow();

        corporateDesign.setCompanyName(companyName);
        corporateDesign.setBackgroundColor(backgroundColor);
        corporateDesign.setForegroundColor(foregroundColor);
        corporateDesign.setFontColor(fontColor);

        corporateDesignRepository.save(corporateDesign);

    }

    /**
     *
     * @param companyName : Name des Unternehmens.
     * @param logo : Logo der Website.
     */
    @Override
    public void updateLogo(final String companyName,
                           final String logo) {

        final CorporateDesign corporateDesign = corporateDesignRepository.findById(companyName)
                .orElseThrow();

        corporateDesign.setLogo(logo);

        corporateDesignRepository.save(corporateDesign);

    }
}
