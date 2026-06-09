package br.dev.matheusbraga.observabilidade.controller.impl;

import br.dev.matheusbraga.observabilidade.controller.SimulatorController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class SimulatorControllerImpl implements SimulatorController {

    @Override
    public ResponseEntity<String> slow() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return ResponseEntity.ok("Simulated slow processing (2 seconds)");
    }

    @Override
    public ResponseEntity<String> unstabble() {
        double r = Math.random();

        if (r < 0.3) {
            throw new RuntimeException("Simulated internal error");
        }

        if (r < 0.5) {
            return ResponseEntity.badRequest().body("Simulated invalid request");
        }

        return ResponseEntity.ok("Success");
    }

    @Override
    public ResponseEntity<String> consumeMemory() {
        try {
            List<byte[]> list = new ArrayList<>();

            for (int i = 0; i < 1000; i++) {
                list.add(new byte[1_000]);
            }

            list.clear();
            System.gc();

            return ResponseEntity.ok("Simulated memory allocation and release");
        } catch (OutOfMemoryError e) {
            return ResponseEntity.status(500).body("Simulated OutOfMemoryError");
        }
    }

}
