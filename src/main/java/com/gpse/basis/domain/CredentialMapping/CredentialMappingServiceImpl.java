package com.gpse.basis.domain.CredentialMapping;

import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.web.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class CredentialMappingServiceImpl implements CredentialMappingService {

    private final CredentialMappingRepository mappingRepository;
@Autowired
    public CredentialMappingServiceImpl(CredentialMappingRepository repo){
        mappingRepository = repo;
    }
    @Override
    public Optional<List<Credential>> getMappingListById(Long id) {
        Optional<CredentialMapping> mapping = mappingRepository.findById(id);
        Optional<List<Credential>> list = Optional.ofNullable(mapping.get().credentials);
        return list;
    }

    @Override
    public List<CredentialMapping> getAllMappings() {
        final List<CredentialMapping> mappings = new ArrayList<>();
        mappingRepository.findAll().forEach(mappings::add);
        return mappings;
    }

    @Override
    public CredentialMapping createCredentialMap(String name) {
    CredentialMapping newMap = new CredentialMapping(name);

        return mappingRepository.save(newMap);
    }

    @Override
    public CredentialMapping changeCredentials(String id, List<Credential> credentials) {
    System.out.println("Service ang"+id);
        System.out.println("Service ang in long"+Long.valueOf(id));
        System.out.println("Service cred length"+ credentials.size());
        CredentialMapping mapping = mappingRepository.findById(Long.valueOf(id)).orElseThrow(BadRequestException::new);
        mapping.setCredentials(credentials);
        return mappingRepository.save(mapping);
    }

}
