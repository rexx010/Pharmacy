package com.pddPharmacy.controllers;

import com.pddPharmacy.dtos.requests.AddDrugRequest;
import com.pddPharmacy.dtos.responses.AddDrugResponse;
import com.pddPharmacy.services.PharmacistService;

public class PharmacistController {
    private PharmacistService pharmacistService = new PharmacistService();

    public AddDrugResponse recordNewDrug(AddDrugRequest addDrugRequest) {
        return pharmacistService.addDrug(addDrugRequest);
    }
}
