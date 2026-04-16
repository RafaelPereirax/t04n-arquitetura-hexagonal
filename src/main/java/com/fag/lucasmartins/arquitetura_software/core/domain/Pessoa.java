package com.fag.lucasmartins.arquitetura_software.core.domain;

import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

import com.fag.lucasmartins.arquitetura_software.core.domain.exceptions.DomainException;

public class Pessoa {
    private final UUID id;
    private final String nomeCompleto;
    private final String cpf;
    private final LocalDate dataNascimento;
    private final String email;
    private final String telefone;

    public Pessoa(UUID id, String nomeCompleto, String cpf, LocalDate dataNascimento, String email, String telefone) {
        this.id = id == null ? UUID.randomUUID() : id;
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.telefone = telefone;

        validar();
    }

    private void validar() {
        if (this.cpf == null || this.cpf.length() != 11) {
            throw new DomainException("CPF deve ter 11 caracteres.");
        }
        if (this.telefone == null || this.telefone.length() != 11) {
            throw new DomainException("Telefone deve ter 11 caracteres.");
        }
        if (this.email == null || !this.email.contains("@")) {
            throw new DomainException("E-mail deve ser válido (conter @).");
        }
        if (this.dataNascimento == null || Period.between(this.dataNascimento, LocalDate.now()).getYears() < 18) {
            throw new DomainException("O cliente deve ter no mínimo 18 anos.");
        }
    }

    public UUID getId() { return id; }
    public String getNomeCompleto() { return nomeCompleto; }
    public String getCpf() { return cpf; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
}