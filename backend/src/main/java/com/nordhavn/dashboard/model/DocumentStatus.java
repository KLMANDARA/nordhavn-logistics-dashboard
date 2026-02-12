
package com.nordhavn.dashboard.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DocumentStatus {

    private String documentType;
    private boolean uploaded;
    private boolean verified;
}
