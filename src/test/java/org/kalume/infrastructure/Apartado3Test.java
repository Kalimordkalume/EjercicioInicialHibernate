package org.kalume.infrastructure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.kalume.model.AnimeData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Apartado3Test {
    CRUDRepository crudRepository;

    @BeforeEach
    public void setup() {
        crudRepository = new CRUDRepository();
    }

    @Test
    void getAnimesWithLesserScoreThanAverage() {

        String hqlAverage = "select avg(a.score) from AnimeData a";
        Double averageRating = crudRepository.executeValueQuery(hqlAverage, null, Double.class);

        String hql = "from AnimeData a where a.score < :averageRating";

        List<HashMap<String, String>> parameters = new ArrayList<>();
        HashMap<String, String> map1 = new HashMap<>();
        map1.put("averageRating", String.valueOf(averageRating));
        parameters.add(map1);

        List<AnimeData> queryResult = crudRepository.executeEntityQuery(hql, parameters);

        queryResult.forEach(e -> System.out.println(e));
    }

}
