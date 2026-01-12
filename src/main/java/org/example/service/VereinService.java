package org.example.service;

import org.example.model.Spieler;
import org.example.repository.SpielerRepository;

import java.util.Comparator;
import java.util.List;

public class VereinService {
    private final SpielerRepository sr;
    public VereinService(SpielerRepository sr){
        this.sr = sr;
    }

    public void addSpieler(Spieler s){
        sr.add(s);
    }

    public void removeSpieler(int id){
        sr.delete(id);
    }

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

    public List<Spieler> getAllPlayers(){
        return sr.getAll();
    }



    //Găsește toți jucătorii care au vârsta cuprinsă între 18 și 21 de ani
    public Long getAllPlayersBetween18And21(){
        return sr.getAll().stream()
                .filter(s -> s.getAlter() <= 21 && s.getAlter() >= 18)
                .count();
    }

    public List<String> getPlayersInPosition1(){
        return sr.getAll().stream()
                .filter(p -> p.getPosition() == 1)
                .map(Spieler::getName)
                .toList();
    }

    public boolean playerWithValueBiggerThan(){
        return sr.getAll().stream()
                .anyMatch(p -> p.getMarkwert() >= 10000000);

    }

    private List<Spieler> getMostExpensivePlayers(){
        return sr.getAll().stream()
                .filter(p -> p.getAlter() < 25)
                .sorted(Comparator.comparing(Spieler::getMarkwert).reversed())
                .limit(3)
                .toList();
    }

    public double getAverageMarktwert(){
        return sr.getAll().stream()
                .mapToDouble(Spieler::getMarkwert)
                .average()
                .orElse(0.0);
    }

    public double getAverageMaktwert(){
        return sr.getAll().stream()
                .mapToDouble(Spieler::getMarkwert)
                .average()
                .orElse(0.0);
    }
}
