package com.gpse.basis.web.controller;

import com.gpse.basis.domain.credentials.CredentialAttribute;
import com.gpse.basis.web.CredentialAttributeRequest;
import com.gpse.basis.web.CredentialRequest;
import org.springframework.data.util.Pair;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.ArrayList;
import java.util.List;

import static org.springframework.web.reactive.function.client.ExchangeFilterFunctions.basicAuthentication;

/**
 * Controller für die Herausgabe von Credentials.
 */
public class IssueCredentialController {

    /**
     * Stellt das angefragte Credential aus.
     * @param request
     * @return Credential
     */
    public String issueCredential(CredentialRequest request) {


        WebClient client = WebClient.builder()
                .baseUrl("https://sesam.gp-se.de:3090")
                .filter(basicAuthentication("gpse", "0f2b1fdd633d941b"))
                .build();


        String resultPost = client.post()
                .uri("/api/credential/issue")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.TEXT_PLAIN)
                .bodyValue(this.buildContent(request))
                .retrieve()
                .bodyToMono(String.class)
                .block();

        return resultPost;
    }

    /**
     * Erstellt den Inhalt für die Herausgabe des Credentials.
     * @param request
     * @return Inhalt
     */
    private String buildContent(CredentialRequest request) {

        List<Pair<CredentialAttribute, Object>> attributes = new ArrayList<>();

        List<CredentialAttributeRequest> credentialAttributeRequests = request.getAttributes();

        for (CredentialAttributeRequest credentialAttributeRequest : credentialAttributeRequests) {

            Object value = credentialAttributeRequest.getValue();

            CredentialAttribute credentialAttribute = credentialAttributeRequest.getAttribute();
            String fixedValue = credentialAttribute.getCredentialAttributeValue();

            if (fixedValue != null && !fixedValue.isEmpty()) {
                value = fixedValue;
            }

            Pair<CredentialAttribute, Object> pair = Pair.of(credentialAttribute, value);
            attributes.add(pair);
        }

        String content = "";
        // {"agent":"tlabs","credential":{"credentialDefinitionId":"$T-MEMBER","attributes":[{"name":"id","value":"1"},
        // {"name":"first_name","value":"Alice"},{"name":"last_name","value":"Ananas"},
        // {"name":"birth_date","value":"19880101"},{"name":"expiration_date","value":"20241010"}]}}'
        // content = content.concat("{\"agent\":\"university\",\"credential\":{\"credentialDefinitionId\":\"$");

        String credentialName = request.getCredential().getScheme().getName();
        String agentName = "university";

        if (credentialName.startsWith("T")) {
            agentName = "tlabs";
        }

        content = content.concat("{\"agent\":\"");
        content = content.concat(agentName);
        content = content.concat("\",\"credential\":{\"credentialDefinitionId\":\"$");
        content = content.concat(request.getCredential().getScheme().getName());
        content = content.concat("\",\"attributes\":[");

        int counter = 1;


        for (Pair<CredentialAttribute, Object> pair : attributes) {

            CredentialAttribute credentialAttribute = pair.getFirst();
            Object objectValue = pair.getSecond();

            String dataType = credentialAttribute.getDataType();
            String name = credentialAttribute.getName();
            String value = "";


            if (dataType.equals("String")) {
                value = (String) objectValue;
            } else if (dataType.equals("LocalDate")) {
                String stringValue = (String) objectValue;
                value = stringValue.replace("-", (""));
            }

            if (counter == 1) {
                content = content.concat("{\"name\":\"");
            } else {
                content = content.concat(",{\"name\":\"");
            }
            content = content.concat(name);
            content = content.concat("\",\"value\":\"");
            content = content.concat(value);
            content = content.concat("\"}");

            counter++;

        }

        content = content.concat("]}}");

        System.out.println();
        System.out.println(content);
        System.out.println();

        return content;
    }
}
