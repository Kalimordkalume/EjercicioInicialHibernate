package org.kalume.infrastructure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.kalume.model.AnimeData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Apartado2Test {
    CRUDRepository crudRepository;

    @BeforeEach
    public void setup() {
        crudRepository = new CRUDRepository();
    }

    @Test
    void getAnimesWithRomanceInCategory(){
        String valueToBeFound = "%Romance%";
        String hql = "from AnimeData where genres like :valueToBeFound";
        List<HashMap<String,String>> parameters = new ArrayList<>();
        HashMap<String,String> map1 = new HashMap<>();
        map1.put("valueToBeFound",valueToBeFound);

        parameters.add(map1);
        List<AnimeData> values = crudRepository.executeEntityQuery(hql,parameters);

        values.forEach(System.out::println);
    }

}
