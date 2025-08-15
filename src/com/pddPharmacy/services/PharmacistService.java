package com.pddPharmacy.services;

import com.pddPharmacy.data.models.Drug;
import com.pddPharmacy.data.repositories.Drugs;
import com.pddPharmacy.dtos.requests.AddDrugRequest;
import com.pddPharmacy.dtos.responses.AddDrugResponse;

import static com.pddPharmacy.utils.Mappers.map;

public class PharmacistService {
    private Drugs drugs = new Drugs();

    public AddDrugResponse addDrug(AddDrugRequest addDrugRequest) { // String name, Category category, Type type...
        Drug drug = map(addDrugRequest);
        Drug savedDrug = drugs.save(drug);
        return map(savedDrug);
    }
}
