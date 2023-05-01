package com.gpse.basis.domain.Rest;

import com.gpse.basis.domain.CredentialScheme.CredentialScheme;
import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialAttribute;
import io.netty.handler.codec.base64.Base64;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.support.BasicAuthenticationInterceptor;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import java.util.List;

import static org.springframework.web.reactive.function.client.ExchangeFilterFunctions.basicAuthentication;

public class IssueCredentialController {

    public String issueCredential(Credential credential) {


        WebClient client = WebClient.builder()
                .baseUrl("https://sesam.gp-se.de:3090")
                .filter(basicAuthentication("gpse", "0f2b1fdd633d941b"))
                .build();


        String resultPost = client.post()
                .uri("/api/credential/issue")
                .contentType(MediaType.TEXT_PLAIN)
                .accept(MediaType.TEXT_PLAIN)
                .bodyValue(this.buildContent(credential))
                .retrieve()
                .bodyToMono(String.class)
                .block();

        return resultPost;
    }

    private String buildContent(Credential credential) {

        String content = "";

        // {"agent":"tlabs","credential":{"credentialDefinitionId":"$T-MEMBER","attributes":[{"name":"id","value":"1"},{"name":"first_name","value":"Alice"},{"name":"last_name","value":"Ananas"},{"name":"birth_date","value":"19880101"},{"name":"expiration_date","value":"20241010"}]}}'

        content = content.concat("{\"agent\":\"tlabs\",\"credential\":{\"credentialDefinitionId\":\"$");
        content = content.concat(credential.getScheme().getName());
        content = content.concat("\",\"attributes\":[");

        int counter = 1;


        for(CredentialAttribute credentialAttribute : credential.getCredentialAttributes()) {

            if(counter==1) {
                content = content.concat("{\"name\":\"");
            } else {
                content = content.concat(",{\"name\":\"");
            }
            content = content.concat(credentialAttribute.getName());
            content = content.concat("\",\"value\":\"");
            content = content.concat(credentialAttribute.getValue());
            content = content.concat("\"}");

            counter++;
        }

        content = content.concat("]}}");

        System.out.println(content);

        return content;
    }
}
