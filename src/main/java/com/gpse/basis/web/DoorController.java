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

    private ArrayList<String> tokenize(String config) {
        ArrayList<String> tokens = new ArrayList<>();
        int i = 0;
        System.out.println(config);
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

}
