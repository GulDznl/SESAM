package com.gpse.basis.domain.Credentials;

import java.util.Optional;

public interface TrainingCredentialTypeService {

    TrainingCredentialType createTrainingCredentialType (String typeOfTraining);

    Optional<TrainingCredentialType> findByTypOfTraining(String trainingTypeId);
}
