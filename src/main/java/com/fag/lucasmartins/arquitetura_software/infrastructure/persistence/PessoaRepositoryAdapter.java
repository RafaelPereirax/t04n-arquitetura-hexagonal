package com.fag.lucasmartins.arquitetura_software.infrastructure.persistence;

import org.springframework.stereotype.Component;

import com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.h2.PessoaRepositoryPort;
import com.fag.lucasmartins.arquitetura_software.core.domain.Pessoa;

@Component
public class PessoaRepositoryAdapter implements PessoaRepositoryPort {
    @Override
    public Pessoa salvar(Pessoa pessoa) {
        // Isso vai aparecer no seu terminal quando você testar
        System.out.println(">>> LOG INFRA: Pessoa " + pessoa.getNomeCompleto() + " enviada para simulação de banco.");
        return pessoa;
    }
}