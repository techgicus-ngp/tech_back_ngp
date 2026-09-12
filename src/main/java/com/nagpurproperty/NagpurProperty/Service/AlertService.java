package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.Entity.Lead;
import com.nagpurproperty.NagpurProperty.Entity.LeadLog;
import com.nagpurproperty.NagpurProperty.Repository.LeadLogRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AlertService {
    @Autowired
    private LeadLogRespository leadLogRespository;

    public List<String> getTodayAlerts() {
        LocalDate today = LocalDate.now();
        List<LeadLog> logs = leadLogRespository.findByLogDate(today);

        List<String> alerts = new ArrayList<>();
        for (LeadLog log : logs) {
            Lead lead = log.getLead();
            String message = String.format("⚠️ Alert: Lead '%s' has status '%s' on %s. Remark: %s",
                    lead.getName(), log.getStatus(), log.getLogDate(), log.getRemark());
            alerts.add(message);
        }
        return alerts;
    }
}
