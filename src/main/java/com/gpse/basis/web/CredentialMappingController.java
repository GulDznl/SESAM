package com.gpse.basis.web;

import com.gpse.basis.domain.CredentialMapping.CredentialMapping;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.CredentialMapping.CredentialMappingService;
import com.gpse.basis.domain.Credentials.CredentialAttribute;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.web.cmd.CredentialAttributeCmd;
import com.gpse.basis.web.cmd.CredentialCmd;
import com.gpse.basis.web.cmd.CredentialMappingCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class CredentialMappingController {
    private CredentialMappingService mappingService;
    private CredentialService credentialService;

    @Autowired
    public CredentialMappingController(CredentialMappingService service, CredentialService credentialService){mappingService=service; this.credentialService = credentialService;}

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

    @PostMapping("/newMapping")
    public CredentialMapping store(@RequestBody CredentialMappingCmd credentialMappingCmd) { //<5>
        return mappingService.createCredentialMap(credentialMappingCmd.getTitle());

    }

    @PutMapping("/mappings/{id:\\d+}")
    public CredentialMapping update(@PathVariable("id") String id, @RequestBody CredentialMappingCmd mappingCmd){
//        List<Credential> credList = new ArrayList<>();
////        for(CredentialCmd cred :mappingCmd.getCredentials()){
////            credList.add(credentialService.getCredentialById(cred.))
////        }
//    return mappingService.changeCredentials(Long.getLong(id),mappingCmd.getCredentials());
        return null;
    }
}
