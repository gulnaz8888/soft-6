package methods;

import logic.Offer;
import logic.Request;

public class Cheap implements Strategy {
    @Override
    public double score(Offer offer, Request req) {
        return offer.price();
    }
}