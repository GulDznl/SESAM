package com.gpse.basis.domain.Credentials;

import com.gpse.basis.domain.CredentialScheme.CredentialScheme;
import com.gpse.basis.domain.CredentialScheme.CredentialSchemeAttribute;
import com.gpse.basis.domain.Users.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CredentialServiceImpl implements CredentialService {

    private final CredentialRepository credentialRepository;
    private final CredentialAttributeRepository credentialAttributeRepository;

    @Autowired
    public CredentialServiceImpl(final CredentialRepository credentialRepository, final CredentialAttributeRepository credentialAttributeRepository)
    {
        this.credentialRepository = credentialRepository;
        this.credentialAttributeRepository = credentialAttributeRepository;
    }

    @Override
    public List<Credential> getCredentialList()
    {
        final List<Credential> credentialList = new ArrayList<>();

        credentialRepository.findAll().forEach(credentialList::add);

        return credentialList;
    }

    @Override
    public Optional<Credential> getCredentialById(Long id)
    {
        return credentialRepository.findById(id);
    }

    @Override
    public Credential createNewCredential( String name,String description, ArrayList<CredentialAttribute> attributes)
    {
        final Credential newCredential = new Credential( name, description, attributes);

        final Credential saved = credentialRepository.save(newCredential);
        return saved;

    }

//    @Override
//    public CredentialAttribute createNewCredentialAttribute(String name, String dataType, String value, Str) {
//        final CredentialAttribute attribute = new CredentialAttribute(name,value,dataType);
//        return attribute;
//    }

    @Override
    public Credential createCredential(CredentialScheme credentialScheme, List<Pair<CredentialSchemeAttribute, Object>> attributes) {

        List<CredentialAttribute> credentialAttributes = new ArrayList<>();

        for (Pair<CredentialSchemeAttribute, Object> pair : attributes) {

            CredentialAttribute credentialAttribute;

            CredentialSchemeAttribute credentialSchemeAttribute = pair.getFirst();
            Object objectValue = pair.getSecond();

            String dataType = credentialSchemeAttribute.getDataType();
            String name = credentialSchemeAttribute.getName();
            String value = "";

            if(dataType.equals("String")) {
                value = (String) objectValue;
            } else if (dataType.equals("LocalDate")) {
                String stringValue = (String) objectValue;
                value = stringValue.replace("-", (""));
            }

            credentialAttribute = new CredentialAttribute(name, value, dataType,null);
            this.credentialAttributeRepository.save(credentialAttribute);
            credentialAttributes.add(credentialAttribute);

        }

        final Credential newCredential = new Credential(credentialScheme, Long.valueOf(400L), credentialScheme.getName(), credentialAttributes);

        final Credential saved = credentialRepository.save(newCredential);
        return saved;

    }
}
