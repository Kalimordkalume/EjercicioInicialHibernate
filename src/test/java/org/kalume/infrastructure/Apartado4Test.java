package org.kalume.infrastructure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.kalume.model.AnimeData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Apartado4Test {
    CRUDRepository crudRepository;

    @BeforeEach
    public void setup() {
        crudRepository = new CRUDRepository();
    }

    @Test
    void getNewestAndOldestInfo() {
        String hqlMinYear = "select min(a.year) from AnimeData a";
        Double minYear = crudRepository.executeValueQuery(hqlMinYear, null, Double.class);

        String hqlMaxYear = " select max(a.year) from AnimeData a";
        Double maxYear = crudRepository.executeValueQuery(hqlMaxYear, null, Double.class);

        String hqlGeneral = "from AnimeData a where a.year = :Year";
        List<HashMap<String,String>> parameters = new ArrayList<>();
        HashMap<String, String> paramsOldest = new HashMap<>();
        paramsOldest.put("Year", String.valueOf(minYear));
        parameters.add(paramsOldest);



        List<AnimeData> oldestAnimes = crudRepository.executeEntityQuery(hqlGeneral, parameters);
        oldestAnimes.forEach(System.out::println);


        parameters.clear();

        HashMap<String, String> paramsNewest = new HashMap<>();
        paramsNewest.put("Year", String.valueOf(maxYear));
        parameters.add(paramsNewest);

        List<AnimeData> newestAnimes = crudRepository.executeEntityQuery(hqlGeneral, parameters);
        newestAnimes.forEach(System.out::println);
    }
}
