package com.gpse.basis.domain.Credentials;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CredentialServiceImpl implements CredentialService{

    private final CredentialRepository credentialRepository;
    @Autowired
    public CredentialServiceImpl(final CredentialRepository credentialRepository) {
        this.credentialRepository = credentialRepository;
    }

    @Override
    public List<Credential> getCredentialList() {
        final List<Credential> credentialList = new ArrayList<>();

        credentialRepository.findAll().forEach(credentialList::add);

        return credentialList;
    }
}
