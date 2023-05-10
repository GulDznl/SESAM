package com.gpse.basis.web;

import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialAttribute;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.domain.Rest.IssueCredentialController;
import com.gpse.basis.web.cmd.CredentialAttributeCmd;
import com.gpse.basis.web.cmd.CredentialCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Pair;
import org.springframework.web.bind.annotation.*;

import java.security.KeyPair;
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
    public Credential showCredential(@PathVariable("id") final Long id) {
        if (service.getCredentialById(id).isPresent()) {
            return service.getCredentialById(id).get();
        } else {
            throw new BadRequestException();
        }
    }

    @PostMapping("/createCredential")
    public String createCredential(@RequestBody CredentialRequest request) {

        List<Pair<CredentialSchemeAttribute, Object>> attributes = new ArrayList<>();

        List<CredentialAttributeRequest> credentialAttributeRequests = request.getAttributes();

        for (CredentialAttributeRequest credentialAttributeRequest : credentialAttributeRequests) {
            Pair<CredentialSchemeAttribute, Object> pair = Pair.of(credentialAttributeRequest.getAttribute(),
                    credentialAttributeRequest.getValue());
            attributes.add(pair);
        }

        Credential credential = service.createCredential(request.getCredentialScheme(), attributes);

        IssueCredentialController issueCredentialController = new IssueCredentialController();
        String response = issueCredentialController.issueCredential(credential);

        return response;
    }

    @PostMapping("/newCredential")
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
