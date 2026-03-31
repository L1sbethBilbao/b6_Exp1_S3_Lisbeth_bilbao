package com.duoc.backend;

import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * Mascotas de ejemplo con fotos servidas desde el mismo origen del frontend ({@code /images/...}),
 * alineado con CSP {@code img-src 'self' data:}.
 */
@Component
@Order(2)
public class PetDataInitializer implements CommandLineRunner {

    private static final String PLACEHOLDER = "/images/pets/placeholder.svg";

    private final PetRepository petRepository;

    public PetDataInitializer(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    @Override
    public void run(String... args) {
        if (petRepository.count() > 0) {
            return;
        }
        petRepository.save(new Pet("Luna", "Perro", "Mestizo", 3, "Hembra", "Santiago", List.of(PLACEHOLDER)));
        petRepository.save(new Pet("Michi", "Gato", "Siames", 2, "Macho", "Valparaiso", List.of(PLACEHOLDER)));
        petRepository.save(new Pet("Coco", "Conejo", "Enano", 1, "Hembra", "Concepcion", List.of(PLACEHOLDER)));
    }
}
