package com.gpse.basis.domain.credentials;

import com.gpse.basis.domain.credentials.CredentialAttributeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementiert die Methoden von CredentialAttributeService.
 */
@Service
public class CredentialAttributeServiceImpl implements CredentialAttributeService {


    private final CredentialAttributeRepository credentialAttributeRepository;

    @Autowired
    public CredentialAttributeServiceImpl(final CredentialAttributeRepository credentialAttributeRepository) {
        this.credentialAttributeRepository = credentialAttributeRepository;
    }

    @Override
    public List<CredentialAttribute> getList() {

        final List<CredentialAttribute> credentialList = new ArrayList<>();

        this.credentialAttributeRepository.findAll().forEach(credentialList::add);

        return credentialList;
    }

    @Override
    public Optional<CredentialAttribute> getById(Long id) {
        return this.credentialAttributeRepository.findById(id);
    }


    @Override
    public CredentialAttribute create(String name, String value, String datatype, String clientRep) {
        final CredentialAttribute credentialAttribute = new CredentialAttribute(name, value, datatype, clientRep);

        final CredentialAttribute saved = this.credentialAttributeRepository.save(credentialAttribute);
        return saved;
    }
}
