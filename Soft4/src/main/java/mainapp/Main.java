package mainapp;

import logic.*;
import methods.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        OffersData data = new OffersData();
        List<Offer> offers = data.all();

        Request req = new Request("Almaty", "Astana", 2);

        Planner planner = new Planner(new Fast());
        Offer fast = planner.plan(req, offers);
        System.out.println("Fastest: " + fast);

        planner.setStrategy(new Cheap());
        Offer cheap = planner.plan(req, offers);
        System.out.println("Cheapest: " + cheap);

        planner.setStrategy(new Scenic(0.5, 0.5, 2.0));
        Offer scenic = planner.plan(req, offers);
        System.out.println("Most scenic: " + scenic);
    }
}