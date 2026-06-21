package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.Dto.PatientDto;
import com.example.demo.Entity.*;
import com.example.demo.Repository.AppointmentRepository;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    public Appointment createAppointment(
            Appointment appointment) {

        PatientDto patient =
                restTemplate.getForObject(
                        "http://localhost:8081/patients/"
                                + appointment.getPatientId(),
                        PatientDto.class);

        if (patient == null) {
            throw new RuntimeException("Patient Not Found");
        }

        return repository.save(appointment);
    }

    public Appointment getAppointment(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Appointment Not Found"));
    }
}
