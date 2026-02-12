
package com.nordhavn.dashboard.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentHistory {

    private String corridor;
    private boolean delayed;
}
