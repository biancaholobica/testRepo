package org.example.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public abstract class AbstractRepository<T> {
    protected List<T> data = new ArrayList<>();

    public void loadFromJson(String path, Class<T[]> clazz) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        T[] array = mapper.readValue(new File(path), clazz);
        data = new ArrayList<>(Arrays.asList(array));
    }

    //de ex daca atunci cand adaugam ceva vrem sa se adauge si in fisier
    //ex: dupa ce am adaugat: sr.saveToJson("spieler_actualizati.json");
//    public void saveToJson(String path) throws IOException {
//        ObjectMapper mapper = new ObjectMapper();
//        mapper.registerModule(new JavaTimeModule());
//        // Scrie lista de date înapoi în fișierul JSON
//        mapper.writerWithDefaultPrettyPrinter().writeValue(new File(path), data);
//    }

    // OPERAȚII CRUD DE BAZĂ
    public void add(T item) {
        data.add(item);
    }

    public List<T> getAll() {
        return data;
    }

    public void delete(Object id){

    }

    /**
     * Găsește un element în funcție de un criteriu (ID).
     * Deoarece T este generic, transmitem condiția ca un Predicate.
     */
//    public Optional<T> findOne(java.util.function.Predicate<T> condition) {
//        return data.stream()
//                .filter(condition)
//                .findFirst();
//    }
}


//VARIANTA .tsv
//public void loadFromTsv(String path) throws IOException {
//    data = new ArrayList<>();
//    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
//        String line = br.readLine(); // Salt peste header [cite: 170, 176]
//        while ((line = br.readLine()) != null) {
//            if (!line.isBlank()) {
//                data.add(mapLineToEntity(line));
//            }
//        }
//    }
//}
//
//Fiecare repo va decide cum transformă o linie TSV în obiect
//protected abstract T mapLineToEntity(String line);


//.xml
//package org.example.repository;
//
//import com.fasterxml.jackson.dataformat.xml.XmlMapper;
//import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
//import java.io.File;
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//
//public abstract class AbstractRepository<T> {
//    protected List<T> data = new ArrayList<>();
//
//    /**
//     * Încarcă datele din XML.
//     * @param path Calea către fișierul .xml
//     * @param clazz Clasa array-ului (ex: Organisation[].class)
//     */
//    public void loadFromXml(String path, Class<T[]> clazz) throws IOException {
//        XmlMapper xmlMapper = new XmlMapper();
//        // Înregistrăm modulul pentru a putea parsa LocalDate (YYYY-MM-DD)
//        xmlMapper.registerModule(new JavaTimeModule());
//
//        // Citim fișierul și convertim array-ul în listă
//        T[] array = xmlMapper.readValue(new File(path), clazz);
//        data = new ArrayList<>(Arrays.asList(array));
//    }
//
//    public void add(T item) {
//        data.add(item);
//    }
//
//    public List<T> getAll() {
//        return data;
//    }
//
//    public abstract void delete(Object id);
//}