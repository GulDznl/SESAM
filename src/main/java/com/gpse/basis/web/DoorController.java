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
        String config = description.getConfig();
        //String[] configs = trimConfig(config);
        //ArrayList<String> attributes = tokenize(configs[0]);
        //ArrayList<String> predicates = tokenize(configs[1]);
        //rearrangeTokens(attributes);
        //rearrangeTokens(predicates);
        RestDoorController restDoorController = new RestDoorController();
        restDoorController.addDoor(doorName, config);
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
                tokens.add(config.substring(i,j));  //Da substring exklusiv j: das ')' weglassen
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

        for (int m = 0; m < tokens.size(); m++) {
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
                    tokens.add(l-1, newToken);
                }
                l++;
            }
        }

        System.out.println("Tokens nach zweitem Schritt:");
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

}
