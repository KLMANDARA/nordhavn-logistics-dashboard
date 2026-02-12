
package com.nordhavn.dashboard.service;

import com.nordhavn.dashboard.model.*;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class MlPatternService {

    public double computeDelayProbability(List<ShipmentHistory> history) {

        long delayed =
                history.stream()
                       .filter(ShipmentHistory::isDelayed)
                       .count();

        if(history.isEmpty()) return 0.05;

        return (double) delayed / history.size();
    }
}
