package com.duoc.seguridadcalidad;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patients")
public class PatientRestController {

    private static final Logger log = LoggerFactory.getLogger(PatientRestController.class);
    private final BackendService backendService;
    private final SessionJwtSupport sessionJwtSupport;

    public PatientRestController(BackendService backendService, SessionJwtSupport sessionJwtSupport) {
        this.backendService = backendService;
        this.sessionJwtSupport = sessionJwtSupport;
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAll(HttpServletRequest request) {
        String token = sessionJwtSupport.resolveToken(request);
        log.debug("GET /api/patients");
        if (token == null || token.isEmpty()) {
            log.warn("GET /api/patients sin JWT");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        List<Map<String, Object>> patients = backendService.getPatients(token);
        log.debug("GET /api/patients returning {} patients", patients.size());
        return ResponseEntity.ok(patients);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(HttpServletRequest request,
                                         @RequestBody Map<String, Object> patient) {
        String token = sessionJwtSupport.resolveToken(request);
        log.debug("POST /api/patients payload={}", patient);
        if (token == null || token.isEmpty()) {
            log.warn("POST /api/patients sin JWT");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        Map<String, Object> saved = backendService.createPatient(token, patient);
        log.debug("POST /api/patients saved={}", saved);
        return ResponseEntity.ok(saved);
    }
}
