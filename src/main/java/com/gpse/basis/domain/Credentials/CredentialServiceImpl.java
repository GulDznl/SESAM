package com.gpse.basis.domain.Credentials;

import com.gpse.basis.domain.CredentialScheme.CredentialScheme;
import com.gpse.basis.domain.Users.Users;
import com.gpse.basis.web.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import javax.security.auth.login.CredentialNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementiert die Methoden von CredentialService.
 */
@Service
public class CredentialServiceImpl implements CredentialService {

    private final CredentialRepository credentialRepository;
    private final CredentialAttributeRepository credentialAttributeRepository;

    @Autowired
    public CredentialServiceImpl(final CredentialRepository credentialRepository,
                                 final CredentialAttributeRepository credentialAttributeRepository) {
        this.credentialRepository = credentialRepository;
        this.credentialAttributeRepository = credentialAttributeRepository;
    }

    @Override
    public List<Credential> getCredentialList() {
        final List<Credential> credentialList = new ArrayList<>();

        credentialRepository.findAll().forEach(credentialList::add);

        return credentialList;
    }

    @Override
    public Optional<Credential> getCredentialById(Long id) throws CredentialNotFoundException {
        return Optional.ofNullable(credentialRepository.findById(id).orElseThrow(
                () -> new CredentialNotFoundException("Credential with id " + id + " not found.")));
    }

    @Override
    public Credential createNewCredential(String name, String description, ArrayList<CredentialAttribute> attribute, CredentialScheme scheme, List<String> requirements) {
        final Credential newCredential = new Credential(name, description, attribute,scheme,requirements);

        final Credential saved = credentialRepository.save(newCredential);
        return saved;
    }

    @Override
    public Credential addIssuer(final Credential credential, final Users user) {
        credential.addIssuer(user);
        return credentialRepository.save(credential);
    }

    @Override
    public Credential addIssuerList(final Credential credential, final List<Users> users) {
        for (Users user: users) {
            credential.addIssuer(user);
        }
        return credentialRepository.save(credential);
    }



    @Override
    public Credential addRequirement(final Credential credential, final String requirement) {
        if (!credential.getRequirements().contains(requirement)) {
            credential.addRequirement(requirement);
        }
        return credentialRepository.save(credential);
    }

    @Override
    public Credential addRequirementList(final Credential credential, final List<String> requirements) {
        for (String requirement: requirements) {
            credential.addRequirement(requirement);
        }
        return credentialRepository.save(credential);
    }

    @Override
    public Credential removeRequirement(final Credential credential, final String requirement) {
        credential.removeRequirement(requirement);
        return credentialRepository.save(credential);
    }


}
