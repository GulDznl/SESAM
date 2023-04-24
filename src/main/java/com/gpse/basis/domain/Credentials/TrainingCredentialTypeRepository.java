package com.gpse.basis.domain.Credentials;

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface TrainingCredentialTypeRepository  extends CrudRepository<TrainingCredentialType, Long> {

    Optional<TrainingCredentialType> findByTypOfTraining(String typeOfTraining);
}