package com.gpse.basis.domain.CredentialScheme;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementiert die Methoden von CredentialSchemeService.
 */
@Service
public class CredentialSchemeServiceImpl implements CredentialSchemeService {

    private final CredentialSchemeRepository credentialSchemeRepository;

    @Autowired
    public CredentialSchemeServiceImpl(final CredentialSchemeRepository credentialSchemeRepository) {
        this.credentialSchemeRepository = credentialSchemeRepository;
    }

    @Override
    public List<CredentialScheme> getCredentialSchemeList() {
        final List<CredentialScheme> credentialSchemeList = new ArrayList<>();

        credentialSchemeRepository.findAll().forEach(credentialSchemeList::add);

        return credentialSchemeList;
    }

    @Override
    public Optional<CredentialScheme> getCredentialSchemeById(Long id) {
        return credentialSchemeRepository.findById(id);
    }

    @Override
    public CredentialScheme createCredentialScheme(int id, String name, ArrayList<String> attributes) {
        final CredentialScheme newCredentialScheme = new CredentialScheme(id, name, attributes);

        final CredentialScheme saved = credentialSchemeRepository.save(newCredentialScheme);
        return saved;

    }

    @Override
    public CredentialScheme createCredentialScheme(int id, String name, ArrayList<String> attributes,
                                                   List<CredentialSchemeAttribute> credentialSchemeAttributes) {

        final CredentialScheme newCredentialScheme = new CredentialScheme(id, name, attributes,
                credentialSchemeAttributes);

        final CredentialScheme saved = credentialSchemeRepository.save(newCredentialScheme);
        return saved;
    }
}

