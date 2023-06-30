package com.gpse.basis.domain.Door;

import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Rest.RestDoorController;
import com.gpse.basis.web.DoorExistException;
import com.gpse.basis.web.cmd.DoorCmd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Controller für API calls, die mit der Tür zusammenhängen.
 */
@RestController
@CrossOrigin
@RequestMapping("/api")
public class DoorController {
    private DoorService doorService;

    @Autowired
    public DoorController(DoorService doorService) {
        this.doorService = doorService;
    }

    /**
     * Gibt Türen zurück.
     * @return Türen als String
     */
    @GetMapping("/doors")
    public String getDoors() {
        RestDoorController restDoorController = new RestDoorController();
        String doors = restDoorController.getDoors();

        return doors;
    }
    @PostMapping("/deleteDoor")
    public void deleteDoor(@RequestBody DoorCmd doorCmd) {
        Door door = doorService.getDoor(doorCmd.getDoorName());
        doorService.deleteDoor(door);
    }

    /**
     * Gibt eine Liste an Türen zurück.
     * @return Liste alle Türen.
     */
    @GetMapping("/doorsDb")
    public List<Door> getDoorsDb() {
        List<Door> doors = doorService.getDoorList();
        return doors;
    }

    /**
     * Fügt eine neue Tür hinzu.
     * @param description
     * @return Die erstellte Tür
     * @throws DoorExistException
     */
    @PostMapping("/addDoor")
    //@Secured("EDITOR")
    public Door addDoor(@RequestBody DoorCmd description) throws DoorExistException {
        Door door;
        List<Credential> credentialList = description.getCredentialList();
        String doorName = description.getDoorName();
        try {
            door = doorService.createNewDoor(doorName.toUpperCase(), credentialList);
        } catch (DoorExistException e) {
            throw e;
        }
        String bothConfigs = description.getConfig();
        String[] configsArray = bothConfigs.split("\\|");
        String readableConfig = configsArray[0];
        String config = configsArray[1];
        String[] readableConfigs = trimConfig(readableConfig);
        String[] configs = trimConfig(config);
        ArrayList<String> attributes = tokenize(configs[0]);
        ArrayList<String> predicates = tokenize(configs[1]);
        String processedConfig = buildConfig(readableConfigs, attributes, predicates);
        RestDoorController restDoorController = new RestDoorController();
        restDoorController.addDoor(doorName, processedConfig);
        //restDoorController.addDoor(doorName, bothConfigs);
        // Nur für testen mit festen configs direkt aus der Vue Datei
        return door;
    }


    /**
     * Gibt die Konfiguration der Tür mit dem angegebenen Namen zurück.
     * @param doorName
     * @return Türkonfiguration als String
     */
    @PostMapping("/doorConfig")
    public String getDoorConfig(@RequestBody String doorName) {
        // Entfernen der Anführungszeichen
        doorName = doorName.substring(1, doorName.length() - 1);
        RestDoorController restDoorController = new RestDoorController();
        String config = restDoorController.getDoorConfig(doorName);
        return config;
    }

    /**
     * Bearbeitet eine Tür.
     * @param doorCmd
     * @return Bearbeitete Tür
     */
    @PostMapping("/updateDoor")
    //@Secured("EDITOR")
    public Door updateDoor(@RequestBody DoorCmd doorCmd) {
        String doorName = doorCmd.getDoorName();
        Door door = doorService.getDoor(doorCmd.getDoorName());
        door.setCredentialList(doorCmd.getCredentialList());
        doorService.updateDoor(Optional.of(door));
        String bothConfigs = doorCmd.getConfig();
        System.out.println("------------Übergebener String: " + bothConfigs);
        String[] configsArray = bothConfigs.split("\\|");
        System.out.println("------------Gesplitteter String 1: " + configsArray[0]);
        System.out.println("------------Gesplitteter String 2: " + configsArray[1]);
        String readableConfig = configsArray[0];
        String config = configsArray[1];
        String[] readableConfigs = trimConfig(readableConfig);
        String[] configs = trimConfig(config);
        ArrayList<String> attributes = tokenize(configs[0]);
        ArrayList<String> predicates = tokenize(configs[1]);
        String processedConfig = buildConfig(readableConfigs, attributes, predicates);
        System.out.println("Fertige config: " + processedConfig);
        RestDoorController restDoorController = new RestDoorController();
        restDoorController.addDoor(doorName, processedConfig);
        //restDoorController.addDoor(doorName, bothConfigs);
        // Nur für testen mit festen configs direkt aus der Vue Datei
        return door;
    }

