package com.gpse.basis.domain.Building;

import com.gpse.basis.domain.Credentials.Credential;
import com.gpse.basis.domain.Credentials.CredentialService;
import com.gpse.basis.web.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class BuildingController {
    private BuildingService service;

    @Autowired
    public BuildingController(BuildingService service) {
        this.service = service;
    }
    @GetMapping("/buildings")
    public List<Building> showBuildingList() {
        List<Building> buildings = service.getBuildingList();
        System.out.println(buildings.get(0).getName());
        return buildings;
    }
}
