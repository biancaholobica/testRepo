package org.example.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Spieler {
    @JsonProperty("id") int id;
    @JsonProperty("name") String name;
    @JsonProperty("alter") int alter;
    @JsonProperty("position") int position;
    @JsonProperty("markwert") double markwert;

    public Spieler() {}

    public Spieler(int id, String name, int alter, int position, double markwert){
        this.id = id;
        this.name = name;
        this.alter = alter;
        this.position = position;
        this.markwert = markwert;
    }

    public int getId() {return id;}
    public String getName() {return name;}
    public  int getAlter() {return alter;}
    public int getPosition() {return position;}
    public double getMarkwert() {return markwert;}

    public void setName(String name) {this.name = name;}
    public void setAlter(int alter) {this.alter = alter;}
    public void setPosition(int position) {this.position = position;}
    public void setMarkwert(double markwert) {this.markwert = markwert;}

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Alter: %d | Position: %d | Marktwert: %.2f",
                id, name, alter, position, markwert);
    }
}
