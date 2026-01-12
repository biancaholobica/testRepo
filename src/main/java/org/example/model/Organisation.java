package org.example.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public class Organisation {
    @JsonProperty("Id") int id;
    @JsonProperty("Team1") String team1;
    @JsonProperty("Team2")  String team2;
    @JsonProperty("Datum") LocalDate datum;
    @JsonProperty("Spielort") String ort;
    @JsonProperty("Kapazität")  int kapazitat;

    public Organisation() {}

    public Organisation(int id, String team1, LocalDate datum, String ort, int kapazitat) {
        this.id = id;
        this.team1 = team1;
        this.datum = datum;
        this.ort = ort;
        this.kapazitat = kapazitat;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTeam1() { return team1; }
    public void setTeam1(String team1) { this.team1 = team1; }
    public String getTeam2() { return team2; }
    public void setTeam2(String team2) { this.team2 = team2; }
    public LocalDate getDatum() { return datum; }
    public void setDatum(LocalDate datum) { this.datum = datum; }
    public String getOrt() { return ort; }
    public void setOrt(String ort) { this.ort = ort; }
    public int getKapazitat() { return kapazitat; }
    public void getKapazitat(int kapazitat) {this.kapazitat = kapazitat; }
}

