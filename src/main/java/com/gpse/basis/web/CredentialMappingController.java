package com.gpse.basis.web;

import com.gpse.basis.domain.CredentialMapping.CredentialMapping;
import com.gpse.basis.domain.CredentialMapping.CredentialMappingNotFoundException;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.CredentialMapping.CredentialMappingService;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.web.cmd.CredentialMappingCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import javax.security.auth.login.CredentialNotFoundException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller für die CredentialMappings.
 */
@RestController
@CrossOrigin
@RequestMapping("/api")
public class CredentialMappingController {
    private final CredentialMappingService mappingService;
    private final CredentialService credentialService;

    @Autowired
    public CredentialMappingController(CredentialMappingService service, CredentialService credentialService) {
        mappingService = service;
        this.credentialService = credentialService;
    }

    /**
     * Gibt eine Liste aller CredentialMappings zurück.
     * @return Liste aller CredentialMappings
     */
    @GetMapping("/mappings")
    public List<CredentialMapping> showCredentialList() {
        return mappingService.getAllMappings();
    }

    /**
     * Gibt das CredentialMapping mit der angegebenen id zurück.
     * @param id
     * @return Das gesuchte CredentialMapping
     * @throws CredentialMappingNotFoundException
     */
    @GetMapping("/mappings/{id:\\d+}")
    public List<Credential> showMappingList(@PathVariable("id") final Long id)
            throws CredentialMappingNotFoundException {
        if (mappingService.getMappingListById(id).isPresent()) {
            return mappingService.getMappingListById(id).get();
        } else {
            throw new BadRequestException();
        }
    }

    /**
     * Speichert ein CredentialMapping in der Datenbank.
     * @param credentialMappingCmd
     * @return Das erstellte CredentialMapping
     */
    @PostMapping("/newMapping")
    @Secured("ADMIN")
    public CredentialMapping store(@RequestBody CredentialMappingCmd credentialMappingCmd) {
        return mappingService.createCredentialMap(credentialMappingCmd.getTitle());

    }

    /**
     * Fügt dem CredentialMapping mit der angegebenen id, die Credentials mit der angegebenen id hinzu.
     * @param id
     * @param newCredIDs
     * @return Das aktualisierte CredentialMapping
     * @throws CredentialNotFoundException
     */
    @PutMapping("/mappings/{id:\\d+}")
    @Secured("ADMIN")
    public CredentialMapping update(@PathVariable("id") String id, @RequestBody ArrayList<Long> newCredIDs)
            throws CredentialNotFoundException {

        int length = newCredIDs.size();
        List<Credential> credList = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            credList.add(credentialService.getCredentialById(newCredIDs.get(i)).orElseThrow(BadRequestException::new));
        }

        return mappingService.changeCredentials(id, credList);
    }
}

