package com.gpse.basis.web;

import com.gpse.basis.domain.Rest.RestDoorController;
import com.gpse.basis.web.cmd.DoorCmd;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class DoorController {

    @GetMapping("/doors")
    public String getDoors() {
        RestDoorController restDoorController = new RestDoorController();
        String doors = restDoorController.getDoors();

        return doors;
    }

    @PostMapping("/addDoor")
    public void addDoor(@RequestBody DoorCmd description) {
        String doorName = description.getDoorName();
        String bothConfigs = description.getConfig();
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
        //ArrayList<String> rearrangedAttributes = rearrangeTokens(attributes);
        //ArrayList<String> rearrangedPredicates = rearrangeTokens(predicates);
        String processedConfig = buildConfig(readableConfigs, attributes, predicates);  //String processedConfig = buildConfig(readableConfigs, rearrangedAttributes, rearrangedPredicates);
        System.out.println("Fertige config: " + processedConfig);
        RestDoorController restDoorController = new RestDoorController();
        restDoorController.addDoor(doorName, processedConfig);
        //restDoorController.addDoor(doorName, bothConfigs);    //Nur für testen mit festen configs direkt aus der Vue Datei
    }

    @PostMapping("/doorConfig")
    public String getDoorConfig(@RequestBody String doorName) {
        // Entfernen der Anführungszeichen
        doorName = doorName.substring(1, doorName.length() - 1);
        RestDoorController restDoorController = new RestDoorController();
        String config = restDoorController.getDoorConfig(doorName);
        return config;
    }

    private String[] trimConfig(String config) {
        System.out.println("Vor dem bearbeiten: " + config);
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
        System.out.println("Nach dem bearbeiten Attribute: " + configs[0]);
        System.out.println("Nach dem bearbeiten Prädikate: " + configs[1]);
        return configs;
    }

    private ArrayList<String> tokenize(String config) {
        ArrayList<String> tokens = new ArrayList<>();
        int i = 0;
        while (i < config.length()) {
            if (config.charAt(i) == '(') {  //Geklammerten Ausdruck speichern
                i=i+2;    //Das '( ' weglassen
                int j = i;
                while (!(config.charAt(j) == ')')) {
                    j++;
                }
                tokens.add(config.substring(i,j-1));  //Da substring exklusiv j: das " )" weglassen
                i=j+1;  //Die schließende Klammer überspringen
            } else if (config.charAt(i) == ' ') {  //Leertasten überspringen
                i++;
            } else {    //Ungeklammerten Ausdruck speichern
                int j = i;
                while(j<config.length() && !(config.charAt(j) == ' ')) {
                    j++;
                }
                tokens.add(config.substring(i,j));  //Da substring exklusiv j: die Leertaste am Ende weglassen
                i=j;
            }
        }
        for (int k = 0; k < tokens.size(); k++) {
            System.out.println(tokens.get(k));
        }
        return tokens;
    }

    private ArrayList<String> rearrangeTokens(ArrayList<String> tokens) {

        while (tokens.contains("UND")) {
            int l = 0;
            while (l < tokens.size()) {
                if (tokens.get(l).equals("UND")) {
                    String expressionOne = tokens.get(l-1);
                    String expressionTwo = tokens.get(l+1);
                    String newToken;
                    tokens.remove(l+1);
                    tokens.remove(l);
                    tokens.remove(l-1);
                    if ((expressionOne.contains(" UND ") || expressionOne.contains(" ODER "))
                    && (expressionTwo.contains(" UND ") || expressionTwo.contains(" ODER "))) {
                        newToken = mergeTokens(expressionOne, expressionTwo, true);
                    } else if (expressionOne.contains(" UND ") || expressionOne.contains(" ODER ")) {
                        newToken = mergeTokens(expressionOne, expressionTwo, false);
                    } else if (expressionTwo.contains(" UND ") || expressionTwo.contains(" ODER ")) {
                        newToken = mergeTokens(expressionTwo, expressionOne, false);
                    } else {
                        newToken = expressionOne + " UND " + expressionTwo;
                    }
                    if (newToken.contains("ODER")) {    //Um die Priorität von UND gegenüber ODER zu gewährleisten, wird das Token an den ODERs aufgeteilt
                        ArrayList<String> newTokens = new ArrayList<String>();
                        String[] blocks = newToken.split(" ODER ");
                        newTokens.add(blocks[0]);
                        for (int i = 1; i < blocks.length; i++) {
                            newTokens.add("ODER");
                            newTokens.add(blocks[i]);
                        }
                        tokens.addAll(l-1, newTokens);
                    } else {
                        tokens.add(l-1, newToken);
                    }
                }
                l++;
            }
        }

        System.out.println("Tokens nach zweitem Schritt:");
        for (int k = 0; k < tokens.size(); k++) {
            System.out.println(tokens.get(k));
        }

        /**
         * while (tokens.contains("ODER")) {
         *             int l = 0;
         *             while (l < tokens.size()) {
         *                 if (tokens.get(l).equals("ODER")) {
         *                     System.out.println("Ausgabe der Liste in Schleife zum reduzieren der ODER:");
         *                     for (int f = 0; f < tokens.size(); f++) {
         *                         System.out.println(tokens.get(f));
         *                     }
         *                     String expressionOne = tokens.get(l-1);
         *                     String expressionTwo = tokens.get(l+1);
         *                     String newToken;
         *                     tokens.remove(l+1);
         *                     tokens.remove(l);
         *                     tokens.remove(l-1);
         *                     newToken = expressionOne + " ODER " + expressionTwo;
         *                     tokens.add(l-1, newToken);
         *                 }
         *                 l++;
         *             }
         *         }
         */

        System.out.println("Tokens nach drittem Schritt, mit Tokenanzahl " + tokens.size() + " : ");
        for (int k = 0; k < tokens.size(); k++) {
            System.out.println(tokens.get(k));
        }

        return tokens;
    }

    /**
     * Fügt zwei verundete Tokens zu einem zusammen, mindestens das erste Token ist eine Verknüpfung mehrerer Tokens.
     * @param expressionOne das Token mit der aufzulösenden Klammer.
     * @param expressionTwo potentiell ein Token mit Klammer, aber nicht zwangsläufig.
     * @param bothParenthesis gibt an, ob beide Token geklammert sind
     * @return das neu zusammengesetzte Token.
     */
    private String mergeTokens(String expressionOne, String expressionTwo, boolean bothParenthesis) {
        String newToken;
        if (bothParenthesis) {
            if (expressionOne.contains("UND") && expressionTwo.contains("UND")) {
                newToken = expressionOne + " UND " + expressionTwo;
            } else if (expressionOne.contains("ODER") && expressionTwo.contains("UND")) {
                String[] partsOne = expressionOne.split(" ODER ");
                newToken = partsOne[0] + " UND " + expressionTwo + " ODER " + partsOne[1] + " UND " + expressionTwo;
            } else if (expressionOne.contains("UND") && expressionTwo.contains("ODER")) {
                String[] partsTwo = expressionTwo.split(" ODER ");
                newToken = partsTwo[0] + " UND " + expressionOne + " ODER " + partsTwo[1] + " UND " + expressionOne;
            } else {
                String[] partsOne = expressionOne.split(" ODER ");
                String[] partsTwo = expressionTwo.split(" ODER ");
                System.out.println("Debug: " + partsOne[0] + " " + partsOne[1] + " " + partsTwo[0] + " " + partsTwo[1]);
                newToken = partsOne[0] + " UND " + partsTwo[0] + " ODER " + partsOne[1] + " UND " + partsTwo[0] + " ODER "
                        + partsOne[0] + " UND " + partsTwo[1] + " ODER " + partsOne[1] + " UND " + partsTwo[1];
            }
        } else {
            if (expressionOne.contains("UND")) {
                newToken = expressionOne + " UND " + expressionTwo;
            } else {
                String[] partsOne = expressionOne.split(" ODER ");
                newToken = partsOne[0] + " UND " + expressionTwo + " ODER " + partsOne[1] + " UND " + expressionTwo;
            }
        }

        return newToken;
    }

    private String buildConfig(String[] descriptions, ArrayList<String> attributes, ArrayList<String> predicates) {
        System.out.println("In Build config");
        String config = "";
        config = config.concat("{\"description\": \"please provide the following credentials: ");
        if (descriptions[0].equals("")) {
            System.out.println("Description attributes leer");
            config = config.concat(descriptions[1]);
        } else if (descriptions[1].equals("")) {
            System.out.println("Description predicates leer");
            config = config.concat(descriptions[0]);
        } else {
            System.out.println("Keine description leer");
            config = config.concat(descriptions[0]);
            config = config.concat(" UND (");
            config = config.concat(descriptions[1]);
            config = config.concat(" )");
        }
        config = config.concat("\",");
        if (!attributes.isEmpty()) {
            System.out.println("Attribute nicht leer");
            String processedAttributes = buildAllAttributes(attributes);
            config = config.concat(processedAttributes);
            if (!predicates.isEmpty()) {
                System.out.println("Attribute nicht leer, prädikate auch nicht");
                config = config.concat(",");
            }
        }
        if (!predicates.isEmpty()) {
            System.out.println("Prädikate nicht leer");
            String processedPredicates = buildAllPredicates(predicates);
            config = config.concat(processedPredicates);
        }
        config = config.concat("}");
        return config;
    }

    /**
     * Baut aus den attribute Tokens das requestedAttributes JSON Objekt. Tokens müssen dafür eintwerder ein "UND" sein, oder eine Veroderung von Attributen
     * @param attributes die in Token vorliegenden Attribute
     * @return das fertig gebaute requestAttributes JSON Objekt
     */
    private String buildAllAttributes(ArrayList<String> attributes) {
        System.out.println("In build attributes");
        String processedAttributes = "";
        processedAttributes = processedAttributes.concat("\"requestedAttributes\": {");
        ArrayList<String> proofAttributeInfos;
        if (attributes.contains("UND")) {
            attributes.removeIf(str -> str.equals("UND"));
        }
        proofAttributeInfos = attributes;
        for (int i = 0; i < proofAttributeInfos.size(); i++) {
            processedAttributes = processedAttributes.concat("\"attribute"+i);
            processedAttributes = processedAttributes.concat("\": {\"name\": \"");
            String name;
            if (proofAttributeInfos.get(i).contains("=")) {
                name = getAttributeName(proofAttributeInfos.get(i));
            } else {
                name = "first_name";    //TODO: Lösung finden, wie der Name bei Nichtabfrage der Attribute sein muss
            }
            processedAttributes = processedAttributes.concat(name);
            processedAttributes = processedAttributes.concat("\",\"restrictions\": [");
            String filter = buildAttributeFilter(proofAttributeInfos.get(i));
            processedAttributes = processedAttributes.concat(filter);
            processedAttributes = processedAttributes.concat("]}");
            if (i+1 != proofAttributeInfos.size()) {
                processedAttributes = processedAttributes.concat(",");
            }
        }
        processedAttributes = processedAttributes.concat("}");
        return processedAttributes;
    }

    /**
     * Gibt von einem Token in, welchem für ein bestimmtes Attribut Gleichheit gefordert wird, den Namen dieses Attributs zurück.
     * @param attribute das Token für welches der Name bestimmt werden soll.
     * @return den Namen des Attributs.
     */
    private String getAttributeName(String attribute) {
        int k = attribute.indexOf(".");
        int l = attribute.indexOf("=");
        String attributeName = attribute.substring(k+1,l);
        return attributeName;
    }

    /**
     * Baut für ein Token den AttributeFilter. Ein Token ist entweder ein atomares Attribut oder eine Veroderung mehrerer.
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

            /**
            //-----------------------------------------------------------------------------------------------------------
            if (atomicAttributes[i].contains("=")) {
                int k = atomicAttributes[i].indexOf(".");
                int l = atomicAttributes[i].indexOf("=");
                String attributeName = atomicAttributes[i].substring(k+1,l);
                String attributeValue = atomicAttributes[i].substring(l+1);
                processedAttributeFilter = processedAttributeFilter.concat("\"attributeValue\": {\"name\": \"");
                processedAttributeFilter = processedAttributeFilter.concat(attributeName);
                processedAttributeFilter = processedAttributeFilter.concat("\",\"value\": \"");
                processedAttributeFilter = processedAttributeFilter.concat(attributeValue);
                processedAttributeFilter = processedAttributeFilter.concat("\"}");
            } else {
                processedAttributeFilter = processedAttributeFilter.concat("\"credentialDefinitionId\": \"$");
                processedAttributeFilter = processedAttributeFilter.concat(atomicAttributes[i]);
                processedAttributeFilter = processedAttributeFilter.concat("\"");
            }
            if (i+1 != atomicAttributes.length) {
                processedAttributeFilter = processedAttributeFilter.concat("},");
            } else {
                processedAttributeFilter = processedAttributeFilter.concat("}");
            }
            //-----------------------------------------------------------------------------------------------------------
            **/


            int k = atomicAttributes[i].indexOf(".");
            int l = atomicAttributes[i].indexOf("=");
            String attributeName = atomicAttributes[i].substring(k+1,l);
            String attributeValue = atomicAttributes[i].substring(l+1);
            processedAttributeFilter = processedAttributeFilter.concat("\"attributeValue\": {\"name\": \"");
            processedAttributeFilter = processedAttributeFilter.concat(attributeName);
            processedAttributeFilter = processedAttributeFilter.concat("\",\"value\": \"");
            processedAttributeFilter = processedAttributeFilter.concat(attributeValue);
            processedAttributeFilter = processedAttributeFilter.concat("\"}},{ \"credentialDefinitionId\": \"$");
            int credDefIdEnd = atomicAttributes[i].indexOf(".");
            String credDefId = atomicAttributes[i].substring(0,credDefIdEnd);
            processedAttributeFilter = processedAttributeFilter.concat(credDefId);
            processedAttributeFilter = processedAttributeFilter.concat("\"}");
            if (i+1 != atomicAttributes.length) {
                processedAttributeFilter = processedAttributeFilter.concat(",");
            }
        }
        return processedAttributeFilter;
    }

    private String buildAllPredicates(ArrayList<String> predicates) {
        System.out.println("In build predicates");
        String processedPredicates = "";
        ArrayList<String> proofPredicateInfos;
        processedPredicates = processedPredicates.concat("\"requestedPredicates\": {");
        if (predicates.contains("UND")) {
            predicates.removeIf(str -> str.equals("UND"));
        }
        proofPredicateInfos = predicates;
        for (int i = 0; i < proofPredicateInfos.size(); i++) {
            processedPredicates = processedPredicates.concat("\"predicate"+i);
            processedPredicates = processedPredicates.concat("\": {\"name\": \"");
            String[] predicateInfos = getPredicateInfos(proofPredicateInfos.get(i));
            String name = predicateInfos[0];
            String predicateType = predicateInfos[1];
            String predicateValue = predicateInfos[2];
            System.out.println("In buildAllPredicates im for an stelle " + proofPredicateInfos.get(i) + " mit name: " + name + " und typ: " + predicateType + " und value: " + predicateValue);
            processedPredicates = processedPredicates.concat(name);
            processedPredicates = processedPredicates.concat("\",\"predicateType\": \"");
            processedPredicates = processedPredicates.concat(predicateType);
            processedPredicates = processedPredicates.concat("\",\"predicateValue\": \"");
            if (predicateValue.equals("Aktueller_Tag")) {
                processedPredicates = processedPredicates.concat("$TODAY-YYYYMMDD");
            }
            processedPredicates = processedPredicates.concat("\",\"restrictions\": [");
            String filter = buildPredicateFilter(proofPredicateInfos.get(i));
            processedPredicates = processedPredicates.concat(filter);
            processedPredicates = processedPredicates.concat("]}");
            if (i+1 != proofPredicateInfos.size()) {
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
        System.out.println("In getPredicateInfo mit predicate = " + predicate);
        String[] infos = new String[3];
        int beginningOfName = predicate.indexOf(".");
        int endOfName;
        int beginningOfValue;
        int endOfValue;
        if (predicate.contains("<")) {
            infos[1] = "<";
            endOfName = predicate.indexOf("<");
            beginningOfValue = predicate.indexOf("<");
        } else if (predicate.contains("<=")) {
            infos[1] = "<=";
            endOfName = predicate.indexOf("<=");
            beginningOfValue = predicate.indexOf("=");
        } else if (predicate.contains(">")) {
            infos[1] = ">";
            endOfName = predicate.indexOf(">");
            beginningOfValue = predicate.indexOf(">");
        } else {
            infos[1] = ">=";
            endOfName = predicate.indexOf(">=");
            beginningOfValue = predicate.indexOf("=");
        }
        if (predicate.contains(" ODER ")) {
            endOfValue = predicate.indexOf(" ODER ");
            infos[2] = predicate.substring(beginningOfValue+1,endOfValue);
        } else {
            infos[2] = predicate.substring(beginningOfValue+1);
        }
        infos[0] = predicate.substring(beginningOfName+1,endOfName);
        return infos;
    }

    /**
     * Baut für ein Token den PredicateFilter. Ein Token ist entweder ein atomares Prädikat oder eine Veroderung mehrerer.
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
            String credDefId = atomicPredicates[i].substring(0,credDefIdEnd);
            processedPredicateFilter = processedPredicateFilter.concat(credDefId);
            processedPredicateFilter = processedPredicateFilter.concat("\"");
            if (i+1 != atomicPredicates.length) {
                processedPredicateFilter = processedPredicateFilter.concat("},");
            } else {
                processedPredicateFilter = processedPredicateFilter.concat("}");
            }
        }
        return processedPredicateFilter;
    }

}
