package com.gpse.basis.web;

import com.gpse.basis.domain.CredentialMapping.CredentialMapping;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.CredentialMapping.CredentialMappingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class CredentialMappingController {
    private CredentialMappingService mappingService;

    @Autowired
    public CredentialMappingController(CredentialMappingService service){mappingService=service;}

    @GetMapping("/mappings")
    public List<CredentialMapping> showCredentialList()
    {
        return mappingService.getAllMappings();
    }

    @GetMapping("/mappings/{id:\\d+}")
    public List<Credential> showMappingList(@PathVariable("id") final Long id) {
        if (mappingService.getMappingListById(id).isPresent()) {
            return mappingService.getMappingListById(id).get();
        } else {
            throw new BadRequestException();
        }
    }
}
