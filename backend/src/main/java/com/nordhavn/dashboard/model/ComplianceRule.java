
package com.nordhavn.dashboard.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ComplianceRule {

    private String ruleName;
    private String description;
    private String severity;
}
