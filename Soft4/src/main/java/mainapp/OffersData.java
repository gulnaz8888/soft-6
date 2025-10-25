package mainapp;

import logic.Offer;

import java.util.Arrays;
import java.util.List;

public class OffersData {
    public List<Offer> all() {
        return Arrays.asList(
                new Offer("AirKZ",   "Almaty", "Astana", 75, 32000, 3),
                new Offer("AstraBus","Almaty", "Astana", 780,  9000, 6),
                new Offer("RailEX",  "Almaty", "Astana", 720, 15000, 5),
                new Offer("JetX",    "Almaty", "Astana", 90,  28000, 4),
                new Offer("EcoBus",  "Almaty", "Astana", 830,  8000, 7)
        );
    }
}