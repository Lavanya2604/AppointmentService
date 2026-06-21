package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Entity.Appointment;
import com.example.demo.Service.AppointmentService;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @PostMapping
    public Appointment createAppointment(
            @RequestBody Appointment appointment) {

        return service.createAppointment(appointment);
    }

    @GetMapping("/{id}")
    public Appointment getAppointment(
            @PathVariable Long id) {

        return service.getAppointment(id);
    }
}
