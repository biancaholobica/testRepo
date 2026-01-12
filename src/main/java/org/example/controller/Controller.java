package org.example.controller;

import org.example.model.Organisation;
import org.example.model.Spieler;
import org.example.service.OrganisationService;
import org.example.service.VereinService;

import java.io.IOException;
import java.util.List;

public class Controller {
    private final OrganisationService os;
    private final VereinService vs;
    public Controller(OrganisationService os, VereinService vs){
        this.os= os;
        this.vs = vs;
    }

    public void showSpieleWithCapaictyValue(int capacity){
        List<Organisation> filteredGames = os.getSpieleWithCapacityValue(capacity);
        filteredGames.forEach(game ->{
            System.out.println(game.getTeam1() + " vs " + game.getTeam2() +
                        " Datum: " + game.getDatum() +
                        " Spielort: " + game.getOrt()
                    );
        });

    }

    public void showGamesByDateAndCity(){
        List<Organisation> games = os.getGamesByDateAndCity();
        games.forEach(game -> {
            System.out.println(game.getDatum() + ": " + game.getTeam1() + " vs " + game.getTeam2());
        });
    }

    public void exportCityStatistics() {
        try {
            os.exportStatsIntoFile("spielanzahl.txt");
            System.out.println("Statistica a fost salvată în spielanzahl.txt conform cerințelor.");
        } catch (IOException e) {
            System.err.println("Eroare la scrierea fișierului: " + e.getMessage());
        }
    }

    public void addSpieler(Spieler s){
        vs.addSpieler(s);
    }

    public void removeSpieler(int id){
        vs.removeSpieler(id);
    }

    public void updateSpieler(int id, String name, int alter, int position, double markwert){
        vs.updateSpieler(id, name, alter, position, markwert);
    }

    public void showAllPlayers(){
        List<Spieler> spielern = vs.getAllPlayers();
        if (spielern.isEmpty()) {
            System.out.println("Lista de jucători este goală.");
        } else {
            spielern.forEach(System.out::println);
        }
    }

}
