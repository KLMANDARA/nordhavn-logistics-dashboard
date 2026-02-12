
package com.nordhavn.dashboard.controller;

import com.nordhavn.dashboard.service.*;
import com.nordhavn.dashboard.model.*;
import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shipments")
@CrossOrigin
public class ShipmentController {

    private final ShipmentService shipmentService;
    private final RiskEngineService riskEngineService;

    public ShipmentController(ShipmentService shipmentService,
                              RiskEngineService riskEngineService) {
        this.shipmentService = shipmentService;
        this.riskEngineService = riskEngineService;
    }

    @GetMapping
    public List<Shipment> getAllShipments() {
        return shipmentService.getAll();
    }

    @GetMapping("/{id}")
    public Shipment getShipment(@PathVariable Long id) {
        return shipmentService.getById(id);
    }

    @GetMapping("/{id}/risk")
    public RiskResult getRisk(@PathVariable Long id) {

        return riskEngineService.evaluate(
                shipmentService.getById(id)
        );
    }
}
