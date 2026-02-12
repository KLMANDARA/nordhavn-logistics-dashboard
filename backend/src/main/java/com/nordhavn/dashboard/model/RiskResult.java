
package com.nordhavn.dashboard.model;

import lombok.*;
import java.util.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RiskResult {

    private Long shipmentId;
    private String riskLevel;
    private double mlConfidence;
    private List<String> reasons;
}
