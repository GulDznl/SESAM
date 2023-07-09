package com.gpse.basis.domain.credentialMapping;

import com.gpse.basis.domain.credentials.Credential;
import com.gpse.basis.web.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implemenitert die Methoden von CredentialMappingService.
 */
@Service
public class CredentialMappingServiceImpl implements CredentialMappingService {

    private final CredentialMappingRepository mappingRepository;

    @Autowired
    public CredentialMappingServiceImpl(CredentialMappingRepository repo) {
        mappingRepository = repo;
    }

    @Override
    public Optional<List<Credential>> getMappingListById(Long id) throws CredentialMappingNotFoundException {
        Optional<CredentialMapping> mapping = Optional.ofNullable(mappingRepository.findById(id).orElseThrow(
                () -> new CredentialMappingNotFoundException("CredentialMapping with id " + id + " not found.")));
        return Optional.ofNullable(mapping.get().credentials);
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
        CredentialMapping mapping = mappingRepository.findById(Long.valueOf(id)).orElseThrow(BadRequestException::new);
        mapping.setCredentials(credentials);
        return mappingRepository.save(mapping);
    }
}
