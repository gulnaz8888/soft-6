package logic;

public record Request(String fromCity, String toCity, int travelers) {
    public Request {
        if (fromCity == null || fromCity.isBlank()) throw new IllegalArgumentException("from empty");
        if (toCity == null || toCity.isBlank()) throw new IllegalArgumentException("to empty");
        if (travelers <= 0) throw new IllegalArgumentException("travelers <= 0");
    }
}