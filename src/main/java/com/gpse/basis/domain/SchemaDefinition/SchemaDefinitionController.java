package com.gpse.basis.domain.SchemaDefinition;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class SchemaDefinitionController {

    private SchemaDefinitionService schemaDefinitionService;

    @GetMapping("/schemaDefinitions")
    public List<SchemaDefinition> showAllSchemaDefinitions(){

        return schemaDefinitionService.getSchemaDefinitions();
    }

    @Autowired
    public SchemaDefinitionController(SchemaDefinitionService schemaDefinitionService){
        this.schemaDefinitionService = schemaDefinitionService;
    }
}
