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


}
