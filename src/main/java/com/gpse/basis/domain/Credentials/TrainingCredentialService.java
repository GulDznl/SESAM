package com.gpse.basis.domain.Credentials;

import java.time.LocalDate;
import java.util.Optional;

public interface TrainingCredentialService {

    TrainingCredential createMemberCredential(TrainingCredentialType trainingCredentialType, String firstName, String lastName, LocalDate expirationDate);
}
