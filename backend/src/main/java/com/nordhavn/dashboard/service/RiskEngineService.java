
package com.nordhavn.dashboard.service;

import com.nordhavn.dashboard.model.*;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class RiskEngineService {

    private final MlPatternService mlService;

    public RiskEngineService(MlPatternService mlService) {
        this.mlService = mlService;
    }

    public RiskResult evaluate(Shipment shipment) {

        List<String> reasons = new ArrayList<>();
        String risk = "LOW";

        boolean missingDoc =
                shipment.getDocuments()
                        .stream()
                        .anyMatch(d -> !d.isUploaded());

        if (missingDoc) {
            risk = "HIGH";
            reasons.add("Mandatory documentation missing");
        }

        if (shipment.getRouteChanges() > 1) {
            if (!risk.equals("HIGH")) risk = "MEDIUM";
            reasons.add("Unusual number of route changes");
        }

        long corridorDelays =
                shipment.getHistory()
                        .stream()
                        .filter(ShipmentHistory::isDelayed)
                        .count();

        if (corridorDelays >= 2) {
            if (!risk.equals("HIGH")) risk = "MEDIUM";
            reasons.add("Repeated historical delays on same corridor");
        }

        double mlConfidence =
                mlService.computeDelayProbability(shipment.getHistory());

        return new RiskResult(
                shipment.getId(),
                risk,
                mlConfidence,
                reasons
        );
    }
}
