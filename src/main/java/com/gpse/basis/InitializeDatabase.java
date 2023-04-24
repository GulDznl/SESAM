package com.gpse.basis;

import com.gpse.basis.*;
import com.gpse.basis.domain.Credentials.*;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;

@Service
public class InitializeDatabase implements InitializingBean {

    private final CredentialService credentialService;

    private final CredentialDefinitionService credentialDefinitionService;
    private final MemberCredentialService memberCredentialService;

    private final CredentialDefinitionRepository credentialDefinitionRepository;

    private final TrainingCredentialTypeService trainingCredentialTypeService;

    private final TrainingCredentialService trainingCredentialService;

    @Autowired
    public InitializeDatabase(final CredentialService credentialService, final MemberCredentialService memberCredentialService,
                              final CredentialDefinitionService credentialDefinitionService, final CredentialDefinitionRepository credentialDefinitionRepository,
                              final TrainingCredentialTypeService trainingCredentialTypeService, final TrainingCredentialService trainingCredentialService) {

        this.credentialService = credentialService;
        this.memberCredentialService = memberCredentialService;
        this.credentialDefinitionService = credentialDefinitionService;
        this.credentialDefinitionRepository = credentialDefinitionRepository;
        this.trainingCredentialTypeService = trainingCredentialTypeService;
        this.trainingCredentialService = trainingCredentialService;
    }

    @Override
    public void afterPropertiesSet() {

        credentialService.createCredential(Long.valueOf(1),"U-Example", "This credential is an example");
        credentialService.createCredential(Long.valueOf(2),"T-Example", "This credential is another example");
        credentialService.createCredential(Long.valueOf(3),"ExampleTraining", "This is an example training credential");
        credentialService.createCredential(Long.valueOf(4),"U-Member", "This is an U-Member example");

        this.initCredentials();
    }

    private void initCredentials (){
        Optional<CredentialDefinition> existingCredentialDefinition = this.credentialDefinitionRepository.findByCredentialDefinitionId("$T-MEMBER");
        if (existingCredentialDefinition.isEmpty()) {
            this.credentialDefinitionService.createCredentialDefinition("$T-MEMBER");
        }

        existingCredentialDefinition = this.credentialDefinitionRepository.findByCredentialDefinitionId("$T-TRAINING");
        if (existingCredentialDefinition.isEmpty()) {
            this.credentialDefinitionService.createCredentialDefinition("$T-TRAINING");
        }

        this.memberCredentialService.createMemberCredential("Max", "Mustermann", LocalDate.of(1996, 3, 19), LocalDate.of(2024, 04, 24));

        Optional<TrainingCredentialType> existingtrainingType = this.trainingCredentialTypeService.findByTypOfTraining("fire-prevention");
        if (existingtrainingType.isEmpty()) {
            TrainingCredentialType trainingCredentialType = this.trainingCredentialTypeService.createTrainingCredentialType("fire-prevention");
            this.trainingCredentialService.createMemberCredential(trainingCredentialType, "Erika", "Musterfrau", LocalDate.of(2024, 04, 24));
        }

        existingtrainingType = this.trainingCredentialTypeService.findByTypOfTraining("hazard-handling");
        if (existingtrainingType.isEmpty()) {
            TrainingCredentialType trainingCredentialType = this.trainingCredentialTypeService.createTrainingCredentialType("hazard-handling");
            this.trainingCredentialService.createMemberCredential(trainingCredentialType, "Erika", "Musterfrau", LocalDate.of(2024, 04, 24));
        }
    }
}
