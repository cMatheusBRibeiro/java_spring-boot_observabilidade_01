package br.dev.matheusbraga.observabilidade.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/simulator")
public interface SimulatorController {

    @GetMapping("/slow")
    ResponseEntity<String> slow();

    @GetMapping("/unstabble")
    ResponseEntity<String> unstabble();

    @GetMapping("/consume-memory")
    ResponseEntity<String> consumeMemory();

}
