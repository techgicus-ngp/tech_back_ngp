package com.nagpurproperty.NagpurProperty.DTO.WorkerDto;

import java.util.List;

public class SiteReportDTO {

    private String siteName;
    private List<WorkerSummaryDTO> workers;

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public List<WorkerSummaryDTO> getWorkers() {
        return workers;
    }

    public void setWorkers(List<WorkerSummaryDTO> workers) {
        this.workers = workers;
    }
}