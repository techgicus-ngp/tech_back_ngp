package com.nagpurproperty.NagpurProperty.Entity.enumeration;

public enum TaskStatus {
    PENDING,   // task is assigned but not started yet
    IN_PROGRESS, // task is actively being worked on
    COMPLETED,// tasked is completed
    REASSIGNED, // task is assign previously someone but reassign to new one
    CANCELLED , // task was cancelled

    ASSIGNED,
    ACCEPTED,

    SUBMITTED,
    REVISION_REQUIRED,

}