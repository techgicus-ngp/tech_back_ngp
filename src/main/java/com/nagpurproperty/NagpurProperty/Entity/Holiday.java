package com.nagpurproperty.NagpurProperty.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


import java.time.LocalDate;


@Entity
public class Holiday {

       @Id
       @GeneratedValue(strategy = GenerationType.IDENTITY)
       private Long holidayId;

       private LocalDate date;

       private String description;
       public Holiday(){}
       public Holiday(Long holidayId, LocalDate date, String description) {
              this.holidayId = holidayId;
              this.date = date;
              this.description = description;
       }

       public Long getHolidayId() {
              return holidayId;
       }

       public void setHolidayId(Long holidayId) {
              this.holidayId = holidayId;
       }

       public LocalDate getDate() {
              return date;
       }

       public void setDate(LocalDate date) {
              this.date = date;
       }

       public String getDescription() {
              return description;
       }

       public void setDescription(String description) {
              this.description = description;
       }
}