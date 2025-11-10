package org.kalume.infrastructure;

import org.kalume.model.AnimeData;

import java.util.HashMap;
import java.util.List;

public interface CRUD<Model> {


    public boolean save(Model model);
    public boolean update(Model model);
    public boolean delete(Model model);
    public Model retrieve(String id);
    public List<Model> retrieveAll();
    public List<AnimeData> executeEntityQuery(String hql, List<HashMap<String,String>> parameters);

    List<Object[]> executeTupleQuery(String hql, List<HashMap<String, Object>> parameters);

    <T> T executeValueQuery(String hql, List<HashMap<String, String>> parameters, Class<T> clazz);
}
