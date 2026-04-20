package com.example.app.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.app.domain.SleepRecord;
import com.example.app.mapper.SleepMapper;

@Controller
public class SleepController {

  
    @Autowired
    private SleepMapper sleepMapper;

    @GetMapping("/sleep")
    public String index(
            @RequestParam(name = "date", required = false) String date,
            @RequestParam(name = "mode", defaultValue = "week") String mode, 
            Model model) {
        
        LocalDate selectedDate = (date == null) ? LocalDate.now() : LocalDate.parse(date);
        List<LocalDate> dateRange = new ArrayList<>();
       

        int days = mode.equals("month") ? selectedDate.lengthOfMonth() : 7;
        LocalDate startDate = mode.equals("month") ? selectedDate.withDayOfMonth(1) : selectedDate;

        for (int i = 0; i < days; i++) {
            dateRange.add(startDate.plusDays(i));
        }

        model.addAttribute("selectedDate", selectedDate);
        model.addAttribute("mode", mode);
        model.addAttribute("dateRange", dateRange);
        model.addAttribute("allRecords", sleepMapper.findAll());
        
        model.addAttribute("prevDate", mode.equals("month") ? selectedDate.minusMonths(1) : selectedDate.minusWeeks(1));
        model.addAttribute("nextDate", mode.equals("month") ? selectedDate.plusMonths(1) : selectedDate.plusWeeks(1));

        return "sleep";
    }

    @PostMapping("/save")
    public String save(SleepRecord record, @RequestParam String mode) {
        sleepMapper.save(record);
        return "redirect:/sleep?date=" + record.getSleepDate() + "&mode=" + mode;
    }

    
    @PostMapping("/delete")
    public String delete(@RequestParam Integer id, @RequestParam String date, @RequestParam String mode) {
        sleepMapper.delete(id);
       
        return "redirect:/sleep?date=" + date + "&mode=" + mode;
    }
}