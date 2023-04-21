package com.gpse.basis.domain.SchemaDefinition;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SchemaDefinitionServiceImpl implements SchemaDefinitionService{

private final SchemaDefinitionRepository schemaDefinitionRepository;

    public SchemaDefinitionServiceImpl(SchemaDefinitionRepository schemaDefinitionRepository) {
        this.schemaDefinitionRepository = schemaDefinitionRepository;
    }

    @Override
    public List<SchemaDefinition> getSchemaDefinitions() {
        final List<SchemaDefinition> schemaDefinitions = new ArrayList<>();
        schemaDefinitionRepository.findAll().forEach(schemaDefinitions::add);
        return schemaDefinitions;
    }

    @Override
    public Optional<SchemaDefinition> getSchemaDefinitionById(String id) {
        final Long schemaDefinitionId = Long.valueOf(id);
        return schemaDefinitionRepository.findById(schemaDefinitionId);
    }

    @Override
    public SchemaDefinition addSchemaDefinition(String name, ArrayList<String> attributes, ArrayList<String> knownAttributes) {
        return null;
    }
}
