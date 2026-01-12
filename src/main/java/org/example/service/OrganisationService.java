package org.example.service;

import org.example.model.Organisation;
import org.example.repository.OrganisationRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class OrganisationService {
    private final OrganisationRepository or;
    public OrganisationService(OrganisationRepository or) {
        this.or = or;
    }

    Scanner sc = new Scanner(System.in);
    String opt = "";

    //A1b)the games with a capacity >= than an inserted value
    public List<Organisation> getSpieleWithCapacityValue(int capacity){
        return or.getAll().stream()
                .filter(s -> s.getKapazitat() >= capacity)
                .toList();
    }

    public List<Organisation> getGamesByDateAndCity(){
        LocalDate cutoffDate = LocalDate.parse("2024-06-30");
        return or.getAll().stream()
                .filter(game -> game.getOrt().equalsIgnoreCase("Munchen"))
                .filter(game -> game.getDatum().isAfter(cutoffDate))
                .sorted(Comparator.comparing(Organisation::getDatum))
                .toList();
    }

    public void exportStatsIntoFile(String fileName) throws IOException {
        // 1. Grupare după oraș și numărare
        Map<String, Long> stats = or.getAll().stream()
                .collect(Collectors.groupingBy(Organisation::getOrt, Collectors.counting()));

        // 2. Sortare și formatare pentru export
        List<String> output = stats.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder()) // Descrescător după număr
                        .thenComparing(Map.Entry.comparingByKey())) // Alfabetic după numele orașului
                .map(e -> e.getKey() + "%" + e.getValue()) // Format: Stadt%Anzahl
                .collect(Collectors.toList());

        // 3. Salvare în fișier
        Files.write(Paths.get(fileName), output);
    }
}
