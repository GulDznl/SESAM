package com.gpse.basis.domain.CredentialScheme;

import com.gpse.basis.domain.Credentials.CredentialAttribute;
import com.gpse.basis.domain.Credentials.CredentialAttributeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CredentialSchemeAttributeServiceImpl implements CredentialSchemeAttributeService {

    private final CredentialSchemeAttributeRepository repository;

    @Autowired
    public CredentialSchemeAttributeServiceImpl(final CredentialSchemeAttributeRepository repository)
    {
        this.repository = repository;
    }


    @Override
    public List<CredentialSchemeAttribute> getList() {

        final List<CredentialSchemeAttribute> list = new ArrayList<>();

        this.repository.findAll().forEach(list::add);

        return list;
    }

    @Override
    public Optional<CredentialSchemeAttribute> getById(Long id) {
        return this.repository.findById(id);
    }

    @Override
    public CredentialSchemeAttribute create(String name, String datatype, String clientRepresentation) {

        final CredentialSchemeAttribute credentialSchemeAttribute = new CredentialSchemeAttribute(name, datatype, clientRepresentation);

        final CredentialSchemeAttribute saved = this.repository.save(credentialSchemeAttribute);
        return saved;
    }
}
