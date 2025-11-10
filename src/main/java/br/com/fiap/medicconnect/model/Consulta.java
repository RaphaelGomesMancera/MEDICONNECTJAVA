package br.com.fiap.medicconnect.model;

import java.time.LocalDate;

public class Consulta {
    private Long id;
    private Long medicoId;
    private String paciente;
    private LocalDate data;

    public Consulta(){}
    public Consulta(Long id, Long medicoId, String paciente, LocalDate data){
        this.id=id; this.medicoId=medicoId; this.paciente=paciente; this.data=data;
    }

    public Long getId(){ return id; }
    public void setId(Long id){ this.id=id; }
    public Long getMedicoId(){ return medicoId; }
    public void setMedicoId(Long medicoId){ this.medicoId=medicoId; }
    public String getPaciente(){ return paciente; }
    public void setPaciente(String paciente){ this.paciente=paciente; }
    public LocalDate getData(){ return data; }
    public void setData(LocalDate data){ this.data=data; }
}
