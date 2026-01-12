package org.example;

import org.example.controller.Controller;
import org.example.model.Organisation;
import org.example.model.Spieler;
import org.example.model.Verein;
import org.example.repository.OrganisationRepository;
import org.example.repository.SpielerRepository;
import org.example.repository.VereinRepository;
import org.example.service.OrganisationService;
import org.example.service.VereinService;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        // Inițializare Repositories
        OrganisationRepository repo = new OrganisationRepository();
        SpielerRepository sr = new SpielerRepository();
        VereinRepository vr = new VereinRepository();

        // Încărcare date din JSON
        try {
            repo.loadFromJson("organisation.json", Organisation[].class);
            sr.loadFromJson("spieler.json", Spieler[].class);
            vr.loadFromJson("verein.json", Verein[].class);
        } catch (Exception e) {
            System.out.println("Sistem: S-a pornit cu liste noi (fisierele JSON nu au fost gasite).");
        }

        // Inițializare Services și Controller
        OrganisationService os = new OrganisationService(repo);
        VereinService vs = new VereinService(sr, vr);
        Controller controller = new Controller(os, vs);

        Scanner sc = new Scanner(System.in);
        String opt = "";

        while (!opt.equals("0")) {
            System.out.println("\n========= MENU EURO 2024 (MAVEN) =========");
            System.out.println("1. Meciuri capacitate    | 2. Meciuri Munchen (> 30.06)");
            System.out.println("3. Export Statistici     | 4. Adaugare Jucator");
            System.out.println("5. Eliminare Jucator     | 6. Update Jucator");
            System.out.println("7. Afisare Toti          | 12. Jucatori dintr-un club");
            System.out.println("13. Sortare club         | 14. Filtrare cluburi/oras");
            System.out.println("15. Media Marktwert      | 16. Count jucatori tineri (18-21)");
            System.out.println("0. Iesire");
            System.out.print("Alegeti optiunea: ");
            opt = sc.nextLine();

            try {
                switch (opt) {
                    case "1" -> {
                        System.out.print("Capacitate minima: ");
                        controller.showSpieleWithCapacityValue(Integer.parseInt(sc.nextLine()));
                    }
                    case "2" -> controller.showGamesByDateAndCity();
                    case "3" -> controller.exportCityStatistics();
                    case "4" -> {
                        System.out.print("ID: "); int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Nume: "); String name = sc.nextLine();
                        System.out.print("Varsta: "); int age = Integer.parseInt(sc.nextLine());
                        System.out.print("Pozitie: "); int pos = Integer.parseInt(sc.nextLine());
                        System.out.print("Valoare: "); double val = Double.parseDouble(sc.nextLine());
                        controller.addSpieler(new Spieler(id, name, age, pos, val));
                    }
                    case "5" -> {
                        System.out.print("ID jucator de sters: ");
                        controller.removeSpieler(Integer.parseInt(sc.nextLine()));
                    }
                    case "6" -> {
                        System.out.print("ID jucator: "); int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Nume nou: "); String n = sc.nextLine();
                        System.out.print("Varsta noua: "); int a = Integer.parseInt(sc.nextLine());
                        System.out.print("Pozitie noua: "); int p = Integer.parseInt(sc.nextLine());
                        System.out.print("Valoare noua: "); double v = Double.parseDouble(sc.nextLine());
                        controller.updateSpieler(id, n, a, p, v);
                    }
                    case "7" -> controller.showAllPlayers();
                    case "12" -> {
                        System.out.print("Numele clubului: ");
                        controller.showPlayersByVerein(sc.nextLine());
                    }
                    case "13" -> {
                        System.out.print("Nume club: "); String name = sc.nextLine();
                        System.out.print("1-Crescator, 2-Descrescator: ");
                        controller.showPlayersByVereinSorted(name, sc.nextLine().equals("1"));
                    }
                    case "14" -> {
                        System.out.print("Oras: ");
                        controller.filterVereineByStadt(sc.nextLine());
                    }
                    case "15" -> controller.showAverageMarktwert();
                    case "16" -> controller.showYoungPlayersCount();
                    case "0" -> System.out.println("La revedere!");
                    default -> System.out.println("Optiune invalida.");
                }
            } catch (Exception e) {
                System.out.println("Eroare: Date invalide.");
            }
        }
    }
}