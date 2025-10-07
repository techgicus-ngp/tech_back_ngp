package com.nagpurproperty.NagpurProperty.DTO.BookingDto;

import java.util.List;

public class ProjectBookingSummary {
    private Long projectId;
    private String projectName;
    private Long totalBookedLayouts;
    private List<ProjectViseBookingSummaryRespond> bookings;
    public ProjectBookingSummary(){}
    public ProjectBookingSummary(Long projectId, String projectName, Long totalBookedLayouts, List<ProjectViseBookingSummaryRespond> bookings) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.totalBookedLayouts = totalBookedLayouts;
        this.bookings = bookings;
    }
// getters and setters


    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public Long getTotalBookedLayouts() {
        return totalBookedLayouts;
    }

    public void setTotalBookedLayouts(Long totalBookedLayouts) {
        this.totalBookedLayouts = totalBookedLayouts;
    }

    public List<ProjectViseBookingSummaryRespond> getBookings() {
        return bookings;
    }

    public void setBookings(List<ProjectViseBookingSummaryRespond> bookings) {
        this.bookings = bookings;
    }
}
