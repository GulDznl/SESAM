package com.gpse.basis.domain.Users;

import com.fasterxml.jackson.annotation.JsonIgnore;

public interface UsersDetails {


    String getPassword();

    @JsonIgnore
    boolean isAccountNonLocked();

    @JsonIgnore
    boolean isEnabled();
}
