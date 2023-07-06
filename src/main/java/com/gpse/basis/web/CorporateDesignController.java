package com.gpse.basis.web;

import com.gpse.basis.domain.corporate_design.CorporateDesign;
import com.gpse.basis.domain.corporate_design.CorporateDesignNotFoundException;
import com.gpse.basis.domain.corporate_design.CorporateDesignService;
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

    @GetMapping("/design")
    public List<CorporateDesign> showDesigns() {

     List<CorporateDesign> designs = service.getDesigns();
        return designs;
    }

    @GetMapping("/design/{companyName}")
    public CorporateDesign showDesign(@PathVariable("companyName") final String companyName)
            throws CorporateDesignNotFoundException {
        if(service.getDesignByUsername(companyName).isPresent()) {
            return service.getDesignByUsername(companyName).get();
        } else {
            throw new CorporateDesignNotFoundException("Design not found");
        }
    }
}
