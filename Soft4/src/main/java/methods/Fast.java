package methods;

import logic.Offer;
import logic.Request;

public class Fast implements Strategy {
    @Override
    public double score(Offer offer, Request req) {
        return offer.durationMin();
    }
}