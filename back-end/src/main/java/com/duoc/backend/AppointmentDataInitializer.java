package com.duoc.backend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.stream.StreamSupport;

/**
 * Crea una cita de demo si hay pacientes y la tabla de citas está vacía (GET /appointments/{id} con id 1).
 */
@Component
@Order(3)
public class AppointmentDataInitializer implements CommandLineRunner {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;

    public AppointmentDataInitializer(
            AppointmentRepository appointmentRepository,
            PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
    }

    @Override
    public void run(String... args) {
        if (appointmentRepository.count() > 0) {
            return;
        }
        Integer patientId = StreamSupport.stream(patientRepository.findAll().spliterator(), false)
                .findFirst()
                .map(Patient::getId)
                .orElse(null);
        if (patientId == null) {
            return;
        }
        Appointment a = new Appointment();
        a.setPatientId(patientId);
        a.setDate(LocalDate.of(2026, 5, 10));
        a.setTime(LocalTime.of(10, 0));
        a.setReason("Control general");
        a.setVeterinarian("Dr. Demo");
        appointmentRepository.save(a);
    }
}
