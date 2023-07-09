package com.gpse.basis;

import com.gpse.basis.domain.corporate_design.CorporateDesign;
import com.gpse.basis.domain.corporate_design.CorporateDesignRepository;
import com.gpse.basis.domain.corporate_design.CorporateDesignServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class CorporateDesignServiceImplTest {

    @Mock
    private CorporateDesignRepository corporateDesignRepository;

    @InjectMocks
    private CorporateDesignServiceImpl corporateDesignService;

    public CorporateDesignServiceImplTest() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Szenario: Admin klickt auf den Websitename "SESAM" und ändert es als "Telekom"
     * Neuer Name wird in das Backend geschickt. Corporate Design wird anhand seines
     * Companyname in der Datenbank gefunden und sein neuer Name wird gespeichert.
     */
    @Test
    public void testUpdateName() {
        // Mock-Daten
        String companyName = "GP-SE Gruppe 4.1 GmbH";
        String websiteName = "Telekom";

        // Mock des vorhandenen Datens
        CorporateDesign existingDesign = new CorporateDesign("GP-SE Gruppe 4.1 GmbH",
                                                            "Universitätsstraße",
                                                            "Bielefeld",
                                                            25,
                                                            33615,
                                                            "info@companyname.com",
                                                            12345L,
                                                            "SESAM",
                                                            "#f0c7d7",
                                                            "#f0518e",
                                                            "#000000",
                                                            "src/main/resources/logo/telekomLogo.png");

        when(corporateDesignRepository.findById(companyName)).thenReturn(java.util.Optional.of(existingDesign));

        // Aufruf der updateName-Methode
        corporateDesignService.updateName(companyName, websiteName);

        // Überprüfung der Methodenaufrufe und Änderungen
        verify(corporateDesignRepository, times(1)).findById(companyName);
        verify(corporateDesignRepository, times(1)).save(existingDesign);

        // Überprüfung der Aktualisierungen der Daten
        assertEquals(websiteName, existingDesign.getWebsiteName());
    }

    /**
     * Szenario: Admin klickt auf den Edit-Button und ändert Impressum-Informationen. Neue
     * Informationen werden in das Backend geschickt. Corporate Design wird anhand seines
     * Companyname in der Datenbank gefunden und neue Impressum-Informationen werden gespeichert.
     */
    @Test
    public void testUpdateImpressum() {
        // Mock-Daten
        String companyName = "GP-SE Gruppe 4.1 GmbH";
        String street = "Hauptstraße";
        String city = "Düsseldorf";
        int streetNumber = 18;
        int postCode = 40597;
        String email = "info@telekomduesseldorf.com";
        Long phoneNumber = 54321L;

        // Mock des vorhandenen Datens
        CorporateDesign existingDesign = new CorporateDesign("GP-SE Gruppe 4.1 GmbH",
                "Universitätsstraße",
                "Bielefeld",
                25,
                33615,
                "info@companyname.com",
                12345L,
                "SESAM",
                "#f0c7d7",
                "#f0518e",
                "#000000",
                "src/main/resources/logo/telekomLogo.png");

        when(corporateDesignRepository.findById(companyName)).thenReturn(java.util.Optional.of(existingDesign));

        // Aufruf der updateName-Methode
        corporateDesignService.updateImpressum(companyName,
                street,
                city,
                streetNumber,
                postCode,
                email,
                phoneNumber);

        // Überprüfung der Methodenaufrufe und Änderungen
        verify(corporateDesignRepository, times(1)).findById(companyName);
        verify(corporateDesignRepository, times(1)).save(existingDesign);

        // Überprüfung der Aktualisierungen der Daten
        assertEquals(street, existingDesign.getStreet());
        assertEquals(city, existingDesign.getCity());
        assertEquals(streetNumber, existingDesign.getStreetNumber());
        assertEquals(postCode, existingDesign.getPostCode());
        assertEquals(email, existingDesign.getEmail());
        assertEquals(phoneNumber, existingDesign.getPhoneNumber());
    }

    /**
     * Szenario: Admin klickt auf die Farben-Buttons und ändert die Farben in Frontend.
     * Neue Farben werden in das Backend geschickt. Corporate Design wird anhand seines
     * Companyname in der Datenbank gefunden und seine neuen Farben werden gespeichert.
     */
    @Test
    public void testUpdateColors() {
        // Mock-Daten
        String companyName = "GP-SE Gruppe 4.1 GmbH";
        String backgroundColor = "#b0a9ab";
        String foregroundColor = "#5451f0";
        String fontColor = "#383535";

        // Mock des vorhandenen Datens
        CorporateDesign existingDesign = new CorporateDesign("GP-SE Gruppe 4.1 GmbH",
                "Universitätsstraße",
                "Bielefeld",
                25,
                33615,
                "info@companyname.com",
                12345L,
                "SESAM",
                "#f0c7d7",
                "#f0518e",
                "#000000",
                "src/main/resources/logo/telekomLogo.png");

        when(corporateDesignRepository.findById(companyName)).thenReturn(java.util.Optional.of(existingDesign));

        // Aufruf der updateName-Methode
        corporateDesignService.updateColors(companyName, backgroundColor, foregroundColor, fontColor);

        // Überprüfung der Methodenaufrufe und Änderungen
        verify(corporateDesignRepository, times(1)).findById(companyName);
        verify(corporateDesignRepository, times(1)).save(existingDesign);

        // Überprüfung der Aktualisierungen der Daten
        assertEquals(backgroundColor, existingDesign.getBackgroundColor());
        assertEquals(foregroundColor, existingDesign.getForegroundColor());
        assertEquals(fontColor, existingDesign.getFontColor());
    }

}
