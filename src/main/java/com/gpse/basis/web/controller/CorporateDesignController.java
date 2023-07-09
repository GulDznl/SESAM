package com.gpse.basis.web.controller;

import com.gpse.basis.domain.corporate_design.CorporateDesign;
import com.gpse.basis.domain.corporate_design.CorporateDesignNotFoundException;
import com.gpse.basis.domain.corporate_design.CorporateDesignService;
import com.gpse.basis.web.cmd.CorporateDesignCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller-Klasse fuer Corporate Design.
 */
@RestController
@CrossOrigin
@RequestMapping("/api")
public class CorporateDesignController {

    @Autowired
    private CorporateDesignService service;

    public CorporateDesignController(final CorporateDesignService service) {
        this.service = service;
    }

    /**
     * Gibt die CorporateDesign-Liste zurück.
     * @return : CorporateDesign-Liste
     */
    @GetMapping("/design")
    public List<CorporateDesign> showDesigns() {

        final List<CorporateDesign> designs = service.getDesigns();
        return designs;
    }

    /**
     * Gibt CorporateDesign zurück.
     * @param companyName : companyName des Unternehmens
     * @return : CorporateDesign
     * @throws CorporateDesignNotFoundException
     */
    @GetMapping("/design/{companyName}")
    public CorporateDesign showDesign(@PathVariable("companyName") final String companyName)
            throws CorporateDesignNotFoundException {
        if(service.getDesignByUsername(companyName).isPresent()) {
            return service.getDesignByUsername(companyName).get();
        } else {
            throw new CorporateDesignNotFoundException("Design not found");
        }
    }

    /**
     * Aktualisiert das Impressum.
     * @param designCmd :  Daten vom Frontend
     * @throws CorporateDesignNotFoundException
     */
    @PutMapping("/design/updateImpressum")
    public void updateImpressum(@RequestBody final CorporateDesignCmd designCmd) throws CorporateDesignNotFoundException {

        //System.out.println("getCompanyName: " +  designCmd.getStreet());

        service.updateImpressum(designCmd.getCompanyName(),
                designCmd.getStreet(), designCmd.getCity(),
                designCmd.getStreetNumber(),
                designCmd.getPostCode(),
                designCmd.getEmail(),
                designCmd.getPhoneNumber());
    }

    /**
     * Aktualisiert Farben.
     * @param designCmd :  Daten vom Frontend
     * @throws CorporateDesignNotFoundException
     */
    @PutMapping("/design/updateColors")
    public void updateColors(@RequestBody final CorporateDesignCmd designCmd) throws CorporateDesignNotFoundException {

        /*System.out.println("-----getCompanyName: " +  designCmd.getCompanyName());
        System.out.println("-----getBackgroundColor: " +  designCmd.getBackgroundColor());
        System.out.println("-----getForegroundColor: " +  designCmd.getForegroundColor());
        System.out.println("-----getFontColor: " +  designCmd.getFontColor());*/

        service.updateColors(designCmd.getCompanyName(),
                designCmd.getBackgroundColor(),
                designCmd.getForegroundColor(),
                designCmd.getFontColor());
    }

    /**
     * Aktualisiert Farben.
     * @param designCmd :  Daten vom Frontend
     * @throws CorporateDesignNotFoundException
     */
    @PutMapping("/design/updateName")
    public void updateName(@RequestBody final CorporateDesignCmd designCmd) throws CorporateDesignNotFoundException {

        service.updateName(designCmd.getCompanyName(),
                designCmd.getWebsiteName());
    }

    /**
     * Aktualisiert Logo.
     * @param designCmd :  Daten vom Frontend
     * @throws CorporateDesignNotFoundException
     */
    @PutMapping("/design/updateLogo")
    public void updateLogo(@RequestBody final CorporateDesignCmd designCmd) throws CorporateDesignNotFoundException {

        service.updateLogo(designCmd.getCompanyName(),
                designCmd.getLogo());
    }
}
