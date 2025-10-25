package logic;

import methods.Strategy;

public class Planner {
    private Strategy strategy;

    public Planner(Strategy strategy) {
        if (strategy == null) throw new IllegalArgumentException("strategy null");
        this.strategy = strategy;
    }

    public void setStrategy(Strategy strategy) {
        if (strategy == null) throw new IllegalArgumentException("strategy null");
        this.strategy = strategy;
    }

    public Offer plan(Request req, Iterable<Offer> offers) {
        String from = req.fromCity();
        String to   = req.toCity();

        Offer best = null;
        double bestScore = Double.MAX_VALUE;

        for (Offer o : offers) {
            if (!from.equals(o.fromCity())) continue;
            if (!to.equals(o.toCity()))     continue;

            double s = strategy.score(o, req);
            if (s < bestScore) {
                bestScore = s;
                best = o;
            }
        }

        if (best == null) {
            throw new IllegalStateException("no offers for " + from + " -> " + to);
        }
        return best;
    }
}