    /**
     * Passt die Türkonfiguration so an, dass man sie weiterverwenden kann.
     * @param config
     * @return Getrimmte Konfiguration
     */
    private String[] trimConfig(String config) {
        boolean attributesEmpty = config.contains("Attribute: ()");
        String trimmedConfig = config.replace("Attribute: (", "");
        String[] configs = new String[2];
        String[] temp = trimmedConfig.split("\\) UND Prädikate:");
        if (temp.length == 1 && attributesEmpty) {
            configs[0] = "";
            configs[1] = temp[0];
        } else if (temp.length == 1 && !attributesEmpty) {
            configs[0] = temp[0];
            configs[1] = "";
        } else {
            configs = temp;
        }
        return configs;
    }

    /**
     * TODO.
     * @param config
     * @return
     */
    private ArrayList<String> tokenize(String config) {
        ArrayList<String> tokens = new ArrayList<>();
        int i = 0;
        while (i < config.length()) {
            //Geklammerten Ausdruck speichern
            if (config.charAt(i) == '(') {
                //Das '( ' weglassen
                i = i + 2;
                int j = i;
                while (!(config.charAt(j) == ')')) {
                    j++;
                }
                //Da substring exklusiv j: das " )" weglassen
                tokens.add(config.substring(i, j - 1));
                //Die schließende Klammer überspringen
                i = j + 1;
                //Leertasten überspringen
            } else if (config.charAt(i) == ' ') {
                i++;
                //Ungeklammerten Ausdruck speichern
            } else {
                int j = i;
                while (j < config.length() && !(config.charAt(j) == ' ')) {
                    j++;
                }
                //Da substring exklusiv j: die Leertaste am Ende weglassen
                tokens.add(config.substring(i, j));
                i = j;
            }
        }
        return tokens;
    }

    /**
     * Ersellt eine Konfiguration für eine Tür.
     * @param descriptions
     * @param attributes
     * @param predicates
     * @return Erstellte Konfiguration
     */
    private String buildConfig(String[] descriptions, ArrayList<String> attributes, ArrayList<String> predicates) {
        String config = "";
        config = config.concat("{\"description\": \"Bitte geben Sie die folgenden Credentials an: ");
        if (descriptions[0].equals("")) {
            config = config.concat(descriptions[1]);
        } else if (descriptions[1].equals("")) {
            config = config.concat(descriptions[0]);
        } else {
            config = config.concat(descriptions[0]);
            config = config.concat(" UND (");
            config = config.concat(descriptions[1]);
            config = config.concat(" )");
        }
        config = config.concat("\",");
        if (!attributes.isEmpty()) {
            String processedAttributes = buildAllAttributes(attributes);
            config = config.concat(processedAttributes);
            if (!predicates.isEmpty()) {
                config = config.concat(",");
            }
        }
        if (!predicates.isEmpty()) {
            String processedPredicates = buildAllPredicates(predicates);
            config = config.concat(processedPredicates);
        }
        config = config.concat("}");
        return config;
    }

