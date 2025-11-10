package org.kalume.infrastructure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

public class Apartado5Test {
    CRUDRepository crudRepository;

    @BeforeEach
    public void setup() {
        crudRepository = new CRUDRepository();
    }

    @Test
    void getCountOfAnimesByStudio() {
        String hql = "select a.studios, sum(a.episodes) from AnimeData a group by a.studios";

        List<Object[]> results = crudRepository.executeTupleQuery(hql, null);

        for (Object[] row : results) {
            String studio = (String) row[0];
            Double totalEpisodes = (Double) row[1];
            System.out.println(studio + " -> " + totalEpisodes);
        }

    }

    @Test
    void getMaximumScoreByStudio(){
        String hql = "select a.studios, max(a.score) " +
                "from AnimeData a " +
                "group by a.studios";

        List<Object[]> results = crudRepository.executeTupleQuery(hql, null);

        for (Object[] row : results) {
            String studio = (String) row[0];
            Double maxScore = (Double) row[1];
            System.out.println(studio + " -> " + maxScore);
        }

    }
}
