package com.duoc.backend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * Crea pacientes de demo si la tabla está vacía, para que GET /patients/{id} tenga datos tras levantar Docker.
 */
@Component
@Order(2)
public class PatientDataInitializer implements CommandLineRunner {

    private final PatientRepository patientRepository;

    public PatientDataInitializer(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public void run(String... args) {
        if (patientRepository.count() > 0) {
            return;
        }
        patientRepository.save(new Patient("Luna", "dog", "Mestizo", 4, "María González"));
        patientRepository.save(new Patient("Mittens", "cat", "Siamés", 2, "Pedro Soto"));
    }
}
