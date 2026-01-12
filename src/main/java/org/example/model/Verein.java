package org.example.model;

import java.util.List;

public class Verein {
    int id;
    String name;
    String stadt;
    List<Spieler> spieler;

    public Verein(int id, String name, String Stadt){
        this.id = id;
        this.name = name;
        this.stadt = stadt;
    }

    public Verein() {}

    public List<Spieler> getSpieler() {return spieler;}
    public String getName() {return name; };
    public int getId() { return id;  };
    public String getStadt() {return stadt;}
    public void setName(String name) {this.name = name;};
    public void setStadt(String stadt) { this.stadt = stadt; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Stadt: %s)",
                id, name, stadt);
    }

}
