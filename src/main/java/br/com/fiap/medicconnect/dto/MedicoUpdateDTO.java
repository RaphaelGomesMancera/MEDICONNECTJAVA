package br.com.fiap.medicconnect.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class MedicoUpdateDTO {
    @NotBlank @Size(min=3, max=120)
    public String nome;
    @NotBlank @Size(min=3, max=20)
    public String crm;
    @NotNull
    public Long especialidadeId;
}
