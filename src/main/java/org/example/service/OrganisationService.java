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

    // ==========================================
    // AUFGABE 1. b) - Filtrare după capacitate
    // ==========================================

    /**
     * Returnează meciurile care au o capacitate a stadionului mai mare sau egală cu valoarea introdusă.
     * @param capacity Valoarea prag introdusă de utilizator.
     */
    public List<Organisation> getSpieleWithCapacityValue(int capacity){
        return or.getAll().stream()
                .filter(s -> s.getKapazitat() >= capacity)
                .toList();
    }

    // ==========================================
    // AUFGABE 1. c) - Filtrare München după dată
    // ==========================================

    /**
     * Returnează meciurile care au loc în München după data de 2024-06-30.
     * Rezultatele sunt sortate cronologic după dată.
     */
    public List<Organisation> getGamesByDateAndCity(){
        // Definim data limită conform cerinței
        LocalDate cutoffDate = LocalDate.parse("2024-06-30");

        return or.getAll().stream()
                // Filtrăm orașul (ignoring case pentru siguranță)
                .filter(game -> game.getOrt().equalsIgnoreCase("Munchen"))
                // Filtrăm meciurile care au loc strict după data stabilită
                .filter(game -> game.getDatum().isAfter(cutoffDate))
                // Sortăm crescător după data meciului
                .sorted(Comparator.comparing(Organisation::getDatum))
                .toList();
    }

    // ==========================================
    // AUFGABE 1. d) - Statistici și Export în Fișier
    // ==========================================

    /**
     * Calculează numărul de meciuri pentru fiecare oraș și salvează rezultatul într-un fișier text.
     * Formatul cerut în fișier: Stadt%Anzahl
     * @param fileName Numele fișierului de ieșire (ex: "spielanzahl.txt")
     */
    public void exportStatsIntoFile(String fileName) throws IOException {
        // 1. Grupare și Numărare (Agregare):
        // Creăm un Map unde cheia este orașul (String) și valoarea este numărul de apariții (Long)
        Map<String, Long> stats = or.getAll().stream()
                .collect(Collectors.groupingBy(Organisation::getOrt, Collectors.counting()));

        // 2. Sortare și Formatare pentru export:
        // Transformăm Map-ul într-un Stream de intrări (Entry) pentru a putea sorta
        List<String> output = stats.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder()) // Sortează descrescător după numărul de meciuri
                        .thenComparing(Map.Entry.comparingByKey())) // În caz de egalitate la număr, sortează alfabetic după oraș
                .map(e -> e.getKey() + "%" + e.getValue()) // Transformă fiecare intrare în formatul de text "Oraș%Număr"
                .collect(Collectors.toList());

        // 3. Salvare fizică pe disc:
        // Folosim Files.write pentru a scrie lista de string-uri în fișier, fiecare pe o linie nouă
        Files.write(Paths.get(fileName), output);
    }
}