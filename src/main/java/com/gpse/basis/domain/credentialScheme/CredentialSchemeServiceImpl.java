package com.gpse.basis.domain.credentialScheme;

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

//    @Override
//    public CredentialScheme createCredentialScheme(int id, String name, ArrayList<String> attributes,boolean intern) {
//        final CredentialScheme newCredentialScheme = new CredentialScheme(id, name, attributes,intern);
//
//        final CredentialScheme saved = credentialSchemeRepository.save(newCredentialScheme);
//        return saved;
//
//    }

    @Override
    public CredentialScheme createCredentialScheme( String name, List<CredentialSchemeAttribute> credentialSchemeAttributes, boolean intern) {

        final CredentialScheme newCredentialScheme = new CredentialScheme( name,
                credentialSchemeAttributes,intern);

        final CredentialScheme saved = credentialSchemeRepository.save(newCredentialScheme);
        return saved;
    }
}