    /**
     * Baut aus den attribute Tokens das requestedAttributes JSON Objekt. Tokens müssen dafür eintweder ein "UND" sein,
     * oder eine Veroderung von Attributen
     * @param attributes die in Token vorliegenden Attribute
     * @return das fertig gebaute requestAttributes JSON Objekt
     */
    private String buildAllAttributes(ArrayList<String> attributes) {
        String processedAttributes = "";
        processedAttributes = processedAttributes.concat("\"requestedAttributes\": {");
        ArrayList<String> proofAttributeInfos;
        if (attributes.contains("UND")) {
            attributes.removeIf(str -> str.equals("UND"));
        }
        proofAttributeInfos = attributes;
        for (int i = 0; i < proofAttributeInfos.size(); i++) {
            processedAttributes = processedAttributes.concat("\"attribute" + i);
            processedAttributes = processedAttributes.concat("\": {\"name\": \"");
            String name;
            name = getAttributeName(proofAttributeInfos.get(i));
            processedAttributes = processedAttributes.concat(name);
            processedAttributes = processedAttributes.concat("\",\"restrictions\": [");
            String filter = buildAttributeFilter(proofAttributeInfos.get(i));
            processedAttributes = processedAttributes.concat(filter);
            processedAttributes = processedAttributes.concat("]}");
            if (i + 1 != proofAttributeInfos.size()) {
                processedAttributes = processedAttributes.concat(",");
            }
        }
        processedAttributes = processedAttributes.concat("}");
        return processedAttributes;
    }

    /**
     * Gibt von einem Token in welchem für ein bestimmtes Attribut Gleichheit gefordert wird,
     * den Namen dieses Attributs zurück.
     * @param attribute das Token für welches der Name bestimmt werden soll.
     * @return den Namen des Attributs.
     */
    private String getAttributeName(String attribute) {
        int k = attribute.indexOf(".");
        int l = attribute.indexOf("=");
        String attributeName = attribute.substring(k + 1, l);
        return attributeName;
    }

    /**
     * Baut für ein Token den AttributeFilter.
     * Ein Token ist entweder ein atomares Attribut oder eine Veroderung mehrerer.
     * @param attributeFilter das zu verarbeitende Token.
     * @return der fertige AttributeFilter.
     */
    private String buildAttributeFilter(String attributeFilter) {
        String processedAttributeFilter = "";
        String[] atomicAttributes;
        if (attributeFilter.contains("ODER")) {
            atomicAttributes = attributeFilter.split(" ODER ");
        } else {
            atomicAttributes = new String[1];
            atomicAttributes[0] = attributeFilter;
        }
        for (int i = 0; i < atomicAttributes.length; i++) {
            processedAttributeFilter = processedAttributeFilter.concat("{");
            int k = atomicAttributes[i].indexOf(".");
            int l = atomicAttributes[i].indexOf("=");
            String attributeName = atomicAttributes[i].substring(k + 1, l);
            String attributeValue = atomicAttributes[i].substring(l + 1);
            processedAttributeFilter = processedAttributeFilter.concat("\"attributeValue\": {\"name\": \"");
            processedAttributeFilter = processedAttributeFilter.concat(attributeName);
            processedAttributeFilter = processedAttributeFilter.concat("\",\"value\": \"");
            processedAttributeFilter = processedAttributeFilter.concat(attributeValue);
            processedAttributeFilter = processedAttributeFilter.concat("\"}},{ \"credentialDefinitionId\": \"$");
            int credDefIdEnd = atomicAttributes[i].indexOf(".");
            String credDefId = atomicAttributes[i].substring(0, credDefIdEnd);
            processedAttributeFilter = processedAttributeFilter.concat(credDefId);
            processedAttributeFilter = processedAttributeFilter.concat("\"}");
            if (i + 1 != atomicAttributes.length) {
                processedAttributeFilter = processedAttributeFilter.concat(",");
            }
        }
        return processedAttributeFilter;
    }

