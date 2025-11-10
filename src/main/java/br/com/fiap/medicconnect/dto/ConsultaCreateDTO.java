package br.com.fiap.medicconnect.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class ConsultaCreateDTO {
    @NotNull public Long medicoId;
    @NotBlank public String paciente;
    @NotNull @FutureOrPresent public LocalDate data;
}
