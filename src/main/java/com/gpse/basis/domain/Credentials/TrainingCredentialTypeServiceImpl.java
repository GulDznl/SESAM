package com.gpse.basis.domain.Credentials;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TrainingCredentialTypeServiceImpl implements TrainingCredentialTypeService{

    private final TrainingCredentialTypeRepository trainingCredentialTypeRepository;

    @Autowired
    public TrainingCredentialTypeServiceImpl(final TrainingCredentialTypeRepository trainingCredentialTypeRepository)
    {
        this.trainingCredentialTypeRepository = trainingCredentialTypeRepository;
    }

    @Override
    public TrainingCredentialType createTrainingCredentialType(String typeOfTraining) {
        final TrainingCredentialType newCredential = new TrainingCredentialType(typeOfTraining);

        final TrainingCredentialType saved = this.trainingCredentialTypeRepository.save(newCredential);
        return saved;
    }

    @Override
    public Optional<TrainingCredentialType> findByTypOfTraining(String trainingTypeId) {
        return trainingCredentialTypeRepository.findByTypOfTraining(trainingTypeId);
    }
}