    /**
     * Baut aus den predicate Tokens das requestedPredicates JSON Objekt. Tokens müssen dafür eintwerder ein "UND" sein,
     * oder eine Veroderung von Attributen
     * @param predicates die in Token vorliegenden Prädikate
     * @return das fertig gebaute requestPredicates JSON Objekt
     */
    private String buildAllPredicates(ArrayList<String> predicates) {
        String processedPredicates = "";
        ArrayList<String> proofPredicateInfos;
        processedPredicates = processedPredicates.concat("\"requestedPredicates\": {");
        if (predicates.contains("UND")) {
            predicates.removeIf(str -> str.equals("UND"));
        }
        proofPredicateInfos = predicates;
        for (int i = 0; i < proofPredicateInfos.size(); i++) {
            processedPredicates = processedPredicates.concat("\"predicate" + i);
            processedPredicates = processedPredicates.concat("\": {\"name\": \"");
            String[] predicateInfos = getPredicateInfos(proofPredicateInfos.get(i));
            String name = predicateInfos[0];
            String predicateType = predicateInfos[1];
            String predicateValue = predicateInfos[2];
            processedPredicates = processedPredicates.concat(name);
            processedPredicates = processedPredicates.concat("\",\"predicateType\": \"");
            processedPredicates = processedPredicates.concat(predicateType);
            processedPredicates = processedPredicates.concat("\",\"predicateValue\": ");
            if (predicateValue.equals("Aktueller_Tag")) {
                processedPredicates = processedPredicates.concat("\"$TODAY-YYYYMMDD\"");
            } else {
                processedPredicates = processedPredicates.concat(predicateValue.replaceAll("-",""));
            }
            processedPredicates = processedPredicates.concat(",\"restrictions\": [");
            String filter = buildPredicateFilter(proofPredicateInfos.get(i));
            processedPredicates = processedPredicates.concat(filter);
            processedPredicates = processedPredicates.concat("]}");
            if (i + 1 != proofPredicateInfos.size()) {
                processedPredicates = processedPredicates.concat(",");
            }
        }
        processedPredicates = processedPredicates.concat("}");
        return processedPredicates;
    }

    /**
     * Gibt für ein Prädikat dessen name, predicateType und predicateValue zurück.
     * @param predicate das Prädikat, dessen name, predicateType und predicateValue herausgefunden werden sollen.
     * @return infos[0] ist name, infos[1] ist predicateType und infos[2] ist predicateValue
     */
    private String[] getPredicateInfos(String predicate) {
        String[] infos = new String[3];
        int beginningOfName = predicate.indexOf(".");
        int endOfName;
        int beginningOfValue;
        int endOfValue;
        if (predicate.contains("<=")) {
            infos[1] = "<=";
            endOfName = predicate.indexOf("<=");
            beginningOfValue = predicate.indexOf("=");
        } else if (predicate.contains(">=")) {
            infos[1] = ">=";
            endOfName = predicate.indexOf(">=");
            beginningOfValue = predicate.indexOf("=");
        } else if (predicate.contains("<")) {
            infos[1] = "<";
            endOfName = predicate.indexOf("<");
            beginningOfValue = predicate.indexOf("<");
        } else {
            infos[1] = ">";
            endOfName = predicate.indexOf(">");
            beginningOfValue = predicate.indexOf(">");
        }
        if (predicate.contains(" ODER ")) {
            endOfValue = predicate.indexOf(" ODER ");
            infos[2] = predicate.substring(beginningOfValue + 1, endOfValue);
        } else {
            infos[2] = predicate.substring(beginningOfValue + 1);
        }
        infos[0] = predicate.substring(beginningOfName + 1, endOfName);
        return infos;
    }

    /**
     * Baut für ein Token den PredicateFilter.
     * Ein Token ist entweder ein atomares Prädikat oder eine Veroderung mehrerer.
     * @param predicateFilter das zu verarbeitende Token.
     * @return der fertige PredicateFilter.
     */
    private String buildPredicateFilter(String predicateFilter) {
        String processedPredicateFilter = "";
        String[] atomicPredicates;
        if (predicateFilter.contains("ODER")) {
            atomicPredicates = predicateFilter.split(" ODER ");
        } else {
            atomicPredicates = new String[1];
            atomicPredicates[0] = predicateFilter;
        }
        for (int i = 0; i < atomicPredicates.length; i++) {
            processedPredicateFilter = processedPredicateFilter.concat("{\"credentialDefinitionId\": \"$");
            int credDefIdEnd = atomicPredicates[i].indexOf(".");
            String credDefId = atomicPredicates[i].substring(0, credDefIdEnd);
            processedPredicateFilter = processedPredicateFilter.concat(credDefId);
            processedPredicateFilter = processedPredicateFilter.concat("\"");
            if (i + 1 != atomicPredicates.length) {
                processedPredicateFilter = processedPredicateFilter.concat("},");
            } else {
                processedPredicateFilter = processedPredicateFilter.concat("}");
            }
        }
        return processedPredicateFilter;
    }

}
