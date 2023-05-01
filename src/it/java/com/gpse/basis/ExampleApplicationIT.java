package com.gpse.basis;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = TemplateApplication.class)
@SpringBootApplication
@EnableJpaRepositories
@EnableTransactionManagement
public class ExampleApplicationIT {

    @Test
    public void contextLoads() {
        //Tests Application-Start.
    }

}
