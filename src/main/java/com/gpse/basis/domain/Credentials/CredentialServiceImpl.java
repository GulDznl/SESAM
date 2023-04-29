package com.gpse.basis.domain.Credentials;

import com.gpse.basis.domain.Users.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CredentialServiceImpl implements CredentialService {

    private final CredentialRepository credentialRepository;
    @Autowired
    public CredentialServiceImpl(final CredentialRepository credentialRepository)
    {
        this.credentialRepository = credentialRepository;
    }

    @Override
    public List<Credential> getCredentialList()
    {
        final List<Credential> credentialList = new ArrayList<>();

        credentialRepository.findAll().forEach(credentialList::add);

        return credentialList;
    }

    @Override
    public Optional<Credential> getCredentialById(Long id)
    {
        return credentialRepository.findById(id);
    }

    @Override
    public Credential createCredential(Long id, String name,String description, ArrayList<String> attributes, ArrayList<String> knownAttributes)
    {
        final Credential newCredential = new Credential(id, name, description, attributes, knownAttributes);

        final Credential saved = credentialRepository.save(newCredential);
        return saved;

    }
}
