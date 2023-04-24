package com.gpse.basis.domain.Credentials;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class MemberCredentialServiceImpl implements MemberCredentialService{

    private CredentialDefinitionRepository credentialDefinitionRepository;

    private MemberCredentialRepository memberCredentialRepository;

    @Autowired
    public MemberCredentialServiceImpl(final CredentialDefinitionRepository credentialDefinitionRepository, final  MemberCredentialRepository memberCredentialRepository)
    {
        this.credentialDefinitionRepository = credentialDefinitionRepository;
        this.memberCredentialRepository = memberCredentialRepository;
    }

    @Override
    public MemberCredential createMemberCredential(String firstName, String lastName, LocalDate birthDate, LocalDate expirationDate) {

        Optional<CredentialDefinition> credentialDefinition = this.getCredentialByCredentialDefinitionId("$T-MEMBER");

        if(!credentialDefinition.isEmpty()){
            final MemberCredential newCredential = new MemberCredential(credentialDefinition.get(), firstName, lastName, birthDate, expirationDate);

            final MemberCredential saved = this.memberCredentialRepository.save(newCredential);
            return saved;
        }

        return null;
    }

    @Override
    public Optional<CredentialDefinition> getCredentialByCredentialDefinitionId(String id) {
        return credentialDefinitionRepository.findByCredentialDefinitionId(id);
    }
}
