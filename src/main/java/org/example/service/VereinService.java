package org.example.service;

import org.example.model.Spieler;
import org.example.model.Verein;
import org.example.repository.SpielerRepository;
import org.example.repository.VereinRepository;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class VereinService {
    private final SpielerRepository sr;
    private final VereinRepository vr;

    public VereinService(SpielerRepository sr, VereinRepository vr){
        this.sr = sr;
        this.vr = vr;
    }

    // ==========================================
    // AUFGABE 2. a) - Operații CRUD pentru Jucători
    // ==========================================

    /**
     * Adaugă un jucător nou în repository-ul de jucători.
     */
    public void addSpieler(Spieler s){
        sr.add(s);
    }

    /**
     * Șterge un jucător pe baza ID-ului său.
     */
    public void removeSpieler(int id){
        sr.delete(id);
    }

    /**
     * Actualizează datele unui jucător existent găsit după ID.
     */
    public void updateSpieler(int id, String newName, int newAlter, int newPosition, double newMarkewert) {
        sr.getAll().stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .ifPresent(p -> {
                    p.setName(newName);
                    p.setAlter(newAlter);
                    p.setPosition(newPosition);
                    p.setMarkwert(newMarkewert);
                });
    }

    /**
     * Returnează lista completă de jucători.
     */
    public List<Spieler> getAllPlayers(){
        return sr.getAll();
    }

    // ==========================================
    // EXERCIȚII EXTRA - Lucru cu Stream-uri
    // ==========================================

    /**
     * Găsește numărul total de jucători cu vârsta între 18 și 21 de ani.
     */
    public Long getAllPlayersBetween18And21(){
        return sr.getAll().stream()
                .filter(s -> s.getAlter() <= 21 && s.getAlter() >= 18)
                .count();
    }

    /**
     * Returnează o listă cu numele jucătorilor de pe poziția 1 (ex: Portari).
     */
    public List<String> getPlayersInPosition1(){
        return sr.getAll().stream()
                .filter(p -> p.getPosition() == 1)
                .map(Spieler::getName)
                .toList();
    }

    /**
     * Verifică dacă există cel puțin un jucător cu valoare de piață peste 10 milioane.
     */
    public boolean playerWithValueBiggerThan(){
        return sr.getAll().stream()
                .anyMatch(p -> p.getMarkwert() >= 10000000);
    }

    /**
     * Returnează top 3 cei mai scumpi jucători care au sub 25 de ani.
     */
    private List<Spieler> getMostExpensivePlayers(){
        return sr.getAll().stream()
                .filter(p -> p.getAlter() < 25)
                .sorted(Comparator.comparing(Spieler::getMarkwert).reversed())
                .limit(3)
                .toList();
    }

    /**
     * Calculează media valorii de piață a tuturor jucătorilor.
     */
    public double getAverageMarktwert(){
        return sr.getAll().stream()
                .mapToDouble(Spieler::getMarkwert)
                .average()
                .orElse(0.0);
    }

    // ==========================================
    // AUFGABE 2. b) - Operații CRUD pentru Cluburi (Vereine)
    // ==========================================

    /**
     * Adaugă un club nou.
     */
    public void addVerein(Verein v){
        vr.add(v);
    }

    /**
     * Șterge un club după ID.
     */
    public void deleteVerein(int id){
        vr.delete(id);
    }

    /**
     * Returnează toate cluburile.
     */
    public List<Verein> getAllVereine(){
        return vr.getAll();
    }

    /**
     * Actualizează datele unui club găsit după ID.
     */
    public void updateVerein(int id, String newName, String newStadt) {
        vr.getAll().stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .ifPresent(p -> {
                    p.setName(newName);
                    p.setStadt(newStadt);
                });
    }

    // ==========================================
    // AUFGABE 2. c) - Filtrare Cluburi după Oraș
    // ==========================================

    /**
     * Returnează o listă de cluburi dintr-un oraș anume.
     */
    public List<Verein> filterVereineByStadt(String stadt){
        return vr.getAll().stream()
                .filter(v -> v.getStadt().equalsIgnoreCase(stadt))
                .collect(Collectors.toList());
    }

    // ==========================================
    // AUFGABE 2. d) - Afișare Jucători dintr-un Club dat
    // ==========================================

    /**
     * Găsește clubul după nume și returnează lista sa de jucători.
     */
    public List<Spieler> getPlayerByVerein(String vereinName){
        return vr.getAll().stream()
                // Am corectat aici: folosim variabila vereinName în loc de string-ul fix "verein"
                .filter(v -> v.getName().equalsIgnoreCase(vereinName))
                .findFirst()
                .map(Verein::getSpieler) // Presupunem că modelul Verein are metoda getSpieler()
                .orElse(Collections.emptyList());
    }

    // ==========================================
    // AUFGABE 2. e) - Sortare Jucători Club după Valoare
    // ==========================================

    /**
     * Returnează jucătorii unui club sortați crescător sau descrescător după Marktwert.
     */
    public List<Spieler> getPlayersByVereinSorted(String verein, boolean ascending){
        // 1. Căutăm clubul
        Optional<Verein> vereinOpt = vr.getAll().stream()
                .filter(v -> v.getName().equalsIgnoreCase(verein))
                .findFirst();

        if (vereinOpt.isEmpty()){
            return Collections.emptyList();
        }

        // 2. Extragem lista de jucători
        List<Spieler> spieler = vereinOpt.get().getSpieler();

        // 3. Definim comparatorul (implicit crescător)
        Comparator<Spieler> comparator = Comparator.comparingDouble(Spieler::getMarkwert);

        // 4. Inversăm dacă se cere descrescător
        if (!ascending) {
            comparator = comparator.reversed();
        }

        // 5. Aplicăm sortarea și returnăm rezultatul
        return spieler.stream()
                .sorted(comparator)
                .toList();
    }
}