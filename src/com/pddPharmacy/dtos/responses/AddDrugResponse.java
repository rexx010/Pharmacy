package com.pddPharmacy.dtos.responses;

public class AddDrugResponse {
    private int drugId;
    private String drugName;

    public void setDrugId(int drugId) {
        this.drugId = drugId;
    }
    public int getDrugId() {
        return drugId;
    }

    public void setDrugName(String drugName) {
        this.drugName = drugName;
    }
    public String getName() {
        return drugName;
    }
}
