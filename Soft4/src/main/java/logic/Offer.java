package logic;

public record Offer(
        String provider,
        String fromCity,
        String toCity,
        int durationMin,
        double price,
        int scenic
) { }