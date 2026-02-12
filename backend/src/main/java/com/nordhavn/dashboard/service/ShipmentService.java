
package com.nordhavn.dashboard.service;

import com.nordhavn.dashboard.model.*;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class ShipmentService {

    private final List<Shipment> shipments = new ArrayList<>();

    public ShipmentService() {

        shipments.add(new Shipment(
                1L,
                "Germany",
                "France",
                "Electronics",
                "IN_TRANSIT",
                2,
                List.of(
                        new DocumentStatus("Invoice", true, true),
                        new DocumentStatus("CustomsForm", false, false)
                ),
                List.of(
                        new ShipmentHistory("DE-FR", true),
                        new ShipmentHistory("DE-FR", true),
                        new ShipmentHistory("DE-FR", false)
                )
        ));

        shipments.add(new Shipment(
                2L,
                "Italy",
                "Spain",
                "Medical",
                "IN_TRANSIT",
                0,
                List.of(
                        new DocumentStatus("Invoice", true, true),
                        new DocumentStatus("CustomsForm", true, true)
                ),
                List.of(
                        new ShipmentHistory("IT-ES", false),
                        new ShipmentHistory("IT-ES", false)
                )
        ));
    }

    public List<Shipment> getAll() {
        return shipments;
    }

    public Shipment getById(Long id) {
        return shipments.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
