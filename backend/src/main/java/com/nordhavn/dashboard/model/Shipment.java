
package com.nordhavn.dashboard.model;

import lombok.*;
import java.util.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Shipment {

    private Long id;
    private String originCountry;
    private String destinationCountry;
    private String shipmentType;
    private String status;
    private int routeChanges;

    private List<DocumentStatus> documents;
    private List<ShipmentHistory> history;
}
