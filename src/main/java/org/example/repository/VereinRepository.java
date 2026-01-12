package org.example.repository;

import org.example.model.Verein;

public class VereinRepository extends AbstractRepository<Verein>{
    @Override
    public void delete(Object id) {
        data.removeIf(c -> Integer.valueOf(c.getId()).equals(id));
    }
}
