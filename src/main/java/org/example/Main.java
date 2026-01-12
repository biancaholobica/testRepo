package org.example;

import org.example.controller.Controller;
import org.example.model.Organisation;
import org.example.model.Spieler;
import org.example.repository.OrganisationRepository;
import org.example.repository.SpielerRepository;
import org.example.service.OrganisationService;
import org.example.service.VereinService;

import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException {
        OrganisationRepository repo = new OrganisationRepository();
        SpielerRepository sr = new SpielerRepository();
        repo.loadFromJson("organisation.json", Organisation[].class);
        OrganisationService service = new OrganisationService(repo);
        VereinService vs = new VereinService(sr);
        Controller controller = new Controller(service, vs);

        Scanner sc = new Scanner(System.in);
        String opt = "";

        while(!opt.equals("0")){
            System.out.println("\n---Informationen uber Spieler---");
            System.out.println("1. Show the games with a capacity >= than an inserted value.");
            System.out.println("2. Show the games in the city Munchen after the date 2024-06-30");
            System.out.println("3. Number of Games per City");
            System.out.println("Spieler: 4. Add    5. Remove   6. Update   7. Show all players");
            System.out.println("Choose an option: ");
            opt = sc.nextLine();

            switch(opt) {
                case "1" -> {
                    System.out.println("Enter minimum capacity: ");
                    int capacity = Integer.parseInt(sc.nextLine());
                    controller.showSpieleWithCapaictyValue(capacity);
                }

                case "2" -> {
                    controller.showGamesByDateAndCity();
                }

                case "3" -> {
                    controller.exportCityStatistics();
                }
                case "4" -> {
                    System.out.println("Id: "); int id = Integer.parseInt(sc.nextLine());
                    System.out.println("Name: "); String name = sc.nextLine();
                    System.out.println("Age: "); int age = Integer.parseInt(sc.nextLine());
                    System.out.println("Position: "); int position = Integer.parseInt(sc.nextLine());
                    System.out.println("Value: ");  double value = Double.parseDouble(sc.nextLine());
                    controller.addSpieler(new Spieler(id, name, age, position, value));
                }

                case "5" -> {
                    System.out.println("Id: "); int id = Integer.parseInt(sc.nextLine());
                    controller.removeSpieler(id);
                }

                case "7" -> {
                    controller.showAllPlayers();
                }
            }

        }
    }
}



//VARIANTA .tsv
//OrganisationRepository repo = new OrganisationRepository();
//repo.loadFromTsv("spielorte.tsv");

//VARIANTA .xml
//OrganisationRepository repo = new OrganisationRepository();
//// Jackson va mapa automat elementele <log> în obiecte Organisation [cite: 191]
//repo.loadFromXml("spielorte.xml", Organisation[].class);
