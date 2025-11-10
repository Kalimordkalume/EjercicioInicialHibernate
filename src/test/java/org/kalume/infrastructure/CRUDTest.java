package org.kalume.infrastructure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.kalume.model.AnimeData;

import static org.junit.jupiter.api.Assertions.assertNotNull;


public class CRUDTest {
    CRUDRepository crudRepository;

    @BeforeEach
    public void setUp() {
        crudRepository = new CRUDRepository();
    }


    @Test
    void retrieveTest(){

        String[] ids = {"Attack on Titan","Demon Slayer: Kimetsu no Yaiba"};

        for (String id : ids) {
            AnimeData result = crudRepository.retrieve(id);
            System.out.println(result);
            assertNotNull(result,"No se encontró el registro con id " +  id);
        }




    }
}
