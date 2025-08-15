package com.pddPharmacy.data.repositories;

import com.pddPharmacy.data.models.Drug;

import java.util.ArrayList;
import java.util.List;

public class Drugs {
    private List<Drug> drugs;
    private int id = 0;
    public Drugs(){
        drugs = new ArrayList<>();
    }
    private void saveNew(Drug drug) {
        drug.setId(generateId());
        drugs.add(drug);
    }
    public Drug save(Drug drug){
        if (isNew(drug))saveNew(drug);
        else updateDrug(drug);
        return drug;
    }

    private boolean isNew(Drug drug) {
        return drug.getId() == 0;
    }

    private void updateDrug(Drug drug) {
        deleteById(drug.getId());
        drugs.add(drug);
    }

    private void deleteById(int id) {
        for (Drug drug : drugs) {
            if(drug.getId() == id){
                drugs.remove(drug);
                break;
            }
        }
    }

    private int generateId() {
        return drugs.size() + 1;
    }

    public long drugCounter() {
        return drugs.size();
    }

    public Drug findById(int id) {
        for(Drug  d : drugs) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    public void delete(Drug panadol) {
        deleteById(panadol.getId());
    }

    public Drug findByName(String panadol) {
        for(Drug drug : drugs){
            if(drug.getName().equals(panadol)){
                return drug;
            }
        }
        return null;
    }
}
