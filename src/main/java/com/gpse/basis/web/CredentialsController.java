package com.gpse.basis.web;

import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialAttribute;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.domain.Rest.IssueCredentialController;
import com.gpse.basis.domain.Users.Users;
import com.gpse.basis.web.cmd.CredentialAttributeCmd;
import com.gpse.basis.web.cmd.CredentialCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import javax.security.auth.login.CredentialNotFoundException;
import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class CredentialsController {

    private CredentialService service;

    @Autowired
    public CredentialsController(CredentialService service) {
        this.service = service;
    }

    @GetMapping("/credentials")
    public List<Credential> showCredentialList() {
        List<Credential> credentials = service.getCredentialList();
        return credentials;
    }

    @GetMapping("/credentials/{id:\\d+}")
    public Credential showCredential(@PathVariable("id") final Long id) throws CredentialNotFoundException {
        if (service.getCredentialById(id).isPresent()) {
            return service.getCredentialById(id).get();
        } else {
            throw new BadRequestException();
        }
    }

    @GetMapping("/credentials/{id:\\d+}/issuers")
    public ResponseEntity<List<Users>> getCredentialIssuers(@PathVariable("id") final Long id) throws CredentialNotFoundException {
        if(service.getCredentialById(id).isPresent()) {
            return ResponseEntity.ok(service.getCredentialById(id).get().getIssuers());
        } else {
            throw new BadRequestException();
        }
    }


    @PostMapping("/createCredential")
    @Secured({"ISSUER", "ADMIN"})
    public String createCredential(@RequestBody CredentialRequest request) {

        IssueCredentialController issueCredentialController = new IssueCredentialController();
        String response = issueCredentialController.issueCredential(request);

        return response;
    }

    @PostMapping("/newCredential")
    @Secured({"ISSUER", "ADMIN"})
    public Credential store(@RequestBody CredentialCmd credentialCmd) { //<5>
        ArrayList<CredentialAttributeCmd> attList = credentialCmd.getAttributes();
        ArrayList<CredentialAttribute> attListNew = new ArrayList<>();

        for (CredentialAttributeCmd attribute : attList) {
            attListNew.add(new CredentialAttribute(attribute.getName(), attribute.getCredentialAttributeValue(), attribute.getDataType(), attribute.getClientRepresentation()));
            //       System.out.println(attribute.getName()+"," +attribute.getCredentialAttributeValue()+ "," +attribute.getDataType());
        }

        return service.createNewCredential(credentialCmd.getName(), "", attListNew);
    }
}
