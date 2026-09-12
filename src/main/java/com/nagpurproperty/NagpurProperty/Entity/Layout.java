package com.nagpurproperty.NagpurProperty.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LayoutStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.PlotFacing;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.PlotType;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Layout {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double plotNo;
    private String size;
    private String plotAreaSqMt;
    @Enumerated(EnumType.STRING)
    private PlotType plotType;
    @Enumerated(EnumType.STRING)
    private PlotFacing plotFacing;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LayoutStatus layoutStatus = LayoutStatus.AVAILABLE;

    @ManyToOne
    @JoinColumn(name = "project_id")
    @JsonBackReference
    private Project project;


    @OneToMany(mappedBy = "layout", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Quotation> quotations = new ArrayList<>();


    @OneToMany(mappedBy = "layout", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Booking> bookings = new ArrayList<>();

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

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public PlotType getPlotType() {
        return plotType;
    }

    public void setPlotType(PlotType plotType) {
        this.plotType = plotType;
    }

    public List<Quotation> getQuotations() {
        return quotations;
    }

    public void setQuotations(List<Quotation> quotations) {
        this.quotations = quotations;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public PlotFacing getPlotFacing() {
        return plotFacing;
    }

    public void setPlotFacing(PlotFacing plotFacing) {
        this.plotFacing = plotFacing;
    }
}
