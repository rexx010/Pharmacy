package com.pddPharmacy.data.repositories.data.repositories;

import com.pddPharmacy.data.models.Drug;
import com.pddPharmacy.data.repositories.Drugs;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DrugsTest {
    private Drugs drugs;
    @BeforeEach
    void setup() {
        drugs = new Drugs();
    }
    @Test
    public void addDrugs_countIsOneTest(){
        Drug panadol = new Drug();
        drugs.save(panadol);
        assertEquals(1, drugs.drugCounter());
    }
    @Test
    public void addDrugs_countIsTwoTest(){
        Drug panadol = new Drug();
        drugs.save(panadol);
        Drug yeast = new Drug();
        drugs.save(yeast);
        assertEquals(2, drugs.drugCounter());
    }
    @Test
    public void saveDrugs_getSavedDrugsTest(){
        Drug panadol = new Drug();
        Drug firstDrug = drugs.save(panadol);
        Drug yeast = new Drug();
        Drug secondDrug = drugs.save(yeast);
        assertEquals(yeast, secondDrug);
    }
//    @Test
//    public void addSameDrug_countIsOneTest(){
//        Drug panadol = new Drug();
//        drugs.save(panadol);
//        drugs.save(yeast);
//        assertEquals(2, drugs.drugCounter());
//    }
    @Test
    public void findDrugsByIDTest(){
        Drug panadol = new Drug();
        Drug firstDrug = drugs.save(panadol);
        Drug yeast = new Drug();
        Drug secondDrug = drugs.save(yeast);
        assertEquals(firstDrug, drugs.findById(panadol.getId()));
    }
    @Test
    public void addTwoDrugs_getTwoSavedDrugsByIdTest(){
        Drug panadol = new Drug();
        Drug firstDrug = drugs.save(panadol);
        Drug yeast = new Drug();
        Drug secondDrug = drugs.save(yeast);
        assertEquals(firstDrug, drugs.findById(panadol.getId()));
        assertEquals(secondDrug,  drugs.findById(yeast.getId()));
    }

    @Test
    public void addTwoDrugs_DeleteByEntity(){
        Drug panadol = new Drug();
        drugs.save(panadol);
        assertEquals(1, drugs.drugCounter());

        Drug yeast = new Drug();
        drugs.save(yeast);
        assertEquals(2, drugs.drugCounter());
        drugs.delete(panadol);
        assertEquals(1, drugs.drugCounter());
    }

    @Test
    public void addDrug_findDrugByName(){
        Drug drug = new Drug();
        drug.setName("panadol");
        drugs.save(drug);
        assertTrue(drug.equals(drugs.findByName("panadol")));
    }

    @Test
    public void addTheSameDrugTwice_countIsOne(){
        Drug panadol = new Drug();
        Drug savedDrug = drugs.save(panadol);
        assertEquals(1, drugs.drugCounter());
        drugs.save(savedDrug);
        assertEquals(1, drugs.drugCounter());
    }

}