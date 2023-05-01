package com.gpse.basis.domain.Users;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface UsersRepository extends CrudRepository<Users, Long> {
    @Query("SELECT c FROM Users c WHERE c.email = ?1")
    public Users findByEmail(String email);

    public Users findByResetPasswordToken(String token);
}
