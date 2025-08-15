package com.pddPharmacy.utils;

import com.pddPharmacy.data.models.Drug;
import com.pddPharmacy.dtos.requests.AddDrugRequest;
import com.pddPharmacy.dtos.responses.AddDrugResponse;

public class Mappers {
    public static Drug map(AddDrugRequest addDrugRequest) {
        Drug drug = new Drug();
        drug.setName(addDrugRequest.getName());
        drug.setType(addDrugRequest.getType());
        drug.setCategory(addDrugRequest.getCategory());
        drug.setExpiry(addDrugRequest.getExpiry());
        drug.setManufacturingDate(addDrugRequest.getManufacturingDate());
        drug.setQuantity(addDrugRequest.getQuantity());
        return drug;
    }
    public static AddDrugResponse map(Drug savedDrug){
        AddDrugResponse addDrugResponse = map(savedDrug);
        addDrugResponse.setDrugId(savedDrug.getId());
        addDrugResponse.setDrugName(savedDrug.getName());
        return addDrugResponse;
    }
}
