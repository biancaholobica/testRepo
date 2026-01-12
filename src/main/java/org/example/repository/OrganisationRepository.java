package org.example.repository;

import org.example.model.Organisation;

public class OrganisationRepository extends AbstractRepository<Organisation> {
    @Override
    public void delete(Object id) {
        // Metodă neutilizată pentru Organisation
    }
}

//VARIANTA .tsv
//package org.example.repository;
//
//import org.example.model.Organisation;
//import java.time.LocalDate;
//
//public class OrganisationRepository extends AbstractRepository<Organisation> {
//
//    @Override
//    protected Organisation mapLineToEntity(String line) {
//        // Împărțim linia după TAB (\t) [cite: 170-176]
//        String[] parts = line.split("\t");
//
//        Organisation org = new Organisation();
//        org.setId(Integer.parseInt(parts[0].trim()));
//        org.setTeam1(parts[1].trim());
//        org.setTeam2(parts[2].trim());
//        org.setDatum(LocalDate.parse(parts[3].trim())); // YYYY-MM-DD [cite: 145]
//        org.setOrt(parts[4].trim());
//        org.setKapazitat(Integer.parseInt(parts[5].trim()));
//
//        return org;
//    }
//
//    @Override
//    public void delete(Object id) {
//        data.removeIf(org -> org.getId() == (int)id);
//    }
//}


//.xml
//package org.example.repository;
//
//import org.example.model.Organisation;
//
//public class OrganisationRepository extends AbstractRepository<Organisation> {
//
//    @Override
//    public void delete(Object id) {
//        if (id instanceof Integer targetId) {
//            data.removeIf(org -> org.getId() == targetId);
//        }
//    }
//}

//dependency for xml:
//<dependency>
//    <groupId>com.fasterxml.jackson.dataformat</groupId>
//    <artifactId>jackson-dataformat-xml</artifactId>
//    <version>2.15.2</version>
//</dependency>