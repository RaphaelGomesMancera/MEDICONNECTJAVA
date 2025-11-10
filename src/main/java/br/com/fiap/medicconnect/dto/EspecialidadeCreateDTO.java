package br.com.fiap.medicconnect.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EspecialidadeCreateDTO {
    @NotBlank
    @Size(min=2, max=80)
    public String nome;
}
