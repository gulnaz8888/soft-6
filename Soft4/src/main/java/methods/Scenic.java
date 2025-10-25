package methods;

import logic.Offer;
import logic.Request;

public class Scenic implements Strategy {
    private final double a, b, c;

    public Scenic(double a, double b, double c) {
        if (a < 0 || b < 0 || c <= 0) throw new IllegalArgumentException("bad weights");
        this.a = a; this.b = b; this.c = c;
    }

    @Override
    public double score(Offer offer, Request req) {
        return a * offer.durationMin() + b * offer.price() - c * offer.scenic();
    }
}