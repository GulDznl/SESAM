package com.gpse.basis.web.controller;

import com.gpse.basis.domain.credentials.Credential;
import com.gpse.basis.domain.credentials.CredentialAttribute;
import com.gpse.basis.domain.credentials.CredentialAttributeService;
import com.gpse.basis.domain.credentials.CredentialService;
import com.gpse.basis.domain.users.Users;
import com.gpse.basis.web.BadRequestException;
import com.gpse.basis.web.CredentialRequest;
import com.gpse.basis.web.cmd.CredentialAttributeCmd;
import com.gpse.basis.web.cmd.CredentialCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import javax.security.auth.login.CredentialNotFoundException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller für die Credentials.
 */
@RestController
@CrossOrigin
@RequestMapping("/api")
public class CredentialsController {

    private CredentialService service;
    private CredentialAttributeService attributeService;

    @Autowired
    public CredentialsController(CredentialService service,CredentialAttributeService attributeService) {
        this.service = service;
        this.attributeService = attributeService;
    }

    /**
     * Gibt alle Credentials in der Datenbank zurück.
     * @return Liste aller Credentials
     */
    @GetMapping("/credentials")
    public List<Credential> showCredentialList() {
        List<Credential> credentials = service.getCredentialList();
        return credentials;
    }

    /**
     * Gibt das Credential mit der angegebenen id zurück.
     * @param id
     * @return Das gesuchte Credential
     * @throws CredentialNotFoundException
     */
    @GetMapping("/credentials/{id:\\d+}")
    public Credential showCredential(@PathVariable("id") final Long id) throws CredentialNotFoundException {
        if (service.getCredentialById(id).isPresent()) {
            return service.getCredentialById(id).get();
        } else {
            throw new BadRequestException();
        }
    }

    /**
     * Gibt alle Herausgeber zurück, die das Credential mit der angegebenen id ausstellen dürfen.
     * @param id
     * @return Liste von Usern
     * @throws CredentialNotFoundException
     */
    @GetMapping("/credentials/{id:\\d+}/issuers")
    public ResponseEntity<List<Users>> getCredentialIssuers(@PathVariable("id") final Long id)
            throws CredentialNotFoundException {
        if (service.getCredentialById(id).isPresent()) {
            return ResponseEntity.ok(service.getCredentialById(id).get().getIssuers());
        } else {
            throw new BadRequestException();
        }
    }

    /**
     * Erstellt eine Herausgabe für ein Credential.
     * @param request
     * @return ??
     */
    @PostMapping("/createCredential")
    //@Secured({"ISSUER", "ADMIN"})
    public String createCredential(@RequestBody CredentialRequest request) {

        IssueCredentialController issueCredentialController = new IssueCredentialController();
        String response = issueCredentialController.issueCredential(request);

        return response;
    }

    /**
     * Speichert ein neues Credential in der Datenbank.
     * @param credentialCmd
     * @return Das erstellte Credential
     */
    @PostMapping("/newCredential")
    @Secured({"ADMIN"})
    public Credential store(@RequestBody CredentialCmd credentialCmd) {
        ArrayList<CredentialAttributeCmd> attList = credentialCmd.getAttributes();
        ArrayList<CredentialAttribute> attListNew = new ArrayList<>();

        for (CredentialAttributeCmd attribute : attList) {
            attListNew.add(attributeService.create(attribute.getName(), attribute.getCredentialAttributeValue(),
                    attribute.getDataType(), attribute.getClientRepresentation()));
        }

        return service.createNewCredential(credentialCmd.getName(), credentialCmd.getDescription(), attListNew,credentialCmd.getScheme(),credentialCmd.getRequirements(),true);
    }

    @GetMapping("/credentials/{id:\\d+}/requirements")
    @Secured({"ISSUER", "ADMIN"})
    public ResponseEntity<List<String>> getCredentialRequirements(@PathVariable("id") final Long id)
            throws CredentialNotFoundException {
        if (service.getCredentialById(id).isPresent()) {
            return ResponseEntity.ok(service.getCredentialById(id).get().getRequirements());
        } else {
            throw new BadRequestException();
        }
    }
}
