package com.fag.lucasmartins.arquitetura_software.application.ports.in.service;

import com.fag.lucasmartins.arquitetura_software.core.domain.Pessoa;

public interface PessoaServicePort {
    Pessoa criarPessoa(Pessoa pessoa);
}

