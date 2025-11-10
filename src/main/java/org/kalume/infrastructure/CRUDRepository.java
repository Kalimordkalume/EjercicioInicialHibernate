package org.kalume.infrastructure;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.kalume.model.AnimeData;

import java.util.HashMap;
import java.util.List;

public class CRUDRepository implements CRUD<AnimeData>{
    private final Configuration CFG;
    private final SessionFactory SF;

    public CRUDRepository() {
        this.CFG = new Configuration().configure();
        this.SF = CFG.buildSessionFactory();
    }

    @Override
    public boolean save(AnimeData animeData) {
        try (Session session = SF.openSession()) {
            Transaction tx = session.beginTransaction();

            session.persist(animeData);
            tx.commit();

            return true;
        }

    }

    @Override
    public boolean update(AnimeData animeData) {
        try(Session session = SF.openSession()) {
            Transaction tx = session.beginTransaction();

            AnimeData result = session.merge(animeData);

            if (result != null){
                tx.commit();
                return true;
            }
            else {
                tx.rollback();
                return false;
            }

        }

    }

    @Override
    public boolean delete(AnimeData animeData) {
        try (Session session = SF.openSession()) {
            Transaction tx = session.beginTransaction();
            session.remove(animeData);
            tx.commit();
            return true;
        }

    }

    @Override
    public AnimeData retrieve(String id) {
        try (Session s = SF.openSession())
        {
            return s.find(AnimeData.class, id);
        }
    }

    @Override
    public List<AnimeData> retrieveAll() {
        return List.of();
    }

    @Override
    public List<AnimeData> executeEntityQuery(String hql, List<HashMap<String,String>> parameters) {
        try (Session session = SF.openSession()) {
            Transaction tx = session.beginTransaction();
            Query<AnimeData> query = session.createQuery(hql, AnimeData.class);

            if (parameters != null) {
                parameters.forEach((param)->{
                    param.keySet().forEach(key->{

                        query.setParameter(key, param.get(key));
                    });

                });
            }


            if (query.getResultList().isEmpty()){
                tx.rollback();
                return null;
            }
            else {
                tx.commit();
                return query.getResultList();
            }


        }

    }

    @Override
    public List<Object[]> executeTupleQuery(String hql, List<HashMap<String, Object>> parameters) {
        try (Session session = SF.openSession()) {
            Transaction tx = session.beginTransaction();


            Query<Object[]> query = session.createQuery(hql, Object[].class);


            if (parameters != null) {
                parameters.forEach(param -> {
                    param.keySet().forEach(key -> {
                        query.setParameter(key, param.get(key));
                    });
                });
            }

            List<Object[]> results = query.getResultList();

            if (results.isEmpty()) {
                tx.rollback();
                return null;
            } else {
                tx.commit();
                return results;
            }
        }
    }



    @Override
    public <T> T executeValueQuery(String hql, List<HashMap<String, String>> parameters, Class<T> clazz) {
        try (Session session = SF.openSession()) {
            Transaction tx = session.beginTransaction();
            Query<T> query = session.createQuery(hql, clazz);

            if (parameters != null) {
                parameters.forEach(param -> param.forEach(query::setParameter));
            }

            T result = query.uniqueResult();
            tx.commit();
            return result;
        }
    }

}
