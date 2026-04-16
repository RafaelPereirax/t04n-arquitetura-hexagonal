package com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.h2;

import com.fag.lucasmartins.arquitetura_software.core.domain.Pessoa;

public interface PessoaRepositoryPort {
    Pessoa salvar(Pessoa pessoa);
}