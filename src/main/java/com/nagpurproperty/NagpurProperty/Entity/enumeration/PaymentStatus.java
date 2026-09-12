package com.nagpurproperty.NagpurProperty.Entity.enumeration;


public enum PaymentStatus {
    PENDING, // nothing paid yet
    PARTIALLY_PAID,  // mid-month advance paid, month still open
    PAID, // full month salary paid, month closed
  //  OVERPAID        // edge case safety
}
