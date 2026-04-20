package com.example.app.domain;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Data;

@Data
public class SleepRecord {
    private Integer id;
    private LocalDate sleepDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String sleepType;
    private Integer feelingScore;
    private String memo;

  
    public double getStartPercent(int slot, LocalDate date) {
        if (startTime == null || !isTimeInSlot(slot, date)) return 0.0;
        int slotStartMin = slot * 30;
        int rS = startTime.getHour() * 60 + startTime.getMinute();
        
        if (date.equals(sleepDate) && rS >= slotStartMin && rS < slotStartMin + 30) {
            return ((double)(rS - slotStartMin) / 30.0) * 100.0;
        }
        return 0.0;
    }

    public double getWidthPercent(int slot, LocalDate date) {
        if (startTime == null || endTime == null || !isTimeInSlot(slot, date)) return 0.0;
        int sMin = slot * 30;
        int eMin = sMin + 30;
        int rS = startTime.getHour() * 60 + startTime.getMinute();
        int rE = endTime.getHour() * 60 + endTime.getMinute();

        double start, end;
        if (rS < rE) {
           
            start = Math.max((double)sMin, (double)rS);
            end = Math.min((double)eMin, (double)rE);
        } else {
            
            if (date.equals(sleepDate)) {
                
                start = Math.max((double)sMin, (double)rS);
                end = Math.min((double)eMin, 1440.0);
            } else {
               
                start = Math.max((double)sMin, 0.0);
                end = Math.min((double)eMin, (double)rE);
            }
        }
        return Math.max(0.0, (end - start) / 30.0 * 100.0);
    }

 
    public boolean isTimeInSlot(int slot, LocalDate date) {
        if (startTime == null || endTime == null || date == null) return false;
        int s = slot * 30;
        int e = s + 30;
        int rS = startTime.getHour() * 60 + startTime.getMinute();
        int rE = endTime.getHour() * 60 + endTime.getMinute();

        if (rS < rE) {
            return date.equals(sleepDate) && Math.max(s, rS) < Math.min(e, rE);
        } else {
            
            if (date.equals(sleepDate)) {
                return Math.max(s, rS) < Math.min(e, 1440);
            } else if (date.equals(sleepDate.plusDays(1))) {
                return Math.max(s, 0) < Math.min(e, rE);
            }
        }
        return false;
    }
}