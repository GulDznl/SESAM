package com.gpse.basis.domain.SchemaDefinition;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface SchemaDefinitionService {
    List<SchemaDefinition> getSchemaDefinitions();
    Optional<SchemaDefinition> getSchemaDefinitionById(String id);

    SchemaDefinition addSchemaDefinition(String name, ArrayList<String> attributes,ArrayList<String> knownAttributes);
}
