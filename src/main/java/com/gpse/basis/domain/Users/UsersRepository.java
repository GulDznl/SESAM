package com.gpse.basis.domain.Users;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

/**
 * Interface fuer Users-Repository.
 */
public interface UsersRepository extends CrudRepository<Users, String> {

    @Query("SELECT u from Users u WHERE u.email = ?1")
    public Users findByEmail(String email);
    public Users findByResetPasswordToken(String token);

    @Query("SELECT u from Users u WHERE u.email = ?1")
    Optional<Users> findByMail(String mail);

    @Override
    List<Users> findAll();
}
