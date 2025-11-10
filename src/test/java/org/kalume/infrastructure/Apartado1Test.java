package org.kalume.infrastructure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.kalume.model.AnimeData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Apartado1Test {
    CRUDRepository crudRepository;

    @BeforeEach
    public void setup() {
        crudRepository = new CRUDRepository();
    }

    @Test
    void getAnimesWithinTwoScores(){
        Double [] numbers = {7.0,8.0};
        String hql = "from AnimeData where score >= :minValue and score <= :maxValue";
        List<HashMap<String,String>> parameters = new ArrayList<>();
        HashMap<String,String> map1 = new HashMap<>();
        map1.put("minValue",numbers[0].toString());
        map1.put("maxValue",numbers[1].toString());
        parameters.add(map1);
        List<AnimeData> values = crudRepository.executeEntityQuery(hql,parameters);

        values.forEach(System.out::println);
    }

}
