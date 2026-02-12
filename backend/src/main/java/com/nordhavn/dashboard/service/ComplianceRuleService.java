
package com.nordhavn.dashboard.service;

import com.nordhavn.dashboard.model.*;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class ComplianceRuleService {

    public List<ComplianceRule> getRules() {

        return List.of(
            new ComplianceRule(
                "Missing Documents",
                "Mandatory shipment documents not uploaded",
                "HIGH"
            ),
            new ComplianceRule(
                "Route Deviations",
                "Multiple route changes detected",
                "MEDIUM"
            ),
            new ComplianceRule(
                "Historical Corridor Delays",
                "Repeated delays in same trade corridor",
                "MEDIUM"
            )
        );
    }
}
