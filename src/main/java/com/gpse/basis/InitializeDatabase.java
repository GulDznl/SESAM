package com.gpse.basis;

import com.gpse.basis.*;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.domain.Users.Users;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class InitializeDatabase implements InitializingBean {

    private final CredentialService credentialService;

    @Autowired
    public InitializeDatabase(final CredentialService credentialService) {
        this.credentialService = credentialService;
    }

    @Override
    public void afterPropertiesSet() {

        // TODO uncomment and test this after user service is done
        // Users issuer1 = new Users("us1","Example","Example",0,"","example@telekom.de",12345,true,true,true);
        // Users issuer2 = new Users("us2","Exampl2","Exampl2",0,"","example2@telekom.de",54321,true,true,true);


        credentialService.createCredential(Long.valueOf(1),"U-Example", "This credential is an example");//.addIssuer(issuer1);
        credentialService.createCredential(Long.valueOf(2),"T-Example", "This credential is another example");//.addIssuer(issuer2);
        credentialService.createCredential(Long.valueOf(3),"ExampleTraining", "This is an example training credential");//.addIssuer(issuer1);
        credentialService.createCredential(Long.valueOf(4),"U-Member", "This is an U-Member example");//.addIssuer(issuer2);

    }
}
