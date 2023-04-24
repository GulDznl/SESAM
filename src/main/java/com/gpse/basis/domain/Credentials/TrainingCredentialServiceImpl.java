package com.gpse.basis.domain.Credentials;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class TrainingCredentialServiceImpl implements TrainingCredentialService {


    private final TrainingCredentialRepository trainingCredentialRepository;
    private final CredentialDefinitionRepository credentialDefinitionRepository;

    @Autowired
    public TrainingCredentialServiceImpl(final TrainingCredentialRepository trainingCredentialRepository, final CredentialDefinitionRepository credentialDefinitionRepository){
        this.trainingCredentialRepository = trainingCredentialRepository;
        this.credentialDefinitionRepository = credentialDefinitionRepository;
    }


    @Override
    public TrainingCredential createMemberCredential(TrainingCredentialType trainingCredentialType, String firstName, String lastName, LocalDate expirationDate) {

        Optional<CredentialDefinition> credentialDefinition = credentialDefinitionRepository.findByCredentialDefinitionId("$T-TRAINING");

        if(!credentialDefinition.isEmpty()){
            final TrainingCredential newCredential = new TrainingCredential(credentialDefinition.get(), trainingCredentialType, firstName, lastName, expirationDate);

            final TrainingCredential saved = this.trainingCredentialRepository.save(newCredential);
            return saved;
        }

        return null;
    }
}
