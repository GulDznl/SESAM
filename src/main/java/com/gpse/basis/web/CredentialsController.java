package com.gpse.basis.web;

import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

}
