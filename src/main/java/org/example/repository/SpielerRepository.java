package org.example.repository;

import org.example.model.Spieler;

public class SpielerRepository extends AbstractRepository<Spieler>{
    @Override
    public void delete(Object id) {
        data.removeIf(c -> Integer.valueOf(c.getId()).equals(id));
    }

//    public Spieler findById(int id) {
//        return findOne(p -> p.getId() == id).orElse(null);
//    }
}
