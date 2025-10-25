package methods;

import logic.Offer;
import logic.Request;

public interface Strategy {
    double score(Offer offer, Request req);
}