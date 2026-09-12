package com.nagpurproperty.NagpurProperty.DTO.LayoutDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.LayoutStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.PlotFacing;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.PlotType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class LayoutRequestDto {

    private Long id;
    private Double plotNo;
    private String size;
    private String plotAreaSqMt;
    private PlotType plotType;
    @Enumerated(EnumType.STRING)
    private PlotFacing plotFacing;
    private LayoutStatus layoutStatus = LayoutStatus.AVAILABLE;
    private Long projectId;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getPlotNo() {
        return plotNo;
    }

    public void setPlotNo(Double plotNo) {
        this.plotNo = plotNo;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getPlotAreaSqMt() {
        return plotAreaSqMt;
    }

    public void setPlotAreaSqMt(String plotAreaSqMt) {
        this.plotAreaSqMt = plotAreaSqMt;
    }

    public LayoutStatus getLayoutStatus() {
        return layoutStatus;
    }

    public void setLayoutStatus(LayoutStatus layoutStatus) {
        this.layoutStatus = layoutStatus;
    }

    public PlotType getPlotType() {
        return plotType;
    }

    public void setPlotType(PlotType plotType) {
        this.plotType = plotType;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public PlotFacing getPlotFacing() {
        return plotFacing;
    }

    public void setPlotFacing(PlotFacing plotFacing) {
        this.plotFacing = plotFacing;
    }
}
