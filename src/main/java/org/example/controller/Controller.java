package org.example.controller;

import org.example.model.Organisation;
import org.example.model.Spieler;
import org.example.model.Verein;
import org.example.service.OrganisationService;
import org.example.service.VereinService;

import java.io.IOException;
import java.util.List;

public class Controller {
    private final OrganisationService os;
    private final VereinService vs;

    public Controller(OrganisationService os, VereinService vs) {
        this.os = os;
        this.vs = vs;
    }

    // --- AUFGABE 1 ---
    public void showSpieleWithCapacityValue(int capacity) {
        List<Organisation> filteredGames = os.getSpieleWithCapacityValue(capacity);
        if (filteredGames.isEmpty()) System.out.println("Niciun rezultat.");
        else filteredGames.forEach(g -> System.out.println(g.getTeam1() + " vs " + g.getTeam2() + " (" + g.getKapazitat() + ")"));
    }

    public void showGamesByDateAndCity() {
        List<Organisation> games = os.getGamesByDateAndCity();
        if (games.isEmpty()) System.out.println("Niciun meci gasit in Munchen dupa 30.06.");
        else games.forEach(g -> System.out.println(g.getDatum() + ": " + g.getTeam1() + " vs " + g.getTeam2()));
    }

    public void exportCityStatistics() {
        try {
            os.exportStatsIntoFile("spielanzahl.txt");
            System.out.println("Export reusit in spielanzahl.txt");
        } catch (IOException e) {
            System.err.println("Eroare la scriere: " + e.getMessage());
        }
    }

    // --- AUFGABE 2 ---
    public void addSpieler(Spieler s) { vs.addSpieler(s); }
    public void removeSpieler(int id) { vs.removeSpieler(id); }
    public void updateSpieler(int id, String n, int a, int p, double v) { vs.updateSpieler(id, n, a, p, v); }
    public void showAllPlayers() { vs.getAllPlayers().forEach(System.out::println); }

    public void showPlayersByVerein(String vereinName) {
        List<Spieler> spieler = vs.getPlayerByVerein(vereinName);
        if (spieler.isEmpty()) System.out.println("Nu s-au gasit jucatori pentru " + vereinName);
        else spieler.forEach(s -> System.out.println("- " + s.getName() + " (" + s.getMarkwert() + " EUR)"));
    }

    public void showPlayersByVereinSorted(String vereinName, boolean ascending) {
        List<Spieler> sorted = vs.getPlayersByVereinSorted(vereinName, ascending);
        if (sorted.isEmpty()) System.out.println("Club negasit.");
        else sorted.forEach(s -> System.out.println(s.getMarkwert() + " EUR : " + s.getName()));
    }

    public void filterVereineByStadt(String stadt) {
        List<Verein> filtered = vs.filterVereineByStadt(stadt);
        if (filtered.isEmpty()) System.out.println("Nu s-au gasit cluburi in " + stadt);
        else filtered.forEach(v -> System.out.println(v.getName()));
    }

    public void showAverageMarktwert() { System.out.println("Media: " + vs.getAverageMarktwert()); }
    public void showYoungPlayersCount() { System.out.println("Tineri (18-21): " + vs.getAllPlayersBetween18And21()); }
}