package com.fag.lucasmartins.arquitetura_software.infrastructure.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PessoaServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.Pessoa;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    private final PessoaServicePort servicePort;

    public PessoaController(PessoaServicePort servicePort) {
        this.servicePort = servicePort;
    }

    @PostMapping
    public Pessoa criar(@RequestBody Pessoa pessoa) {
        return servicePort.criarPessoa(pessoa);
    }
}