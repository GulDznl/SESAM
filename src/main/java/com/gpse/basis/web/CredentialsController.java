package com.gpse.basis.web;

import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Pair;
import org.springframework.web.bind.annotation.*;

import java.security.KeyPair;
import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class CredentialsController
{

    private CredentialService service;

    @Autowired
    public CredentialsController(CredentialService service)
    {
        this.service = service;
    }

    @GetMapping("/credentials")
    public List<Credential> showCredentialList()
    {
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
    public Credential createCredential(@RequestBody CredentialRequest request) {

        List<Pair<CredentialSchemeAttribute, Object>> attributes = new ArrayList<>();

        List<CredentialAttributeRequest> credentialAttributeRequests = request.getAttributes();

        for(CredentialAttributeRequest credentialAttributeRequest : credentialAttributeRequests) {
            Pair<CredentialSchemeAttribute, Object> pair = Pair.of(credentialAttributeRequest.getAttribute(),
                    credentialAttributeRequest.getValue());
            attributes.add(pair);
        }

        return service.createCredential(request.getCredentialScheme(), attributes);
    }

    @PostMapping("/createCredential3")
    public Credential createCredential(CredentialSchemeAttribute credentialSchemeAttribute, String[] values) {

        return null;
        //return service.createCredential(request.getCredentialScheme(), request.getAttributes());
    }
}
