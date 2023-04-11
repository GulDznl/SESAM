package com.gpse.basis.domain.users;

import com.fasterxml.jackson.annotation.JsonIgnore;

public interface UsersDetails {


    String getPassword();

    @JsonIgnore
    boolean isAccountNonLocked();

    @JsonIgnore
    boolean isEnabled();
}
